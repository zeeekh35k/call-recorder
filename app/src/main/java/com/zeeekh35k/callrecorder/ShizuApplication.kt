/*
 * CallRecorder: FOSS Call recording powered through ADB/Shizuku!
 *  Copyright (C) 2026-present zeeekh35k (Med)
 *  This software is licensed under the GNU General Public License v3 or later, with additional terms as permitted under Section 7.
 *  The full license text is available in the LICENSE file at the root of this project.
 *  This software is distributed WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 */

package com.zeeekh35k.callrecorder

import android.app.Application
import com.zeeekh35k.callrecorder.services.callDetection.CallDetectionOrchestrator
import com.zeeekh35k.callrecorder.utils.AppLogger

/**
 * CallRecorderApplication is run when the app process is created. Can be seen as the very first entry point of the app.
 */
class CallRecorderApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppLogger.init(applicationContext)
        // Sync configurations down to PackageManager mapping immediately on launch
        CallDetectionOrchestrator(applicationContext).syncComponents()
    }
}