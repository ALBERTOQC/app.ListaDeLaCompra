package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
//se usa para manejar datos relacionados con la nueva lista de la compra
public class CrearListaViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public CrearListaViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("CREA TU NUEVA LISTA");
    }

    public LiveData<String> getText() {

        return mText;
    }
}