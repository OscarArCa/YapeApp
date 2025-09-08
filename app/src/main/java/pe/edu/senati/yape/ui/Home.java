package pe.edu.senati.yape.ui;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;

import pe.edu.senati.yape.R;
import pe.edu.senati.yape.databinding.FragmentHomeBinding;

public class Home extends Fragment {

    FragmentHomeBinding binding;
    View view;
    Context context;
    NavController navController;

    // 🚀 Lanzador para la cámara
    private final ActivityResultLauncher<Intent> cameraLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                            Bundle extras = result.getData().getExtras();
                            if (extras != null) {
                                Bitmap imageBitmap = (Bitmap) extras.get("data");
                                Toast.makeText(context, "Foto tomada", Toast.LENGTH_SHORT).show();

                            }
                        } else {
                            Toast.makeText(context, "No se tomó ninguna foto", Toast.LENGTH_SHORT).show();
                        }
                    });

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return view = binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        context = getContext();
        navController = Navigation.findNavController(view);

        // Botón Yapear
        binding.btnYapear.setOnClickListener(v -> navController.navigate(R.id.yapear));

        // Botón Cámara
        binding.btnEscanearQR.setOnClickListener(v -> abrirCamara());

        // Card Saldo
        binding.cvSaldo.setOnClickListener(v -> MostrarSaldo());

        // Card Movimientos -> despliegue
        binding.headerMovimientos.setOnClickListener(v -> toggleMovimientos());

        // Lista de movimientos de ejemplo
        ArrayList<String> movimientos = new ArrayList<>();
        movimientos.add("Pago recibido: S/. 100.00");
        movimientos.add("Transferencia: S/. 50.00");
        movimientos.add("Compra tienda: S/. 30.00");
        movimientos.add("Recarga: S/. 200.00");
        movimientos.add("Pago de servicio: S/. 80.00");
        movimientos.add("Envío recibido: S/. 150.00");

        // Configurar RecyclerView
        MovimientoAdapter adapter = new MovimientoAdapter(movimientos);
        binding.rvMovimientos.setLayoutManager(new LinearLayoutManager(context));
        binding.rvMovimientos.setAdapter(adapter);
        binding.rvMovimientos.setNestedScrollingEnabled(false);
    }

    // --- Abrir cámara ---
    private void abrirCamara() {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {

            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            if (takePictureIntent.resolveActivity(requireActivity().getPackageManager()) != null) {
                cameraLauncher.launch(takePictureIntent);
            } else {
                Toast.makeText(context, "No se encontró aplicación de cámara", Toast.LENGTH_SHORT).show();
            }

        } else {
            ActivityCompat.requestPermissions(requireActivity(),
                    new String[]{Manifest.permission.CAMERA}, 1);
        }
    }

    private void MostrarSaldo() {
        String texto = binding.tvSaldo.getText().toString().trim();
        if (texto.equals("Mostrar Saldo")) {
            binding.tvSaldo.setText("Ocultar Saldo   S/.205.25");
        } else if (texto.startsWith("Ocultar Saldo")) {
            binding.tvSaldo.setText("Mostrar Saldo");
        }
    }

    private void toggleMovimientos() {
        if (binding.contentMovimientos.getVisibility() == View.GONE) {
            expand(binding.contentMovimientos);
            binding.ivArrow.setRotation(180f); // flecha abajo
        } else {
            collapse(binding.contentMovimientos);
            binding.ivArrow.setRotation(0f);   // flecha arriba
        }
    }

    // Animación para expandir
    public static void expand(final View v) {
        v.measure(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        final int targetHeight = v.getMeasuredHeight();

        v.getLayoutParams().height = 0;
        v.setVisibility(View.VISIBLE);

        Animation a = new Animation() {
            @Override
            protected void applyTransformation(float interpolatedTime, Transformation t) {
                v.getLayoutParams().height =
                        interpolatedTime == 1 ? ViewGroup.LayoutParams.WRAP_CONTENT :
                                (int) (targetHeight * interpolatedTime);
                v.requestLayout();
            }

            @Override
            public boolean willChangeBounds() {
                return true;
            }
        };

        a.setDuration((int) (targetHeight / v.getContext().getResources().getDisplayMetrics().density));
        v.startAnimation(a);
    }

    // Animación para colapsar
    public static void collapse(final View v) {
        final int initialHeight = v.getMeasuredHeight();

        Animation a = new Animation() {
            @Override
            protected void applyTransformation(float interpolatedTime, Transformation t) {
                if (interpolatedTime == 1) {
                    v.setVisibility(View.GONE);
                } else {
                    v.getLayoutParams().height =
                            initialHeight - (int) (initialHeight * interpolatedTime);
                    v.requestLayout();
                }
            }

            @Override
            public boolean willChangeBounds() {
                return true;
            }
        };

        a.setDuration((int) (initialHeight / v.getContext().getResources().getDisplayMetrics().density));
        v.startAnimation(a);
    }
}
