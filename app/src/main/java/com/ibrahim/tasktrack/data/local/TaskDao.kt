package com.ibrahim.tasktrack.data.local
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query ("SELECT * FROM tasks ORDER BY createdAt DESC")   //tasks tablosundaki tüm kayıtları getirir-en yeni görevler üstte olur-sonucu canlı veri akışı olarak verir
    fun getAllTasks(): Flow<List<Task>>  //Bu bir Flow döndürüyor. -Yani zaten asenkron veri akışı mantığında çalışıyor.O yüzden ayrıca suspend olmasına gerek yok.

    @Insert
    suspend fun insertTask(task: Task)  //suspend diyerek bunu coroutine içinde çağrılacak hale getiriyoruz.

    @Update
    suspend fun updateTask(task : Task) //Bu, mevcut kaydı güncelleyecek.-Örnek:isCompleted = false iken true yapmak

    @Delete
    suspend fun deleteTask(task: Task) //Bu da verilen görevi siler.

    //insert/update/delete.Bunlar tek seferlik işlemler.Veritabanına yazma/silme/güncelleme yaptıkları için suspend kullanıyoruz.

    //Buradaki en önemli mantık: Entity = tablo,  DAO = tabloyla konuşan katman

    //Neden database sınıfı gerekiyor?
    //Çünkü Room sadece entity ve dao ile çalışmaz.
    //Bunların bir veritabanı içinde tanımlanması gerekir.
    //Yani Room’un şuna ihtiyacı var:
    //“hangi tablolar var?”
    //“hangi DAO’ları kullanacağım?”
    //“hangi veritabanı sınıfına bağlıyım?”
    //Bu yüzden TaskDatabase oluşturuyoruz
}
