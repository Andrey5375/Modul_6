package com.example.photocatalog.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.photocatalog.data.repository.PhotoRepositoryImpl
import com.example.photocatalog.domain.model.Photo
import com.example.photocatalog.domain.usecase.GetPhotoByIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class PhotoDetailState {
    object Loading : PhotoDetailState()
    data class Success(val photo: Photo) : PhotoDetailState()
    data class Error(val message: String) : PhotoDetailState()
}

class PhotoDetailViewModel(private val photoId: String) : ViewModel() {
    private val getPhotoByIdUseCase = GetPhotoByIdUseCase(PhotoRepositoryImpl())

    private val _state = MutableStateFlow<PhotoDetailState>(PhotoDetailState.Loading)
    val state: StateFlow<PhotoDetailState> = _state

    init {
        loadPhoto()
    }

    fun loadPhoto() {
        viewModelScope.launch {
            _state.value = PhotoDetailState.Loading
            try {
                val photo = getPhotoByIdUseCase(photoId)
                _state.value = PhotoDetailState.Success(photo)
            } catch (e: Exception) {
                _state.value = PhotoDetailState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
