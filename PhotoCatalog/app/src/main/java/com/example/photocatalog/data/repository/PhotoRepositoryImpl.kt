package com.example.photocatalog.data.repository

import com.example.photocatalog.data.remote.RetrofitClient
import com.example.photocatalog.domain.model.Photo
import com.example.photocatalog.domain.repository.PhotoRepository

class PhotoRepositoryImpl : PhotoRepository {
    private val api = RetrofitClient.picsumApi

    override suspend fun getPhotos(page: Int, limit: Int): List<Photo> =
        api.getPhotos(page, limit).map { dto ->
            Photo(
                id = dto.id,
                author = dto.author,
                width = dto.width,
                height = dto.height,
                url = dto.url,
                downloadUrl = dto.downloadUrl
            )
        }

    override suspend fun getPhotoById(id: String): Photo {
        val dto = api.getPhotoById(id)
        return Photo(
            id = dto.id,
            author = dto.author,
            width = dto.width,
            height = dto.height,
            url = dto.url,
            downloadUrl = dto.downloadUrl
        )
    }
}
