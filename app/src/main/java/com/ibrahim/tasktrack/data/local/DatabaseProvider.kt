package com.ibrahim.tasktrack.data.local
import android.content.Context
import androidx.room.Room


object DatabaseProvider {

    @Volatile
    private var INSTANCE: TaskDatabase? = null

    fun getDatabase(context: Context): TaskDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                TaskDatabase::class.java,
                "task_database"
            ).build()

            INSTANCE = instance
            instance
        }
    }
}



//Akış
//UI → ViewModel → Repository → DAO → Database
//Bu sayede katmanlar birbirine daha temiz bağlanır.