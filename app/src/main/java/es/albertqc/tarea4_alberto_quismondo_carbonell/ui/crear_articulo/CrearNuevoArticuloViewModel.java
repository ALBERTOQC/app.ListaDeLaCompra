package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_articulo;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class CrearNuevoArticuloViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public CrearNuevoArticuloViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("CREA UN NUEVO PRODUCTO");
    }

    public LiveData<String> getText() {
        return mText;
    }
}