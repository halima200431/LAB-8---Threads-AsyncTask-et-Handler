package com.example.lab8_threadsasynctaskethandler;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Références vers les composants de l'interface (IDs mis à jour selon le guide)
    private TextView txtStatus;
    private ProgressBar progressBar;
    private ImageView img;

    // Handler relié au thread principal
    private Handler mainHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        /* 
         * On utilise le layout avec le design moderne (ScrollView, cartes, etc.)
         * mais avec les identifiants du guide.
         */
        setContentView(R.layout.activity_main);

        // Liaison entre XML et Java
        txtStatus = findViewById(R.id.txtStatus);
        progressBar = findViewById(R.id.progressBar);
        img = findViewById(R.id.img);

        Button btnLoadThread = findViewById(R.id.btnLoadThread);
        Button btnCalcAsync = findViewById(R.id.btnCalcAsync);
        Button btnToast = findViewById(R.id.btnToast);

        // Handler qui permet de revenir vers le UI Thread
        mainHandler = new Handler(Looper.getMainLooper());

        // Bouton Toast : il doit toujours répondre rapidement
        btnToast.setOnClickListener(v ->
                Toast.makeText(getApplicationContext(), "UI réactive", Toast.LENGTH_SHORT).show()
        );

        // Bouton Thread
        btnLoadThread.setOnClickListener(v -> loadImageWithThread());

        // Bouton AsyncTask
        btnCalcAsync.setOnClickListener(v -> new HeavyCalcTask().execute());
    }

    /**
     * Méthode utilisant un Thread classique et un Handler pour charger une image.
     */
    private void loadImageWithThread() {

        // Cette partie est exécutée dans le UI Thread
        progressBar.setVisibility(View.VISIBLE);
        progressBar.setProgress(0);
        txtStatus.setText("Statut : chargement image (Thread)...");

        // Création d'un Worker Thread (Thread secondaire)
        new Thread(() -> {

            // Simulation d'un traitement long
            try {
                Thread.sleep(3000); // 3 secondes pour bien tester la réactivité
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Chargement de l'image en arrière-plan
            Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher);

            // Retour vers le UI Thread pour modifier les vues via le Handler
            mainHandler.post(() -> {
                img.setImageBitmap(bitmap);
                progressBar.setVisibility(View.INVISIBLE);
                txtStatus.setText("Statut : image chargée (Thread)");
            });

        }).start();
    }

    /**
     * Classe interne AsyncTask pour effectuer un calcul lourd.
     */
    private class HeavyCalcTask extends AsyncTask<Void, Integer, Long> {

        // Avant le début du calcul (UI Thread)
        @Override
        protected void onPreExecute() {
            progressBar.setVisibility(View.VISIBLE);
            progressBar.setProgress(0);
            txtStatus.setText("Statut : calcul lourd (AsyncTask)...");
        }

        // Pendant le calcul (Worker Thread)
        @Override
        protected Long doInBackground(Void... voids) {
            long result = 0;

            for (int i = 1; i <= 100; i++) {

                // Simulation d'un calcul lourd
                for (int k = 0; k < 200000; k++) {
                    result += (i * k) % 7;
                }

                // Envoie de la progression vers onProgressUpdate
                publishProgress(i);

                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return result;
        }

        // Mise à jour de l'interface pendant le calcul (UI Thread)
        @Override
        protected void onProgressUpdate(Integer... values) {
            int p = values[0];
            progressBar.setProgress(p);
            txtStatus.setText("Progression : " + p + "%");
        }

        // Une fois le calcul terminé (UI Thread)
        @Override
        protected void onPostExecute(Long result) {
            progressBar.setVisibility(View.INVISIBLE);
            txtStatus.setText("Statut : calcul terminé, résultat = " + result);
        }
    }
}
