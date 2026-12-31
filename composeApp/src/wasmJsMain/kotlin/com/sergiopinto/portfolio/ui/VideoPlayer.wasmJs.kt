package com.sergiopinto.portfolio.ui

import kotlinx.browser.document
import kotlinx.browser.window
import org.w3c.dom.HTMLButtonElement
import org.w3c.dom.HTMLDivElement
import org.w3c.dom.HTMLParagraphElement
import org.w3c.dom.HTMLVideoElement
import org.w3c.dom.events.Event
import org.w3c.dom.events.KeyboardEvent

private const val VIDEO_MODAL_ID = "portfolio-video-modal"

actual fun openLocalVideoModal(videoPath: String, title: String) {
    document.getElementById(VIDEO_MODAL_ID)?.remove()

    val overlay = (document.createElement("div") as HTMLDivElement).apply {
        id = VIDEO_MODAL_ID
        style.cssText = """
            position: fixed;
            inset: 0;
            z-index: 9999;
            background: rgba(0, 0, 0, 0.86);
            backdrop-filter: blur(8px);
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
            box-sizing: border-box;
        """.trimIndent()
    }

    val container = (document.createElement("div") as HTMLDivElement).apply {
        style.cssText = """
            width: 100%;
            max-width: 900px;
            max-height: 90vh;
            background: #121216;
            border: 1.5px solid #2563EB;
            border-radius: 24px;
            padding: 16px;
            box-shadow: 0 24px 64px rgba(0, 0, 0, 0.75);
            display: flex;
            flex-direction: column;
            gap: 12px;
            box-sizing: border-box;
        """.trimIndent()
    }

    val header = (document.createElement("div") as HTMLDivElement).apply {
        style.cssText = """
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 12px;
            padding: 0 4px;
        """.trimIndent()
    }

    val titleEl = (document.createElement("p") as HTMLParagraphElement).apply {
        textContent = title
        style.cssText = """
            margin: 0;
            color: #F4F4F5;
            font-family: system-ui, -apple-system, sans-serif;
            font-size: 15px;
            font-weight: 600;
        """.trimIndent()
    }

    val closeBtn = (document.createElement("button") as HTMLButtonElement).apply {
        textContent = "✕"
        style.cssText = """
            background: rgba(37, 99, 235, 0.18);
            color: #93C5FD;
            border: 1px solid rgba(37, 99, 235, 0.5);
            border-radius: 999px;
            width: 34px;
            height: 34px;
            font-size: 16px;
            cursor: pointer;
            display: flex;
            align-items: center;
            justify-content: center;
        """.trimIndent()
    }

    val video = (document.createElement("video") as HTMLVideoElement).apply {
        src = videoPath
        controls = true
        autoplay = true
        setAttribute("playsinline", "true")
        style.cssText = """
            width: 100%;
            max-height: 75vh;
            border-radius: 16px;
            background: #000000;
            outline: none;
        """.trimIndent()
    }

    var escListener: ((Event) -> Unit)? = null

    fun closeModal() {
        video.pause()
        video.src = ""
        overlay.remove()
        escListener?.let { window.removeEventListener("keydown", it) }
    }

    escListener = { event ->
        if ((event as? KeyboardEvent)?.key == "Escape") {
            closeModal()
        }
    }

    closeBtn.onclick = { closeModal() }
    overlay.onclick = { event ->
        if (event.target == overlay) closeModal()
    }
    window.addEventListener("keydown", escListener)

    header.appendChild(titleEl)
    header.appendChild(closeBtn)
    container.appendChild(header)
    container.appendChild(video)
    overlay.appendChild(container)
    document.body?.appendChild(overlay)
}