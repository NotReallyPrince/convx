package com.convx.music.devicesync

import com.convx.music.di.appModules
import com.convx.music.jam.JamManager
import com.convx.music.listentogether.ListenTogetherManager
import com.convx.music.ui.screens.settings.integrations.DeviceSyncSettingsViewModel
import kotlinx.coroutines.CoroutineScope
import org.junit.Assert.assertEquals
import org.junit.Test
import org.koin.core.annotation.KoinInternalApi
import org.koin.dsl.koinApplication

class DeviceSyncModuleTest {
    /** Koin only notices a missing definition when something asks for it, on the phone. */
    @OptIn(KoinInternalApi::class)
    @Test
    fun appModulesDefineDeviceSyncAndWhatItNeeds() {
        val defined = koinApplication { modules(appModules) }.koin
            .instanceRegistry.instances.values.map { it.beanDefinition.primaryType }.toSet()
        val needed = setOf(
            DeviceSyncClient::class, DeviceSyncPlayback::class, DeviceSyncSettingsViewModel::class,
            CoroutineScope::class, ListenTogetherManager::class, JamManager::class,
        )
        assertEquals(emptySet<Any>(), needed - defined)
    }
}
