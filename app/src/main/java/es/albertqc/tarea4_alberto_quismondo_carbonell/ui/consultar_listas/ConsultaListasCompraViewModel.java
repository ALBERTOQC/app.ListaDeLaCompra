package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ConsultaListasCompraViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public ConsultaListasCompraViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Consultar Listas de La Compra");
    }

    public LiveData<String> getText() {
        return mText;
    }
}