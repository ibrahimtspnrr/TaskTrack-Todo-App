package com.ibrahim.tasktrack.data.local
import  androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName= "tasks") //Room’a diyoruz ki: bu sınıf tablo olacak -tablonun adı tasks olsun

data class Task (
    @PrimaryKey(autoGenerate = true) // id bu tablonun benzersiz alanı-yeni kayıt eklenince id’yi sen otomatik ver
    val id:Int = 0, // görev id
    val title : String, // görev başlığı
    val isCompleted : Boolean = false, // görev tamamlandı mı tamamlanmadı mı
    val createdAt : Long = System.currentTimeMillis() // görev oluşturulduğu anda o anki zamanı alacak.
)