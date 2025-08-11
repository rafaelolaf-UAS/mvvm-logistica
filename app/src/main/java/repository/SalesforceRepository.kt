package repository

import android.net.Uri
import model.AuthToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

class SalesforceRepository(
    private val clientId: String,
    private val redirectUri: String
) {
    private val authUrl = "https://test.salesforce.com/services/oauth2/authorize"
    private val tokenUrl = "https://test.salesforce.com/services/oauth2/token"

    fun getLoginUrl(): String {
        return Uri.parse(authUrl).buildUpon()
            .appendQueryParameter("response_type", "code")
            .appendQueryParameter("client_id", clientId)
            .appendQueryParameter("redirect_uri", redirectUri)
            .build().toString()
    }

    suspend fun exchangeCodeForToken(code: String): AuthToken {
        return withContext(Dispatchers.IO) {
            val params = "grant_type=authorization_code" +
                    "&code=$code" +
                    "&client_id=$clientId" +
                    "&redirect_uri=$redirectUri"

            val url = URL(tokenUrl)
            val conn = url.openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.doOutput = true
            conn.outputStream.write(params.toByteArray())

            val response = conn.inputStream.bufferedReader().readText()
            // Aquí parseas el JSON a AuthToken
            AuthToken(
                accessToken = "extraído_del_JSON",
                refreshToken = "extraído_del_JSON",
                instanceUrl = "extraído_del_JSON"
            )
        }
    }
}
