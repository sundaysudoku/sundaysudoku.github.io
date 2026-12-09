package com.sundaysudoku.ahoj

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class CourseTest {
    @Test
    fun itemsAreUniqueAcrossTheCourse() {
        val all = Course.lessons.flatMap { it.items }
        assertEquals(all.size, all.map { it.sk }.distinct().size)
        assertEquals(all.size, all.map { it.vi }.distinct().size)
    }

    @Test
    fun everyLessonBuildsSolvableExercises() {
        for (tts in listOf(true, false)) for (lesson in Course.lessons) {
            val pool = Course.unitOf(lesson.id).allItems
            val exercises = LessonBuilder.build(lesson.items, pool, tts, Random(7))
            assertEquals(Skill.VOCAB, lesson.skill)
            assertTrue(lesson.id, exercises.size >= lesson.items.size * 2)
            for (exercise in exercises) when (exercise) {
                is Choice -> {
                    assertTrue(lesson.id, exercise.options.size >= 3)
                    assertTrue(lesson.id, exercise.answer in exercise.options)
                    assertEquals(exercise.options.size, exercise.options.distinct().size)
                    assertFalse(!tts && exercise.kind == ChoiceKind.LISTEN)
                }
                is Build -> {
                    val answer = Checker.tokens(exercise.item.sk)
                    assertTrue(exercise.tokens.containsAll(answer))
                    assertTrue(Checker.check(exercise, answer.joinToString(" ")).correct)
                }
                is TypeIt -> assertTrue(Checker.check(exercise, exercise.item.sk).correct)
                is Match -> assertTrue(exercise.pairs.size >= 4)
                else -> throw AssertionError("Unexpected exercise in a vocabulary lesson: $exercise")
            }
        }
    }

    @Test
    fun typingForgivesMissingDiacriticsButSaysSo() {
        val exercise = TypeIt(Item("ďakujem", "cảm ơn"))
        assertEquals(Verdict(true), Checker.check(exercise, " Ďakujem "))
        val lenient = Checker.check(exercise, "dakujem")
        assertTrue(lenient.correct)
        assertTrue(lenient.note!!.contains("ďakujem"))
        assertFalse(Checker.check(exercise, "prosím").correct)
    }

    @Test
    fun progressTracksStreakUnlocksAndMistakes() {
        var p = Progress()
        assertTrue(p.isUnlocked("u1l1"))
        assertTrue(p.isUnlocked("u5l1"))
        assertFalse(p.isUnlocked("u1l2"))
        assertFalse(p.isUnlocked("u5l3"))

        p = p.finish("u1l1", 10, wrong = listOf("variť"), right = listOf("variť", "vstávať"), today = 100)
        assertTrue(p.isUnlocked("u1l2"))
        assertEquals(1, p.streakOn(100))
        assertEquals(10, p.xpOn(100))
        assertEquals(mapOf("variť" to 1), p.mistakes)

        p = p.finish(null, 5, wrong = emptyList(), right = listOf("variť"), today = 101)
        assertEquals(2, p.streakOn(101))
        assertEquals(5, p.xpOn(101))
        assertEquals(15, p.xp)
        assertTrue(p.mistakes.isEmpty())

        assertEquals(2, p.streakOn(102))
        assertEquals(0, p.streakOn(103))
        assertEquals(1, p.finish(null, 5, emptyList(), emptyList(), 105).streak)
    }

    private fun assertSolvable(where: String, exercise: Exercise) {
        when (exercise) {
            is Quiz -> {
                assertTrue(where, exercise.answer in exercise.options)
                assertEquals(where, exercise.options.size, exercise.options.distinct().size)
                assertTrue(where, exercise.options.size >= 2)
                assertTrue(where, Checker.check(exercise, exercise.answer).correct)
            }
            is Gap -> {
                assertTrue(where, exercise.prompt.contains("___"))
                exercise.accepted.forEach { assertTrue(where, Checker.check(exercise, it).correct) }
                assertFalse(where, Checker.check(exercise, "xyz").correct)
            }
            is Build -> {
                val answer = Checker.tokens(exercise.item.sk)
                assertEquals(where, answer.sorted(), exercise.tokens.sorted())
                assertTrue(where, Checker.check(exercise, answer.joinToString(" ")).correct)
            }
            is Open -> {
                assertTrue(where, exercise.model.isNotBlank() && exercise.checklist.isNotEmpty())
                exercise.words?.let { range ->
                    val count = exercise.model.split(Regex("\\s+")).size
                    assertTrue("$where: model has $count words", count >= range.first - 8 && count <= range.last + 15)
                }
            }
            is Speak -> assertTrue(where, Checker.spoken(exercise.sk, listOf(Checker.stripDiacritics(exercise.sk))))
            is Info -> assertTrue(where, exercise.body.isNotBlank())
            else -> throw AssertionError("$where: unexpected exercise $exercise")
        }
    }

    @Test
    fun everyUnitHasAllSkillsAndSolvableTasks() {
        assertEquals(12, Course.units.size)
        for (unit in Course.units) {
            assertEquals(
                unit.id,
                listOf(Skill.GRAMMAR, Skill.READING, Skill.LISTENING, Skill.WRITING, Skill.SPEAKING),
                unit.skills.map { it.skill },
            )
            assertEquals(Skill.TEST, unit.path.last().skill)
            for (lesson in unit.skills) {
                assertTrue(lesson.id, lesson.tasks.size >= 5)
                lesson.tasks.forEach { assertSolvable(lesson.id, it) }
            }
            val test = Course.unitTest(unit, Random(3))
            assertTrue(unit.id, test.size >= 18)
            assertTrue(unit.id, test.all { it.points == 1 })
        }
        val ids = Course.units.flatMap { it.path }.map { it.id }
        assertEquals(ids.size, ids.distinct().size)
        ids.forEach { assertEquals(it, Course.lesson(it).id) }
    }

    @Test
    fun mockExamFollowsTheModelTestWeights() {
        val exercises = MockExam.exercises
        val sections = MockExam.sections
        assertEquals(exercises.size, sections.size)
        exercises.forEachIndexed { index, exercise -> assertSolvable("exam #$index", exercise) }
        val pointsBySection = sections.distinct().map { name ->
            exercises.indices.filter { sections[it] == name }.sumOf { exercises[it].points }
        }
        assertEquals(listOf(25, 25, 20, 30), pointsBySection)
    }

    @Test
    fun selfRatedTasksEarnPartialCredit() {
        val task = talk("p", "m", "c", points = 10)
        assertTrue(Checker.check(task, "0.7").fraction == 0.7f)
        assertTrue(Checker.check(task, "0.7").correct)
        assertFalse(Checker.check(task, "0.3").correct)
        assertTrue(Checker.spoken("Volám sa Minh.", listOf("volam sa min", "Volam sa Minh")))
        assertFalse(Checker.spoken("Volám sa Minh.", listOf("dobrý deň")))
    }
}
