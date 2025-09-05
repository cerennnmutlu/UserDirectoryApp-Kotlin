/**
 * @author Ceren Mutlu Development
 * @version 1.0
 */
package com.cerenmutludevelopment.userdirectoryappui

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.cerenmutludevelopment.userdirectoryappui.adapter.UserAdapter
import com.cerenmutludevelopment.userdirectoryappui.model.User
import com.cerenmutludevelopment.userdirectoryappui.viewmodel.UserViewModel
import com.cerenmutludevelopment.userdirectoryappui.UserDetailActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    
    private lateinit var userViewModel: UserViewModel
    private lateinit var userAdapter: UserAdapter

    //UI
    private lateinit var usersRecyclerView: RecyclerView
    private lateinit var searchEditText: TextInputEditText
    private lateinit var progressBar: ProgressBar
    private lateinit var errorLayout: View
    private lateinit var errorTextView: TextView
    private lateinit var retryButton: Button
    private lateinit var emptyTextView: TextView
    
    private var allUsers = listOf<User>()
    
    // Activity oluşturulduğunda çalışan ana fonksiyon
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        Log.d("MainActivity", "onCreate started")
        
        initViews()
        setupRecyclerView()
        setupViewModel()
        setupSearchFunctionality()
        
        userViewModel.loadUsers()
        Log.d("MainActivity", "Setup completed, users loading...")
    }
    
    // UI bileşenlerini başlatır ve olay dinleyicilerini ayarlar
    private fun initViews() {
        usersRecyclerView = findViewById(R.id.usersRecyclerView)
        searchEditText = findViewById(R.id.searchEditText)
        progressBar = findViewById(R.id.progressBar)
        errorLayout = findViewById(R.id.errorLayout)
        errorTextView = findViewById(R.id.errorTextView)
        retryButton = findViewById(R.id.retryButton)
        emptyTextView = findViewById(R.id.emptyTextView)
        
        retryButton.setOnClickListener {
            userViewModel.loadUsers()
        }
    }
    
    // RecyclerView'ı yapılandırır ve adapter'ını ayarlar
    private fun setupRecyclerView() {
        userAdapter = UserAdapter { user ->
            val intent = Intent(this, UserDetailActivity::class.java)
            intent.putExtra("user_id", user.id)
            startActivity(intent)
        }
        
        usersRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = userAdapter
        }
    }
    
    // ViewModel'i yapılandırır ve LiveData gözlemcilerini ayarlar
    private fun setupViewModel() {
        Log.d("MainActivity", "Setting up ViewModel...")
        userViewModel = ViewModelProvider(this)[UserViewModel::class.java]
        
        userViewModel.users.observe(this) { users ->
            Log.d("MainActivity", "Users observed: ${users.size} users")
            allUsers = users
            userAdapter.submitList(users)
            updateUIState()
        }
        
        userViewModel.loading.observe(this) { isLoading ->
            Log.d("MainActivity", "Loading state: $isLoading")
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        userViewModel.error.observe(this) { errorMessage ->
            Log.d("MainActivity", "Error observed: $errorMessage")
            if (errorMessage != null) {
                errorTextView.text = errorMessage
                updateUIState()
            }
        }
    }
    
    // Arama fonksiyonalitesini ayarlar
    private fun setupSearchFunctionality() {
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }
            
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterUsers(s.toString())
            }
            
            override fun afterTextChanged(s: Editable?) {
            }
        })
    }
    
    // Kullanıcıları arama sorgusuna göre filtreler
    private fun filterUsers(query: String) {
        val filteredUsers = if (query.isEmpty()) {
            allUsers
        } else {
            allUsers.filter { user ->
                user.name.contains(query, ignoreCase = true) ||
                user.username.contains(query, ignoreCase = true) ||
                user.email.contains(query, ignoreCase = true)
            }
        }
        userAdapter.submitList(filteredUsers)
        updateUIState()
    }
    
    // UI durumunu günceller ve görünürlük ayarlarını yapar
    private fun updateUIState() {
        val hasUsers = userAdapter.itemCount > 0
        val hasError = userViewModel.error.value != null
        val isLoading = userViewModel.loading.value == true
        
        usersRecyclerView.visibility = if (hasUsers && !isLoading) View.VISIBLE else View.GONE
        emptyTextView.visibility = if (!hasUsers && !hasError && !isLoading) View.VISIBLE else View.GONE
        errorLayout.visibility = if (hasError && !isLoading) View.VISIBLE else View.GONE
    }
}