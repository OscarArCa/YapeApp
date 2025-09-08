package pe.edu.senati.yape.ui;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import pe.edu.senati.yape.R;
import pe.edu.senati.yape.databinding.FragmentYapearBinding;

public class Yapear extends Fragment {

    FragmentYapearBinding binding;
    View view;
    Context context;
    NavController navController;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentYapearBinding.inflate(inflater, container, false);
        return view = binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        context = getContext();
        navController = Navigation.findNavController(view);

        // Datos de ejemplo (luego lo puedes traer de BD o API)
        List<String[]> contactos = new ArrayList<>();
        contactos.add(new String[]{"Asesor de Senati", "998 106 782"});
        contactos.add(new String[]{"Juan Pérez", "987 654 321"});
        contactos.add(new String[]{"María López", "912 345 678"});
        contactos.add(new String[]{"Carlos Sánchez", "901 222 333"});
        contactos.add(new String[]{"Ana Torres", "944 555 666"});

        // Llenamos dinámicamente el contenedor
        for (String[] contacto : contactos) {
            agregarContacto(contacto[0], contacto[1]);
        }
    }

    private void agregarContacto(String nombre, String telefono) {
        // Inflamos un layout de contacto
        LinearLayout contactoLayout = new LinearLayout(context);
        contactoLayout.setOrientation(LinearLayout.HORIZONTAL);
        contactoLayout.setPadding(0, 24, 0, 24);
        contactoLayout.setClickable(true);
        contactoLayout.setFocusable(true);

        LinearLayout datosLayout = new LinearLayout(context);
        datosLayout.setOrientation(LinearLayout.VERTICAL);
        datosLayout.setPadding(32, 0, 0, 0);

        TextView tvNombre = new TextView(context);
        tvNombre.setText(nombre);
        tvNombre.setTextSize(16);
        tvNombre.setTextColor(ContextCompat.getColor(context, R.color.black));

        TextView tvTelefono = new TextView(context);
        tvTelefono.setText(telefono);

        datosLayout.addView(tvNombre);
        datosLayout.addView(tvTelefono);

        contactoLayout.addView(datosLayout);

        // Click: navegar a yapearA
        contactoLayout.setOnClickListener(v -> navController.navigate(R.id.yapearA));

        // Añadimos el contacto al contenedor
        binding.contenedorContactos.addView(contactoLayout);
    }
}
