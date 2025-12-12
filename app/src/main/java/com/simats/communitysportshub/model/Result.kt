data class Result(
    val id: String = "",
    val matchId: String = "",
    val winner: String = "",
    val summary: String = "", // AI-generated summary will be stored here
    val createdAt: Long = System.currentTimeMillis()
)
