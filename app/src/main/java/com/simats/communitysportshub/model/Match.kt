data class Match(
    val id: String = "",
    val communityCode: String = "",
    val sport: String = "",
    val teamA: String = "",
    val teamB: String = "",
    val dateTime: Long = 0L,
    val status: String = "upcoming", // upcoming | live | ended
    val images: List<String> = emptyList(),
    val createdBy: String = ""
)
