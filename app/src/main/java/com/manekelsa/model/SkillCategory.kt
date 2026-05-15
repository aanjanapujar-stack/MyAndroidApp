package com.manekelsa.model

enum class SkillCategory(val key: String, val kannadaName: String, val englishName: String) {
    Cleaning("cleaning", "ಸ್ವಚ್ಛತೆ", "Cleaning"),
    Gardening("gardening", "ತೋಟಗಾರಿಕೆ", "Gardening"),
    Electrician("electrician", "ಎಲೆಕ್ಟ್ರಿಷಿಯನ್", "Electrician"),
    Plumbing("plumbing", "ಪ್ಲಂಬರ್", "Plumbing"),
    Cooking("cooking", "ಅಡುಗೆ", "Cooking"),
    HouseHelp("house_help", "ಮನೆ ಕೆಲಸ", "House Help");

    companion object {
        fun fromKey(key: String): SkillCategory = entries.firstOrNull { it.key == key } ?: HouseHelp
    }
}
