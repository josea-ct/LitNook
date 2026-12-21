package com.litnook.data.remote

import com.google.gson.annotations.SerializedName

data class BookResponseDto (
    @SerializedName("items")
    val items: List<VolumeDto>? = null
)

data class VolumeDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("volumeInfo")
    val volumeInfo: VolumeInfoDto? = null
)

data class VolumeInfoDto(
    @SerializedName("title")
    val title: String? = null,
    @SerializedName("authors")
    val authors: List<String>? = null,
    @SerializedName("pageCount")
    val pageCount: Int? = null,
    @SerializedName("industryIdentifiers")
    val industryIdentifiers: List<IndustryIdentifierDto>? = null,
    @SerializedName("imageLinks")
    val imageLinks: ImageLinksDto? = null
)

data class IndustryIdentifierDto(
    @SerializedName("type")
    val type: String? = null,
    @SerializedName("identifier")
    val identifierDto: String? = null
)

data class ImageLinksDto(
    @SerializedName("thumbnail")
    val thumbnail: String? = null,
    @SerializedName("smallThumbnail")
    val smallThumbnail: String? = null
)