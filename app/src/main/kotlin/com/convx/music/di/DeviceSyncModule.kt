/**
 * Convx Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.convx.music.di

import com.convx.music.devicesync.DeviceSyncClient
import com.convx.music.devicesync.DeviceSyncPlayback
import com.convx.music.ui.screens.settings.integrations.DeviceSyncSettingsViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/** The link to the web player: its connection, and the playback it shares. */
val deviceSyncModule = module {
    single { DeviceSyncClient(androidContext(), get()) }
    single { DeviceSyncPlayback(get(), ValueProvider { getKoin().get() }, ValueProvider { getKoin().get() }) }
    viewModelOf(::DeviceSyncSettingsViewModel)
}
