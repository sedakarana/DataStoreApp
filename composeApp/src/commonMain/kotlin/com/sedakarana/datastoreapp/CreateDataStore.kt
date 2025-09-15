package com.sedakarana.datastoreapp


import androidx.compose.runtime.Composable
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath


fun createDataStore(producePath: () -> String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        produceFile = { producePath().toPath() }
    )

const val pathName = "information.preferences_pb"//sonunda .preferences_pb uzantısı olmalı

@Composable
expect fun rememberDataStore(): DataStore<Preferences> //Hem android hem ıostan bilgi alacak