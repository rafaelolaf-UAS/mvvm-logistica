package view

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent
import repository.SalesforceRepository
import viewmodel.LoginViewModel
import androidx.lifecycle.Observer
import viewmodel.LoginViewModelFactory

class LoginActivity : AppCompatActivity() {

    private val clientId = "3MVG96LA2t1yu9WJURmDwETIOPukz0ilhyA2EgsM22LToWw8dLi9IJ4XXnXS.aKwTeaqy2uk9xB13B9K6lU2j"
    private val redirectUri = "androidApp://auth/success"

    private val viewModel: LoginViewModel by viewModels {
        LoginViewModelFactory(SalesforceRepository(clientId, redirectUri))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel.loginUrl.observe(this, Observer { url ->
            val customTabsIntent = CustomTabsIntent.Builder().build()
            customTabsIntent.launchUrl(this, Uri.parse(url))
        })

        viewModel.authToken.observe(this, Observer { token ->
            // Guardar token y pasar a pantalla principal
        })

        viewModel.startLogin()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        val uri = intent.data
        if (uri != null && uri.toString().startsWith(redirectUri)) {
            val code = uri.getQueryParameter("code")
            if (!code.isNullOrEmpty()) {
                viewModel.handleAuthCode(code)
            }
        }
    }
}
