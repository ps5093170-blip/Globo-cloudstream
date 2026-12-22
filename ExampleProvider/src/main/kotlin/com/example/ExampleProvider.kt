package com.example

import com.lagradost.cloudstream3.TvType
import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.SearchResponse

class GloboProvider : MainAPI() {
    override var mainUrl = "https://www.redecanais.ng/canais-de-tv/"
    override var name = "Globo"
    override val supportedTypes = setOf(TvType.Live)
    override var lang = "pt-BR"
    override val hasMainPage = false

    override suspend fun search(query: String): List<SearchResponse> {
        return emptyList()
    }
}
