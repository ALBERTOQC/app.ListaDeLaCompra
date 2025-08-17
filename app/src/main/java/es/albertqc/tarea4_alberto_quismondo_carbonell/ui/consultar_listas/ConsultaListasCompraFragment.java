package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import es.albertqc.tarea4_alberto_quismondo_carbonell.databinding.FragmentConsultaListasCompraBinding;

//Lanza el DialogoPrincipal nada más abrir el fragmento o también desde un botón.
public class ConsultaListasCompraFragment extends Fragment{

    private FragmentConsultaListasCompraBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentConsultaListasCompraBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // Mostrar el diálogo de listas recientes al cargar el fragmento
      DialogoInicial dialogoInicial = new DialogoInicial();
      dialogoInicial.show(requireActivity().getSupportFragmentManager(),"DialogoInicial");

        // Botón para visualizar listas registradass
        Button btnVerList = binding.btnVerList;
        btnVerList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogoInicial.show(requireActivity().getSupportFragmentManager(),"DialogoInicial");
            }
        });

        return root;
    }
}