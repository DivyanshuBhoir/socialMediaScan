package div.zone.socialmediascan

data class SocialMediaPost(
    val author: String,
    val content: String,
    val platform: String,
    val timestamp: Long,
    val url: String
)
