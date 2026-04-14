package com.ibrahim.tasktrack.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ibrahim.tasktrack.data.repository.TaskRepository

//factory olacak
//dışarıdan repository alacak
//gerektiğinde TaskViewModel üretecek


class TaskViewModelFactory(
    private val repository: TaskRepository   //bu sınıf factory’dir repository alır ViewModel üretebilir
) : ViewModelProvider.Factory

{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {  //Android sistemi burada factory’ye der ki:bana şu ViewModel sınıfını üret Sen de bu fonksiyonla cevap verirsin.
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) { //istenen ViewModel gerçekten TaskViewModel mi? Eğer evetse, onu üretiyoruz.
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}


