package com.lagradost.cloudstream3.actions.temp

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import com.lagradost.cloudstream3.actions.OpenInAppAction
import com.lagradost.cloudstream3.ui.result.LinkLoadingResult
import com.lagradost.cloudstream3.ui.result.ResultEpisode
import com.lagradost.cloudstream3.utils.ExtractorLinkType
import com.lagradost.cloudstream3.utils.txt

class OneDMPlusPackage : OpenInAppAction(
    appName = txt("1DM+"),
    packageName = "idm.internet.download.manager.plus",
    intentClass = null
) {
    override val sourceTypes: Set<ExtractorLinkType> = setOf(
        ExtractorLinkType.VIDEO,
        ExtractorLinkType.M3U8,
        ExtractorLinkType.DASH
    )
    override val oneSource: Boolean = true

    override suspend fun putExtra(
        context: Context,
        intent: Intent,
        video: ResultEpisode,
        result: LinkLoadingResult,
        index: Int?
    ) {
        val link = result.links[index!!]
        intent.setDataAndType(link.url.toUri(), "video/*")
        if (link.referer.isNotBlank()) {
            intent.putExtra("extra_referer", link.referer)
        }
        if (link.headers.isNotEmpty()) {
            val headersArray = link.headers.flatMap { listOf(it.key, it.value) }.toTypedArray()
            intent.putExtra("android.media.intent.extra.HTTP_HEADERS", headersArray)
        }
    }

    override fun onResult(activity: Activity, intent: Intent?) = Unit
}
