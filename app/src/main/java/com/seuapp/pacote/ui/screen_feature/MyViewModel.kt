package com.seuapp.pacote.ui.screen_feature

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.seuapp.pacote.data.local.AppDatabase
import com.seuapp.pacote.repository.MyRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class MyViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = MyRepository(AppDatabase.getInstance(application))
    val items = repo.getAll()
        .map { it } // passthrough; transform if needed
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun add(name: String) {
        viewModelScope.launch {
            repo.insert(name)
        }
    }
}
