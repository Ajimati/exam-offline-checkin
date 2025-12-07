package com.example.exam.sync

import com.facesdk.facerecognitionsdk.kit.FaceLimits

/**
 * Exam proctor ID: the numbers that decide what counts as a pass.
 * These are starting points. Tune them on photos from the devices you will really use.
 */
object Policy {
    const val MATCH = 0.82f
    const val LIVENESS = 0.55f
    const val COOLDOWN_SEC = 8
    const val MAX_FAILS = 3
    const val FRAME_GAP_MS = 600L
    const val NOUN = "candidate"
    const val ID_LABEL = "candidate no."

    val limits = FaceLimits(match = MATCH, liveness = LIVENESS)
}
