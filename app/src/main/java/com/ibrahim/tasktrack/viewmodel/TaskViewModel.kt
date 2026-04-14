package com.ibrahim.tasktrack.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ibrahim.tasktrack.data.local.Task
import com.ibrahim.tasktrack.data.repository.TaskRepository
import com.ibrahim.tasktrack.ui.screen.TaskFilter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class TaskViewModel(
    private val repository: TaskRepository
): ViewModel()

{
    private val _selectedFilter = MutableStateFlow(TaskFilter.ALL)  //Çünkü uygulama ilk açıldığında:tüm görevleri görmek istiyoruz
    val selectedFilter: StateFlow<TaskFilter> = _selectedFilter

    val tasks = combine (repository.allTasks,selectedFilter){taskList ,filter ->
        when(filter){ //Burada filtreye göre karar veriyoruz.
            TaskFilter.ALL -> taskList  //Eğer filtre tümü ise, görevlerin tamamını göster.
            TaskFilter.COMPLETED -> taskList.filter { it.isCompleted } //Sadece tamamlanan görevleri göster.
            TaskFilter.PENDING -> taskList.filter { !it.isCompleted } //Sadece tamamlanmayan görevleri göster.
        }
    }.stateIn(
        scope = viewModelScope,  //Bu state, ViewModel’in yaşam döngüsüne bağlı çalışsın.
        started = SharingStarted.WhileSubscribed(5000),// UI bu veriyi kullanıyorsa akış aktif olsun-kısa süreli abonelik kesilmelerinde hemen kapanmasın
        initialValue = emptyList()  //Uygulama ilk açıldığında henüz veri gelmemiş olabilir. Bu durumda başlangıç değeri boş liste olsun.
    )


    fun setFilter (filter: TaskFilter){
        _selectedFilter.value = filter    //Kullanıcı ekranda bir filtre seçtiğinde:-ALL-COMPLETED-PENDING-bu fonksiyon çağrılacak ve ViewModel içindeki filtre state’i değişecek.
    }//selectedFilter değiştiği için combine(...) yeniden çalışacak ve tasks listesi otomatik güncellenecek.

    fun addTask(title: String)
    {
        val trimmedTitle=title.trim()   //Kullanıcının yazdığı metnin başındaki ve sonundaki boşlukları temizler.
        if(trimmedTitle.isEmpty()) return  //Eğer kullanıcı boş görev eklemeye çalışırsa işlemi durduruyoruz.

        viewModelScope.launch{   //Burada coroutine başlatıyoruz.Neden? Çünkü repository.insertTask(...) zincirinin sonunda Room’un suspend fonksiyonu var.
           // Yani bunu doğrudan çağıramayız. Coroutine içinde çağırmamız gerekir.

            val task = Task (title = trimmedTitle) //Yeni bir görev oluşturuyoru-sadece title verdik.Neden diğer alanları vermedik? Çünkü Task modelinde varsayılanlar vardı:
            repository.insertTask(task)//Görevi repository üzerinden veritabanına ekliyoruz.
        }
    }

    fun toggleTaskCompletion(task:Task)
    {
        viewModelScope.launch {
            val updatedTask = task.copy(isCompleted = !task.isCompleted)  //Kullanıcı checkbox’a bastığında:görev tamamlanmadıysa tamamlandı yap
                    //tamamlandıysa tekrar tamamlanmadı yap Yani boolean değeri tersine çeviriyoruz.
            repository.updateTask(updatedTask) //Tersine çevrilmiş görev bilgisini veritabanına kaydediyoruz.
        }
    }

    fun deleteTask(task: Task)
    {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }





}