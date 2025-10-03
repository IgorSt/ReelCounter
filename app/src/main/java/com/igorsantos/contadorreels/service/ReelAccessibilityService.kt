package com.igorsantos.contadorreels.service

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.AccessibilityServiceInfo
import android.annotation.SuppressLint
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityEvent.TYPE_VIEW_SCROLLED

@SuppressLint("AccessibilityPolicy")
class ReelAccessibilityService : AccessibilityService() {

    private var reelsCount = 0
    private var lastApp: String? = null
    private var lastEventTime: Long = 0

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return

        val packageName = event.packageName?.toString() ?: return

        if (packageName == "com.instagram.android") {
            when (event.eventType) {
                TYPE_VIEW_SCROLLED -> {
                    val now = System.currentTimeMillis()
                    if (now - lastEventTime > 1000) {
                        reelsCount++
                        lastEventTime = now
                        Log.d("RellCounter", "Reels estimados $reelsCount")
                    }
                }
            }
        }
    }

    override fun onInterrupt() {
        TODO("Not yet implemented")
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        val info = AccessibilityServiceInfo().apply {
            eventTypes = AccessibilityEvent.TYPE_VIEW_SCROLLED
            feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC
            packageNames = arrayOf("com.instagram.android")
            notificationTimeout = 100
        }
        serviceInfo = info
        Log.d("RellCounter", "Serviço iniciado!")
    }

}

