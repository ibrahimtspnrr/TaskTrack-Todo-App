package com.ibrahim.tasktrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ibrahim.tasktrack.ui.theme.TaskTrackTheme
import androidx.activity.viewModels    //Activity içinde ViewModel’i lifecycle uyumlu şekilde almak için
import com.ibrahim.tasktrack.data.local.DatabaseProvider  //Database instance oluşturmak için
import com.ibrahim.tasktrack.data.local.Task
import com.ibrahim.tasktrack.data.repository.TaskRepository  //Repository üretmek için
import com.ibrahim.tasktrack.ui.screen.HomeScreen  //Artık gerçek ekranı göstermek için
import com.ibrahim.tasktrack.viewmodel.TaskViewModel //Oluşturulacak ViewModel türü
import com.ibrahim.tasktrack.viewmodel.TaskViewModelFactory// Repository alan ViewModel’i üretmek için
import androidx.compose.runtime.getValue   //by ile state okumak için
import androidx.lifecycle.compose.collectAsStateWithLifecycle  //DataStore’dan gelen Flow<Boolean> değerini Compose içinde state olarak kullanmak için
import androidx.lifecycle.lifecycleScope
import com.ibrahim.tasktrack.datastore.ThemePreferences  //DataStore yöneticimizi oluşturmak için
import kotlinx.coroutines.launch
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val themePreferences by lazy {
        ThemePreferences(applicationContext)
    }
    private val viewModel : TaskViewModel by viewModels {   //Bu, Activity’ye bağlı bir ViewModel oluşturur/alır.
        val database = DatabaseProvider.getDatabase(applicationContext)  //Uygulamanın database instance’ını alıyoruz.
        val repository = TaskRepository(database.taskDao()) //Database içinden DAO’yu alıyoruz ve repository oluşturuyoruz.
        TaskViewModelFactory(repository)  //Son olarak factory’ye repository’yi veriyoruz.
    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val isDarkMode by themePreferences.isDarkMode.collectAsStateWithLifecycle(initialValue = false)
            TaskTrackTheme(darkTheme = isDarkMode) {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    HomeScreen(
                        viewModel = viewModel,
                        isDarkMode=isDarkMode,
                        onThemeToggle = {newValue ->
                            lifecycleScope.launch {
                                themePreferences.saveTheme(newValue)
                            }
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}