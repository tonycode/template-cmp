package dev.tonycode.sample.core.platform.presentation

import dev.tonycode.sample.core.platform.domain.TargetPlatform
import dev.tonycode.sample.core.platform.domain.targetPlatform

val platformName: String =
    when (targetPlatform) {
        TargetPlatform.Android -> "Android"
        TargetPlatform.Ios -> "iOS"
    }
