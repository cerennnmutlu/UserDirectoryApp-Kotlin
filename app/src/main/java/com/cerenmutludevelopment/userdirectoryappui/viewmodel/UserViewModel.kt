/**
 * @author Ceren Mutlu Development
 * @version 1.0
 */
package com.cerenmutludevelopment.userdirectoryappui.viewmodel
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cerenmutludevelopment.userdirectoryappui.api.ApiClient
import com.cerenmutludevelopment.userdirectoryappui.model.User
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {
    private val apiService = ApiClient.userApiService
    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> = _users
    private val _selectedUser = MutableLiveData<User?>()
    val selectedUser: LiveData<User?> = _selectedUser
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    // Tüm kullanıcıları API'den yükler
    fun loadUsers() {
        viewModelScope.launch {
            try {
                Log.d("UserViewModel", "Starting to load users...")
                _loading.value = true
                _error.value = null

                val response = apiService.getUsers()
                Log.d("UserViewModel", "API response received. Success: ${response.isSuccessful}, Code: ${response.code()}")

                if (response.isSuccessful) {
                    val users = response.body() ?: emptyList()
                    Log.d("UserViewModel", "Users loaded successfully. Count: ${users.size}")
                    _users.value = users
                } else {
                    val errorMsg = "Sunucu hatası: ${response.code()}"
                    Log.e("UserViewModel", errorMsg)
                    _error.value = errorMsg
                }
            } catch (e: Exception) {
                val errorMsg = when {
                    e.message?.contains("Unable to resolve host") == true -> "İnternet bağlantısını kontrol edin"
                    e.message?.contains("timeout") == true -> "Bağlantı zaman aşımı"
                    else -> "Bilinmeyen hata: ${e.message}"
                }
                Log.e("UserViewModel", "Exception occurred: ${e.message}", e)
                _error.value = errorMsg
            } finally {
                _loading.value = false
                Log.d("UserViewModel", "Loading finished")
            }
        }
    }

    // Belirtilen ID'ye sahip kullanıcıyı API'den yükler
    fun loadUserById(userId: Int) {
        viewModelScope.launch {
            try {
                _loading.value = true
                _error.value = null
                _selectedUser.value = null
                
                val response = apiService.getUserById(userId)

                if (response.isSuccessful) {
                    _selectedUser.value = response.body()
                } else {
                    _error.value = "Kullanıcı bulunamadı: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = when {
                    e.message?.contains("Unable to resolve host") == true -> "İnternet bağlantısını kontrol edin"
                    e.message?.contains("timeout") == true -> "Bağlantı zaman aşımı"
                    else -> "Bilinmeyen hata: ${e.message}"
                }
            } finally {
                _loading.value = false
            }
        }
    }

    // Hata mesajını temizler
    fun clearError() {
        _error.value = null
    }
}