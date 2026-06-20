package com.slothy.domain.model

data class Achievement(
    val id: Int,
    val title: String,
    val description: String,
    val icon: String,
    val isUnlocked: Boolean,
    val progress: Int,
    val maxProgress: Int,
    val unlockedDate: String? = null
)

enum class AchievementType(val title: String, val description: String, val maxProgress: Int) {
    FIRST_STEPS("First Steps", "Take your first 1,000 steps in a day", 1000),
    DAILY_WALKER("Daily Walker", "Reach 5,000 steps in a single day", 5000),
    ACTIVE_WALKER("Active Walker", "Reach 8,000 steps in a single day", 8000),
    FITNESS_ENTHUSIAST("Fitness Enthusiast", "Reach 10,000 steps in a single day", 10000),
    CHAMPION_WALKER("Champion Walker", "Reach 15,000 steps in a single day", 15000),
    STREAK_STARTER("Streak Starter", "Maintain a 3-day streak", 3),
    STREAK_KEEPER("Streak Keeper", "Maintain a 7-day streak", 7),
    STREAK_MASTER("Streak Master", "Maintain a 30-day streak", 30),
    GOAL_CRUSHER("Goal Crusher", "Complete your daily goal 10 times", 10),
    WEEKLY_WARRIOR("Weekly Warrior", "Complete all weekly goals", 7),
    EARLY_BIRD("Early Bird", "Walk before 8 AM for 5 days", 5),
    NIGHT_OWL("Night Owl", "Walk after 8 PM for 5 days", 5),
    MARATHON("Marathon", "Walk a total of 100km", 100),
    CALORIE_BURNER("Calorie Burner", "Burn 10,000 total calories", 10000),
    STEP_MILLIONAIRE("Step Millionaire", "Take 1,000,000 total steps", 1000000)
}
