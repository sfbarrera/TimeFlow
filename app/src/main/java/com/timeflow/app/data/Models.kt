package com.timeflow.app.data

data class Presentation(
    val id: String = "",
    val name: String = "",
    val totalDurationMinutes: Int = 15,
    val totalDurationSeconds: Int = 0,
    val sections: List<Section> = emptyList(),
    val alertAt80: Boolean = true,
    val alertAt100: Boolean = true,
    val alertSectionChange: Boolean = true,
    val alertAt1Min: Boolean = false,
    val alertType: AlertType = AlertType.VIBRATION,
)

data class Section(
    val id: Int = 0,
    val name: String = "",
    val durationMinutes: Int = 3,
    val durationSeconds: Int = 0,
)

enum class AlertType {
    VIBRATION, SOUND, BOTH
}

data class SessionResult(
    val presentationName: String = "",
    val date: String = "",
    val totalPlanned: String = "15:00",
    val totalActual: String = "15:32",
    val isOnTime: Boolean = false,
    val sectionResults: List<SectionResult> = emptyList(),
)

data class SectionResult(
    val name: String = "",
    val planned: String = "",
    val actual: String = "",
    val difference: String = "",
)

data class RecentSession(
    val name: String,
    val duration: String,
    val isOnTime: Boolean,
)

// Quick duration presets
val durationPresets = listOf(5, 10, 15, 20, 30)
