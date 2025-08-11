package model

data class AuthToken(
    val accessToken: String,
    val refreshToken: String?,
    val instanceUrl: String
)
