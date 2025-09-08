package pe.edu.senati.yape.ui;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pe.edu.senati.yape.R;
import pe.edu.senati.yape.databinding.FragmentLoginBinding;
public class Login extends Fragment {

    private FragmentLoginBinding binding;
    View view;
    private NavController navController;


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        return view = binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        navController = Navigation.findNavController(view);

        int[] buttonIds = {
                R.id.btnOne, R.id.btnTwo, R.id.btnThree,
                R.id.btnFour, R.id.btnFive, R.id.btnSix,
                R.id.btnSeven, R.id.btnEight, R.id.btnNine,
                R.id.btnTen
        };


        List<Integer> numeros = new ArrayList<>();
        for (int i = 0; i < buttonIds.length; i++) {
            numeros.add(i);
        }
        Collections.shuffle(numeros);


        for (int i = 0; i < buttonIds.length; i++) {
            Button btn = view.findViewById(buttonIds[i]);
            btn.setText(String.valueOf(numeros.get(i)));

            btn.setOnClickListener(v -> manejarClickNumero(btn.getText().toString()));
        }


        binding.ibDelete.setOnClickListener(v -> manejarClickBorrar());
    }


    private void manejarClickNumero(String numero) {
        String clave = binding.tvClave.getText().toString();
        if (clave.equals("Ingresa tu clave")) {
            binding.tvClave.setText(numero);

        } else if (clave.length()==5) {
            navController.navigate(R.id.home2);
        } else {
            binding.tvClave.setText(binding.tvClave.getText().toString() + numero);
        }
    }

    private void manejarClickBorrar() {
        String texto = binding.tvClave.getText().toString();
        if (texto.equals("Ingresa tu clave") || texto.isEmpty()) {
            return;
        }

        binding.tvClave.setText(texto.substring(0, texto.length() - 1));
    }
}
