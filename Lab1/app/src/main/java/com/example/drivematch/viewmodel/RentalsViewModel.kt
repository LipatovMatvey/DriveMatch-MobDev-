package com.example.drivematch.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.drivematch.data.RentalRepository
import com.example.drivematch.model.Car
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

sealed interface RentalEvent {
    data object Created : RentalEvent
    data object Failed : RentalEvent
}

class RentalsViewModel(
    private val rentalRepository: RentalRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RentalsUiState())
    val uiState: StateFlow<RentalsUiState> = _uiState.asStateFlow()

    private val _events = Channel<RentalEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        viewModelScope.launch {
            rentalRepository.getRentalItems().collect { items ->
                _uiState.update { it.copy(items = items) }
            }
        }
        loadRentals()
    }

    /**
     * Обновление данных об автомобилях для списка аренд
     */
    fun loadRentals() {
        viewModelScope.launch {
            try {
                rentalRepository.refreshCars()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("RentalsViewModel", "load failed", e)
            }
        }
    }

    /**
     * Создание аренды выбранного автомобиля на выбранное количество часов
     */
    fun onConfirmRent() {
        val state = _uiState.value
        val car = state.selectedCar ?: return
        if (state.isSubmitting) return
        _uiState.update { it.copy(isSubmitting = true) }
        viewModelScope.launch {
            try {
                rentalRepository.createRental(car.id, state.hours)
                _events.trySend(RentalEvent.Created)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("RentalsViewModel", "create failed", e)
                _events.trySend(RentalEvent.Failed)
            } finally {
                _uiState.update { it.copy(isSubmitting = false) }
            }
        }
    }

    /**
     * Выбор автомобиля для аренды со сбросом количества часов до минимального
     */
    fun selectCar(car: Car) {
        _uiState.update {
            it.copy(selectedCar = car, hours = MIN_RENT_HOURS)
        }
    }

    /**
     * Отмена аренды по её идентификатору
     */
    fun cancelRental(rentalId: Int) {
        viewModelScope.launch {
            try {
                rentalRepository.cancelRental(rentalId)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("RentalsViewModel", "cancel failed", e)
            }
        }
    }

    /**
     * Увеличение срока аренды на час
     */
    fun onIncreaseHours() {
        _uiState.update { state ->
            if (state.hours >= MAX_RENT_HOURS) state
            else state.copy(hours = state.hours + 1)
        }
    }

    /**
     * Уменьшение срока аренды на час
     */
    fun onDecreaseHours() {
        _uiState.update { state ->
            if (state.hours <= MIN_RENT_HOURS) state
            else state.copy(hours = state.hours - 1)
        }
    }

}