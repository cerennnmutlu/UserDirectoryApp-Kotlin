/**
 * @author Ceren Mutlu Development
 * @version 1.0
 */
package com.cerenmutludevelopment.userdirectoryappui

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.cerenmutludevelopment.userdirectoryappui.model.User
import com.cerenmutludevelopment.userdirectoryappui.viewmodel.UserViewModel

class UserDetailActivity : AppCompatActivity() {
    
    private lateinit var userViewModel: UserViewModel
    private lateinit var progressBar: ProgressBar
    private lateinit var errorLayout: View
    private lateinit var errorTextView: TextView
    private lateinit var retryButton: Button
    private lateinit var contentLayout: View
    
    private lateinit var avatarTextView: TextView
    private lateinit var nameTextView: TextView
    private lateinit var usernameTextView: TextView
    private lateinit var emailTextView: TextView
    private lateinit var phoneTextView: TextView
    private lateinit var websiteTextView: TextView
    private lateinit var addressTextView: TextView
    private lateinit var companyNameTextView: TextView
    private lateinit var companySloganTextView: TextView
    
    private var userId: Int = -1
    
    // Activity oluşturulduğunda çalışan ana fonksiyon
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_detail)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Kullanıcı Detayı"
        
        userId = intent.getIntExtra("user_id", -1)
        if (userId == -1) {
            finish()
            return
        }
        
        initViews()
        setupViewModel()
        
        userViewModel.loadUserById(userId)
    }
    
    // UI bileşenlerini başlatır ve olay dinleyicilerini ayarlar
    private fun initViews() {
        progressBar = findViewById(R.id.progressBar)
        errorLayout = findViewById(R.id.errorLayout)
        errorTextView = findViewById(R.id.errorTextView)
        retryButton = findViewById(R.id.retryButton)
        contentLayout = findViewById(R.id.contentLayout)
        
        avatarTextView = findViewById(R.id.avatarTextView)
        nameTextView = findViewById(R.id.nameTextView)
        usernameTextView = findViewById(R.id.usernameTextView)
        emailTextView = findViewById(R.id.emailTextView)
        phoneTextView = findViewById(R.id.phoneTextView)
        websiteTextView = findViewById(R.id.websiteTextView)
        addressTextView = findViewById(R.id.addressTextView)
        companyNameTextView = findViewById(R.id.companyNameTextView)
        companySloganTextView = findViewById(R.id.companySloganTextView)
        
        retryButton.setOnClickListener {
            userViewModel.loadUserById(userId)
        }
    }
    
    // ViewModel'i yapılandırır ve LiveData gözlemcilerini ayarlar
    private fun setupViewModel() {
        userViewModel = ViewModelProvider(this)[UserViewModel::class.java]
        
        userViewModel.selectedUser.observe(this) { user ->
            if (user != null) {
                displayUserDetails(user)
            }
        }
        
        userViewModel.loading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            updateUIState()
        }
        
        userViewModel.error.observe(this) { errorMessage ->
            if (errorMessage != null) {
                errorTextView.text = errorMessage
            }
            updateUIState()
        }
    }
    
    // Kullanıcı detaylarını UI bileşenlerine yerleştirir
    private fun displayUserDetails(user: User) {
        avatarTextView.text = user.name.firstOrNull()?.toString()?.uppercase() ?: "?"
        
        nameTextView.text = user.name
        usernameTextView.text = "@${user.username}"
        emailTextView.text = user.email
        phoneTextView.text = user.phone
        websiteTextView.text = user.website
        
        addressTextView.text = user.address?.getFullAddress() ?: "Adres bilgisi yok"
        
        companyNameTextView.text = user.company?.name ?: "Şirket bilgisi yok"
        companySloganTextView.text = user.company?.catchPhrase ?: ""
        
        companySloganTextView.visibility = if (user.company?.catchPhrase?.isNotEmpty() == true) {
            View.VISIBLE
        } else {
            View.GONE
        }
    }
    
    // UI durumunu günceller ve görünürlük ayarlarını yapar
    private fun updateUIState() {
        val hasUser = userViewModel.selectedUser.value != null
        val hasError = userViewModel.error.value != null
        val isLoading = userViewModel.loading.value == true
        
        contentLayout.visibility = if (hasUser && !isLoading) View.VISIBLE else View.GONE
        errorLayout.visibility = if (hasError && !isLoading) View.VISIBLE else View.GONE
    }
    
    // Geri tuşuna basıldığında çalışan fonksiyon
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}