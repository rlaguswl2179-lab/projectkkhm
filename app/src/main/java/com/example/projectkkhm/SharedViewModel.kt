package com.example.projectkkhm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {
    private val _shoeCount = MutableLiveData(0)
    val shoeCount: LiveData<Int> = _shoeCount

    private val _shoeList = MutableLiveData<MutableList<String>>(mutableListOf())
    val shoeList: LiveData<MutableList<String>> = _shoeList

    fun addShoe(shoeName: String) {
        _shoeList.value?.add(shoeName)
        _shoeList.value = _shoeList.value // trigger observers
        _shoeCount.value = (_shoeCount.value ?: 0) + 1
    }
}