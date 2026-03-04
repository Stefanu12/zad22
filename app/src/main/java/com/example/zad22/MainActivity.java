package com.example.zad22;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Layout;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;

public class MainActivity extends AppCompatActivity {

    private TextView infoText;
    private ConstraintLayout layout;
    private TextView licznik;
    private Button but1;
    private int counter;
    private ImageView obraz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        layout = findViewById(R.id.bg);
        licznik = findViewById(R.id.licznik);
        but1 = findViewById(R.id.but);
        obraz = findViewById(R.id.obraz);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        counter = 0;

        infoText = findViewById(R.id.infoText);
        but1.setOnClickListener((view) ->{
            counter++;
            licznik.setText("licznik : " + counter);

        });

    };

    // 1. Metoda tworząca menu na ekranie
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu); // Wskazujemy nasz plik XML
        return true; // Zwracamy true, żeby menu się wyświetliło
    }

    // 2. Metoda obsługująca kliknięcia w opcje
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // Pobieramy ID klikniętego elementu
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            Toast.makeText(this, "Wybrano Ustawienia", Toast.LENGTH_SHORT).show();
            return true;
        }
        else if (id == R.id.action_info) {
            if (infoText != null) {
                infoText.setText("Aplikacja stworzona przez: Jana Kowalskiego");
            } else {
                Toast.makeText(this, "Aplikacja stworzona przez: Jana Kowalskiego", Toast.LENGTH_SHORT).show();
            }
            return true;
        }
        else if (id == R.id.action_favorite) {
            if (infoText != null) {
                Toast.makeText(this, "Dodano do ulubionych", Toast.LENGTH_SHORT).show();
            }
            return true;
        }
        else if (id == R.id.R) {
            if (infoText != null) {
                layout.setBackgroundColor(Color.RED);
            }
            return true;
        }
        else if (id == R.id.G) {
            if (infoText != null) {
                layout.setBackgroundColor(Color.GREEN);
            }
            return true;
        }
        else if (id == R.id.B) {
            if (infoText != null) {
                layout.setBackgroundColor(Color.BLUE);
            }
            return true;
        }
        else if (id == R.id.RESET) {
            if (infoText != null) {
                licznik.setText("licznik: 0");
                counter = 0;
            }
            return true;
        }
        else if (id == R.id.small) {
            if (infoText != null) {
                infoText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
            }
            return true;
        }
        else if (id == R.id.mid) {
            if (infoText != null) {
                infoText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
            }
            return true;
        }
        else if (id == R.id.big) {
            if (infoText != null) {
                infoText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24);
            }
            return true;
        }
        else if (id == R.id.show) {
            if (infoText != null) {
                item.setChecked(!item.isChecked());
                if (item.isChecked()) {
                    obraz.setVisibility(View.VISIBLE);
                } else {
                    obraz.setVisibility(View.GONE);
                }
            }
            return true;
        }
        else if (id == R.id.action_exit) {
            finish(); // Zamyka bieżącą aktywność (to nie zawsze = "ubij aplikację")
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}