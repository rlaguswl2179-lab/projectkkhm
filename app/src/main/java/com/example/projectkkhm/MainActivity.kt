package com.example.projectkkhm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val navHost =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHost.navController

        val bottom = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        // 하단바와 NavController 연결
        bottom.setupWithNavController(navController)

        // 액션바(상단 타이틀)와 NavController 연결
        val config = AppBarConfiguration(
            setOf(
                R.id.startFragment,
                R.id.shoeFragment,
                R.id.connectFragment
            )
        )

        // (선택) 아이템 탭했을 때 수동 이동을 쓰고 싶으면 아래 사용
        bottom.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.startFragment   -> { navController.navigate(R.id.startFragment); true }
                R.id.shoeFragment    -> { navController.navigate(R.id.shoeFragment); true }
                R.id.connectFragment -> { navController.navigate(R.id.connectFragment); true }
                else -> false
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navHost =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        return navHost.navController.navigateUp() || super.onSupportNavigateUp()
    }
}