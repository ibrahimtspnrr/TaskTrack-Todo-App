package com.ibrahim.tasktrack.datastore

import android.content.Context   //DataStore, Android context üzerinden çalışır.
import androidx.datastore.preferences.core.Preferences  //Preferences tabanlı DataStore kullanıyoruz.
import androidx.datastore.preferences.core.booleanPreferencesKey  //Boolean türünde anahtar tanımlamak için.
import androidx.datastore.preferences.core.edit   //Değeri kaydetmek için.
import androidx.datastore.preferences.preferencesDataStore  //Context üzerinde DataStore tanımlamak için.
import kotlinx.coroutines.flow.Flow  //Kaydedilen değeri akış olarak okumak için.
import kotlinx.coroutines.flow.map  //DataStore’dan gelen veriyi boolean değere çevirmek için.

private val Context.dataStore by preferencesDataStore(name = "settings")

class ThemePreferences(private val context: Context) {
    private val darkModeKey = booleanPreferencesKey("dark_mode")

    val isDarkMode: Flow<Boolean> = context.dataStore.data //Bu, DataStore’daki verileri akış halinde verir.
        .map { preferences ->  //Gelen preferences nesnesinden bizim istediğimiz değeri çıkarıyoruz.
        preferences[darkModeKey] ?: false //dark_mode anahtarındaki değeri oku.Eğer henüz hiç değer kaydedilmemişse varsayılan olarak false ver.
    }

    suspend fun saveTheme(isDark : Boolean ){
        context.dataStore.edit { preferences ->
            preferences[darkModeKey] = isDark
        }
    }
    //Kullanıcı tema değiştirdiğinde:
    //gelen boolean değeri
    //dark_mode anahtarına yazıyor
    //Yani kalıcı kaydediyor.
}

