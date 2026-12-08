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
}
