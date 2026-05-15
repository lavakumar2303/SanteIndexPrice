package com.sante.priceindex.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.sante.priceindex.databinding.ActivitySignupBinding
import com.sante.priceindex.ui.MainActivity

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        auth = FirebaseAuth.getInstance()
        
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSignup.setOnClickListener {
            val email = binding.editEmail.text.toString().trim()
            val password = binding.editPassword.text.toString().trim()
            val confirmPassword = binding.editConfirmPassword.text.toString().trim()

            if (email.isEmpty()) {
                binding.layoutEmail.error = "Email is required"
                return@setOnClickListener
            }
            binding.layoutEmail.error = null

            if (password.isEmpty() || password.length < 6) {
                binding.layoutPassword.error = "Password must be at least 6 characters"
                return@setOnClickListener
            }
            binding.layoutPassword.error = null
            
            if (password != confirmPassword) {
                binding.layoutConfirmPassword.error = "Passwords do not match"
                return@setOnClickListener
            }
            binding.layoutConfirmPassword.error = null

            showLoading(true)
            
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    showLoading(false)
                    if (task.isSuccessful) {
                        Toast.makeText(baseContext, "Account Created Successfully", Toast.LENGTH_SHORT).show()
                        goToMainActivity()
                    } else {
                        Toast.makeText(baseContext, "Signup failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
        }

        binding.textLoginPrompt.setOnClickListener {
            finish() // Goes back to LoginActivity
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.btnSignup.isEnabled = !isLoading
        binding.textLoginPrompt.isEnabled = !isLoading
        binding.editEmail.isEnabled = !isLoading
        binding.editPassword.isEnabled = !isLoading
        binding.editConfirmPassword.isEnabled = !isLoading
    }

    private fun goToMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
