package com.ilyas.meeting14.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilyas.meeting14.modeldata.DetailSiswa
import com.ilyas.meeting14.modeldata.UIStateSiswa
import com.ilyas.meeting14.modeldata.toDataSiswa
import com.ilyas.meeting14.modeldata.toUIStateSiswa
import com.ilyas.meeting14.repositori.RepositorySiswa
import com.ilyas.meeting14.view.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    var siswaUiState by mutableStateOf(UIStateSiswa())
        private set

    private val idSiswa: Long = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    init {
        viewModelScope.launch {
            val siswa = repositorySiswa.getSatuSiswa(idSiswa)
            if (siswa != null) {
                siswaUiState = siswa.toUIStateSiswa(isEntryValid = true)
            }
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        siswaUiState = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    private fun validasiInput(uiState: DetailSiswa = siswaUiState.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    suspend fun updateSiswa() {
        if (validasiInput()) {
            repositorySiswa.editSiswa(idSiswa, siswaUiState.detailSiswa.toDataSiswa())
        }
    }
}
