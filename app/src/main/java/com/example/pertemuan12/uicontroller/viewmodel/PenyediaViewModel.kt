package com.example.pertemuan12.uicontroller.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pertemuan12.repositori.AplikasiDataSiswa
import com.example.pertemuan12.uicontroller.viewmodel.DetailViewModel

fun CreationExtras.aplikasiDataSiswa(): AplikasiDataSiswa = (
        this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                as AplikasiDataSiswa
        )

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            _root_ide_package_.com.example.pertemuan12.viewmodel.HomeViewModel(
                aplikasiDataSiswa().container.repositoryDataSiswa
            )
        }
        initializer {
            _root_ide_package_.com.example.pertemuan12.viewmodel.EntryViewModel(
                aplikasiDataSiswa().container.repositoryDataSiswa
            )
        }
        initializer {
            DetailViewModel(
                this.createSavedStateHandle(),
                aplikasiDataSiswa().container.repositoryDataSiswa
            )
        }
        initializer {
            _root_ide_package_.com.example.pertemuan12.viewmodel.EditViewModel(
                this.createSavedStateHandle(),
                aplikasiDataSiswa().container.repositoryDataSiswa
            )
        }
    }
}