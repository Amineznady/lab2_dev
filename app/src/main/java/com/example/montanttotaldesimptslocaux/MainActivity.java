package com.example.montanttotaldesimptslocaux;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Déclaration des vues
    private EditText editTextNom;
    private EditText editTextAdresse;
    private EditText editTextSurface;
    private EditText editTextNbPieces;
    private CheckBox checkBoxPiscine;
    private Button buttonCalcul;
    private TextView textViewImpotBase;
    private TextView textViewImpotSupp;
    private TextView textViewImpotTotal;

    // Constantes de calcul
    private static final double TAUX_BASE         = 2.0;    // Impôt de base = surface × taux
    private static final double TAUX_PIECE        = 50.0;   // Impôt supplém. = nbPièces × taux
    private static final double SUPPLEMENT_PISCINE = 100.0; // Supplément si piscine cochée

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison avec les vues du layout
        editTextNom        = findViewById(R.id.editTextNom);
        editTextAdresse    = findViewById(R.id.editTextAdresse);
        editTextSurface    = findViewById(R.id.editTextSurface);
        editTextNbPieces   = findViewById(R.id.editTextNbPieces);
        checkBoxPiscine    = findViewById(R.id.checkBoxPiscine);
        buttonCalcul       = findViewById(R.id.buttonCalcul);
        textViewImpotBase  = findViewById(R.id.textViewImpotBase);
        textViewImpotSupp  = findViewById(R.id.textViewImpotSupp);
        textViewImpotTotal = findViewById(R.id.textViewImpotTotal);

        // Clic sur le bouton Calcul
        buttonCalcul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculerImpots();
            }
        });
    }

    /**
     * Calcule et affiche les impôts locaux.
     *
     * Exemple (données de l'image) :
     *   surface  = 120  →  impôt de base       = 120 × 2.0        = 240.0
     *   nbPièces = 4    →  impôt supplémentaire = 4 × 50.0         = 200.0
     *   piscine cochée  →  + 100.0              = 300.0 (total sup)
     *   impôt total     = 240.0 + 300.0         = 540.0
     */
    private void calculerImpots() {

        String strSurface  = editTextSurface.getText().toString().trim();
        String strNbPieces = editTextNbPieces.getText().toString().trim();

        // Validation : champs obligatoires
        if (strSurface.isEmpty() || strNbPieces.isEmpty()) {
            Toast.makeText(this,
                    "Veuillez remplir la surface et le nombre de pièces.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        double surface;
        int nbPieces;

        try {
            surface  = Double.parseDouble(strSurface);
            nbPieces = Integer.parseInt(strNbPieces);
        } catch (NumberFormatException e) {
            Toast.makeText(this,
                    "Valeurs numériques invalides.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Calcul
        double impotBase = surface * TAUX_BASE;
        double impotSupp = nbPieces * TAUX_PIECE;

        if (checkBoxPiscine.isChecked()) {
            impotSupp += SUPPLEMENT_PISCINE;
        }

        double impotTotal = impotBase + impotSupp;

        // Affichage
        textViewImpotBase.setText("Impôt de base : " + impotBase);
        textViewImpotSupp.setText("impôt supplémentaire : " + impotSupp);
        textViewImpotTotal.setText("impôt Total : " + impotTotal);
    }
}