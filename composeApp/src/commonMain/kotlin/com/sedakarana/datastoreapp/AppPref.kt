package com.sedakarana.datastoreapp

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import kotlinx.coroutines.flow.first

class AppPref(
    var dataStore: DataStore<Preferences>
) {
    companion object {
        val NAME_KEY = stringPreferencesKey("NAME")

        val CITY_KEY= intPreferencesKey("CITY")
        val STATUS_KEY = booleanPreferencesKey("STATUS")
        val LIST_KEY = stringSetPreferencesKey("LIST")
        val COUNT_KEY = intPreferencesKey("COUNT")

    }

    suspend fun storeName(name: String) {
        dataStore.edit {
            it[NAME_KEY] = name
        }
    }

    suspend fun readName(): String {
        val preferences = dataStore.data.first()
        return preferences[NAME_KEY] ?: "Name not found"
    }

    suspend fun deleteName() {
        dataStore.edit {
            it.remove(NAME_KEY)
        }
    }

    suspend fun storeCity(city: Int) {
        dataStore.edit {
            it[CITY_KEY] = city
        }
    }

    suspend fun readCity(): Int {
        val preferences = dataStore.data.first()
        return preferences[CITY_KEY] ?: 0
    }

    suspend fun deleteCity() {
        dataStore.edit {
            it.remove(CITY_KEY)
        }
    }


    suspend fun storeStatus(status: Boolean) {
        dataStore.edit {
            it[STATUS_KEY] = status
        }
    }

    suspend fun readStatus(): Boolean {
        val preferences = dataStore.data.first()
        return preferences[STATUS_KEY] ?: false
    }

    suspend fun deleteStatus() {
        dataStore.edit {
            it.remove(STATUS_KEY)
        }
    }


    suspend fun storeList(list: Set<String>) {
        dataStore.edit {
            it[LIST_KEY] = list
        }
    }

    suspend fun readList(): Set<String>? { //VARSAYILAN OLMADAN İLETMEMİZİ SAĞLAR
        val preferences = dataStore.data.first()
        return preferences[LIST_KEY]
    }

    suspend fun deleteList() {
        dataStore.edit {
            it.remove(LIST_KEY)
        }
    }


    suspend fun storeCount(count: Int) {
        dataStore.edit {
            it[COUNT_KEY] = count
        }
    }

    suspend fun readCount(): Int {
        val preferences = dataStore.data.first()
        return preferences[COUNT_KEY] ?: 0
    }

    suspend fun deleteCount() {
        dataStore.edit {
            it.remove(COUNT_KEY)
        }
    }

}