package com.autoswipe.shopee

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.view.accessibility.AccessibilityEvent

class SwipeService : AccessibilityService() {

    override fun onAccessibilityEvent(
        event: AccessibilityEvent?
    ) {}

    override fun onInterrupt() {}

    fun swipeUp() {
        val path = Path()
        path.moveTo(500f, 850f)
        path.lineTo(500f, 250f)

        val gesture = GestureDescription.Builder()
            .addStroke(
                GestureDescription.StrokeDescription(
                    path, 0, 400
                )
            )
            .build()

        dispatchGesture(gesture, null, null)
    }
}
