package ru.myitschool.mte;

import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import ru.myitschool.mte.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView textProgress;
    private Button buttonStart;

    private Handler handler = new Handler();
    private Runnable updateProgressRunnable;

    private long startTime = 0;
    private boolean isRunning = false;


    @Override
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        progressBar = findViewById(R.id.progress_bar_main);
        textProgress = findViewById(R.id.text_progress);
        buttonStart = findViewById(R.id.button_start);

        updateProgressRunnable = new Runnable() {
            @Override
            public void run() {
                updateProgress();
                handler.postDelayed(this, 100);
            }
        };

        buttonStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startProgress();
            }
        });

    }

    private void startProgress() {
        if (isRunning) {
            handler.removeCallbacks(updateProgressRunnable);
        }
        progressBar.setProgress(0);
        textProgress.setText("0");

        startTime = SystemClock.elapsedRealtime();
        isRunning = true;

        handler.post(updateProgressRunnable);
    }

    private void updateProgress() {
        if (!isRunning) return;
        long elapsedTime = SystemClock.elapsedRealtime() - startTime;
        double progressValue = 100 * Math.sqrt(elapsedTime / 10000.0);
        int progress = (int) progressValue;
        if (progress > 100) {
            progress = 100;
            handler.removeCallbacks(updateProgressRunnable);
            isRunning = false;
        }
        progressBar.setProgress(progress);
        textProgress.setText(String.valueOf(progress));
    }
}
