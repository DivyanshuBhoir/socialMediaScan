package div.zone.socialmediascan

import retrofit2.http.GET
import retrofit2.http.Query

interface SocialScanApiService {

    @GET("/api/social-scan") // This is the path on your backend server
    suspend fun searchSocialMedia(
        @Query("keyword") keyword: String,
        @Query("platforms") platforms: List<String>
    ): List<SocialMediaPost>
}