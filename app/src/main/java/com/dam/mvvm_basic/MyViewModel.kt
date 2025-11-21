package com.dam.mvvm_basic

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class MyViewModel(): ViewModel() {

    // etiqueta para logcat
    private val TAG_LOG = "miDebug"

    private var _cuentaRegresivaLiveData = MutableLiveData<String>()

    val cuentaRegresivaLiveData : LiveData<String> get() = _cuentaRegresivaLiveData
    var estadosAuxiliares = EstadosAuxiliares.AUX1.txt

    // estados del juego
    // usamos LiveData para que la IU se actualice
    // patron de diseño observer
    val estadoLiveData: MutableLiveData<Estados> = MutableLiveData(Estados.INICIO)

    init {
        _cuentaRegresivaLiveData.value = Datos.contador
    }

    // este va a ser nuestra lista para la secuencia random
    // usamos mutable, ya que la queremos modificar
    var _numbers = mutableStateOf(0)

    // inicializamos variables cuando instanciamos
    init {
        // estado inicial
        Log.d(TAG_LOG, "Inicializamos ViewModel - Estado: ${estadoLiveData.value}")
    }

    /**
     * crear entero random
     */
    fun crearRandom() {
        // cambiamos estado, por lo tanto la IU se actualiza
        estadoLiveData.value = Estados.GENERANDO
        _numbers.value = (0..3).random()
        Log.d(TAG_LOG, "creamos random ${_numbers.value} - Estado: ${estadoLiveData.value}")
        actualizarNumero(_numbers.value)
    }

    fun actualizarNumero(numero: Int) {
        Log.d(TAG_LOG, "actualizamos numero en Datos - Estado: ${estadoLiveData.value}")
        Datos.numero = numero
        // cambiamos estado, por lo tanto la IU se actualiza
        estadoLiveData.value = Estados.ADIVINANDO
    }

    /**
     * comprobar si el boton pulsado es el correcto
     * @param ordinal: Int numero de boton pulsado
     * @return Boolean si coincide TRUE, si no FALSE
     */
    fun comprobar(ordinal: Int): Boolean {
        if (ordinal == Datos.numero) {
            estadosAuxiliares = EstadosAuxiliares.AUX6.txt
            Log.d(TAG_LOG, "es correcto")
            estadoLiveData.value = Estados.INICIO
            return  true
        }

        else {
            estadosAuxiliares = EstadosAuxiliares.AUX6.txt
            Log.d(TAG_LOG, "no es correcto")
            estadoLiveData.value = Estados.ADIVINANDO
            return  false
        }
    }
    fun comprobarCuenta(cuentaRegresiva: String) {
        if(cuentaRegresiva == "1"){
            estadosAuxiliares = EstadosAuxiliares.AUX6.txt
            Log.d(TAG_LOG, "cuenta regresiva incorrecta")
            estadoLiveData.value = Estados.INICIO
        }
    }

    /**
     * Corutina que lanza estados auxiliares
     * se pasa el numero del aux a cada estado
     */
    fun estadosAuxiliares() {
        viewModelScope.launch {
            //estados auxiliares
            estadosAuxiliares = EstadosAuxiliares.AUX1.txt
            setCuentaRegresiva(estadosAuxiliares)
            //agg mas estados
            Log.d(TAG_LOG, estadosAuxiliares)
            delay(1500)

            estadosAuxiliares = EstadosAuxiliares.AUX2.txt
            setCuentaRegresiva(estadosAuxiliares)
            Log.d(TAG_LOG, estadosAuxiliares)
            delay(1500)

            estadosAuxiliares = EstadosAuxiliares.AUX3.txt
            setCuentaRegresiva(estadosAuxiliares)
            Log.d(TAG_LOG, estadosAuxiliares)
            delay(1500)
            estadosAuxiliares = EstadosAuxiliares.AUX4.txt
            setCuentaRegresiva(estadosAuxiliares)
            Log.d(TAG_LOG, estadosAuxiliares)
            delay(1500)
            estadosAuxiliares = EstadosAuxiliares.AUX5.txt
            comprobarCuenta(estadosAuxiliares)
            setCuentaRegresiva(estadosAuxiliares)
            Log.d(TAG_LOG, estadosAuxiliares)
            delay(1500)
        }
    }
    fun setCuentaRegresiva(cuentaAuxiliar: String){
        Datos.contador = cuentaAuxiliar
        _cuentaRegresivaLiveData.value = Datos.contador
    }

    fun getCuentaRegresiva(): String {
        return Datos.contador
    }
}