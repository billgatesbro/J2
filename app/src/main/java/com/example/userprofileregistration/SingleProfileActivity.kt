package com.example.userprofileregistration

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.userprofileregistration.databinding.ActivitySingleProfileBinding

class SingleProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySingleProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val user = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("USER_PROFILE", UserProfile::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("USER_PROFILE") as? UserProfile
        }
        
        binding = ActivitySingleProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.user = user

        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}