package viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import model.AuthToken
import repository.SalesforceRepository
import kotlinx.coroutines.launch

class LoginViewModel(private val repo: SalesforceRepository) : ViewModel() {

    private val _loginUrl = MutableLiveData<String>()
    val loginUrl: LiveData<String> = _loginUrl

    private val _authToken = MutableLiveData<AuthToken>()
    val authToken: LiveData<AuthToken> = _authToken

    fun startLogin() {
        _loginUrl.value = repo.getLoginUrl()
    }

    fun handleAuthCode(code: String) {
        viewModelScope.launch {
            val token = repo.exchangeCodeForToken(code)
            _authToken.postValue(token)
        }
    }
}
