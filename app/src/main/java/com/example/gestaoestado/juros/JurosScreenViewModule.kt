package com.example.gestaoestado.juros

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.gestaoestado.calculos.calcularJuros
import com.example.gestaoestado.calculos.calcularMontante

class JurosScreenViewModule: ViewModel() {
    private val _capital = MutableLiveData<String>()
    private val _tempo = MutableLiveData<String>()
    private val _taxa = MutableLiveData<String>()
    private val _juros = MutableLiveData<Double>()
    private val _montante = MutableLiveData<Double>()

    var capital: LiveData<String> = _capital
    var tempo: LiveData<String> = _tempo
    var taxa: LiveData<String> = _taxa
    var juros: LiveData<Double> = _juros
    var montante: LiveData<Double> = _montante

    fun onCapitalChanged(novoCapital: String){
        _capital.value = novoCapital
    }
    fun onTempoChanged(novoTempo: String){
        _tempo.value = novoTempo
    }
    fun onTaxaChanged(novoTaxa: String){
        _taxa.value = novoTaxa
    }
    fun calcularJurosInvestimento(){
        _juros.value = calcularJuros(
            capital = _capital.value!!.toDouble(),
            taxa = _taxa.value!!.toDouble(),
            tempo = _tempo.value!!.toDouble(),
        )
    }
    fun calcularMontanteInvestimento(){
        _montante.value = calcularMontante(
            capital = _capital.value!!.toDouble(),
            juros = _juros.value!!
        )
    }
}