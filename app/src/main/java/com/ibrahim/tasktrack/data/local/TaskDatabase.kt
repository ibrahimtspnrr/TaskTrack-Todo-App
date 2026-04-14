package com.ibrahim.tasktrack.data.local
import androidx.room.Database
import androidx.room.RoomDatabase


@Database(
    entities = [Task::class],  //Bu veritabanında Task entity’si var demek.-Yani bu veritabanı tasks tablosunu içerecek.
    version = 1, //ilk sürüm
    exportSchema = false, // Room şema geçmişini dışa aktarsın mı sorusuna cevap verir.-Şimdilik bunu false yapıyoruz çünkü başlangıç projesinde şema export süreciyle uğraşmıyoruz.
    )

abstract class TaskDatabase: RoomDatabase() {
    abstract fun taskDao(): TaskDao             //Bu veritabanından TaskDao erişimini sağlar.
}

//veritabanının yapısını tanımlıyor
//Task tablosunu bağlıyor
//TaskDao erişimini tanımlıyor