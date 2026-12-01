package io.github.zhellplay.zboost.service.boost

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class AutoKillAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}
}
