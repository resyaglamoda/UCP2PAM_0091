package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ternakku.TernakApplication

object PenyediaViewModel {

    val Factory = viewModelFactory {

        initializer {
            AuthViewModel(
                repository = aplikasiTernak()
                    .container.authRepository
            )
        }

        initializer {
            HewanViewModel(
                repository = aplikasiTernak()
                    .container.hewanRepository
            )
        }
    }
}

fun CreationExtras.aplikasiTernak(): TernakApplication =
    this[
        ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
    ] as TernakApplication