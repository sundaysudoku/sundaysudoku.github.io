package com.sundaysudoku.ahoj

import android.content.Context
import java.time.LocalDate

const val DAILY_GOAL_XP = 30

data class Progress(
    val xp: Int = 0,
    val streak: Int = 0,
    /** Epoch day of the last finished session, or -1. */
    val lastDay: Long = -1,
    val xpOnLastDay: Int = 0,
    val completed: Set<String> = emptySet(),
    /** Slovak text of an item to how many times it was answered wrong. */
    val mistakes: Map<String, Int> = emptyMap(),
    /** Best mock exam score in percent. */
    val examBest: Int = 0,
) {
    fun streakOn(today: Long): Int = if (lastDay >= today - 1) streak else 0

    fun xpOn(today: Long): Int = if (lastDay == today) xpOnLastDay else 0

    /** The first lesson of every unit is open, so a learner can start at any topic. */
    fun isUnlocked(lessonId: String): Boolean {
        val lessons = Course.unitOf(lessonId).path
        val index = lessons.indexOfFirst { it.id == lessonId }
        return index == 0 || lessons[index - 1].id in completed
    }

    /** Records a finished session. [lessonId] is null for a review session. */
    fun finish(
        lessonId: String?,
        earnedXp: Int,
        wrong: Collection<String>,
        right: Collection<String>,
        today: Long,
    ): Progress {
        val newMistakes = mistakes.toMutableMap()
        wrong.forEach { newMistakes[it] = (newMistakes[it] ?: 0) + 1 }
        right.filter { it !in wrong }.forEach {
            val left = (newMistakes[it] ?: 0) - 1
            if (left > 0) newMistakes[it] = left else newMistakes.remove(it)
        }
        return copy(
            xp = xp + earnedXp,
            streak = when (lastDay) {
                today -> streak
                today - 1 -> streak + 1
                else -> 1
            },
            lastDay = today,
            xpOnLastDay = xpOn(today) + earnedXp,
            completed = if (lessonId != null) completed + lessonId else completed,
            mistakes = newMistakes,
        )
    }

    /** Items for a review session: the ones missed most often first. */
    fun reviewItems(count: Int = 8): List<Item> =
        Course.lessons.filter { it.id in completed }
            .flatMap { it.items }
            .shuffled()
            .sortedByDescending { mistakes[it.sk] ?: 0 }
            .take(count)
}

fun today(): Long = LocalDate.now().toEpochDay()

class ProgressStore(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences("progress", Context.MODE_PRIVATE)

    fun load(): Progress = Progress(
        xp = prefs.getInt("xp", 0),
        streak = prefs.getInt("streak", 0),
        lastDay = prefs.getLong("lastDay", -1),
        xpOnLastDay = prefs.getInt("xpOnLastDay", 0),
        completed = prefs.getStringSet("completed", emptySet())!!.toSet(),
        mistakes = prefs.getStringSet("mistakes", emptySet())!!.mapNotNull { entry ->
            val count = entry.substringAfterLast('|').toIntOrNull() ?: return@mapNotNull null
            entry.substringBeforeLast('|') to count
        }.toMap(),
        examBest = prefs.getInt("examBest", 0),
    )

    fun save(progress: Progress) {
        prefs.edit()
            .putInt("xp", progress.xp)
            .putInt("streak", progress.streak)
            .putLong("lastDay", progress.lastDay)
            .putInt("xpOnLastDay", progress.xpOnLastDay)
            .putInt("examBest", progress.examBest)
            .putStringSet("completed", progress.completed)
            .putStringSet("mistakes", progress.mistakes.map { "${it.key}|${it.value}" }.toSet())
            .apply()
    }
}
