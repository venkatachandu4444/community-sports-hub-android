data class User(
    val uid: String = "",
    val name: String = "",
    val phone: String = "",
    val role: String = "viewer", // viewer | organizer
    val communityCode: String? = null
)
