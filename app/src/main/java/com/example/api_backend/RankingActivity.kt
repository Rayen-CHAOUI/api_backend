package com.example.api_backend

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class RankingActivity : AppCompatActivity() {

    private val viewModel by viewModels<RankingViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ranking)

        val userId = intent.getIntExtra("USER_ID", 0)

        viewModel.loadRanking(userId)

        viewModel.ranking.observe(this) {
            // afficher ranking.score et ranking.rank_position
        }
    }
}
