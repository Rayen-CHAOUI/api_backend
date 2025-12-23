package com.example.api_backend

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RankingViewModel : ViewModel() {

    val ranking = MutableLiveData<Ranking>()

    fun loadRanking(userId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val result = RetrofitClient.api.getRanking(userId)
            ranking.postValue(result)
        }
    }
}
