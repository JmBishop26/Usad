package dev.jmbishop.usad.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.Storage
import androidx.datastore.preferences.core.Preferences

fun createDataStore(
    storage: Storage<Preferences>
): DataStore<Preferences> {
    return DataStoreFactory.create(
        storage = storage
    )
}

internal const val DATA_STORE_FILE_NAME = "usad.preferences_pb"