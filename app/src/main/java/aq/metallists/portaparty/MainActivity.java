package aq.metallists.portaparty;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import aq.metallists.portaparty.databinding.ActivityMainBinding;
import libportapat.Libportapat;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private Handler handler = new Handler();
    private Button startStopBtn;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        androidx.appcompat.widget.Toolbar tb = findViewById(R.id.tbMainToolbar);
        tb.setTitleTextColor(Color.WHITE);
        tb.setTitle(Libportapat.getVersionStr("Porta PAT"));
        setSupportActionBar(tb);

        ToggleButton tbRandomPort = findViewById(R.id.tbRandomPort);
        status = findViewById(R.id.tvStatus);
        status.setText(R.string.stStandingBy);

        startStopBtn = findViewById(R.id.btnStartStop);
        startStopBtn.setOnClickListener(view -> {
            if (isServiceRunning()) {
                getApplicationContext().stopService(new Intent(getApplicationContext(), PortaService.class));
            } else {
                Intent startIntent = new Intent(getApplicationContext(), PortaService.class);
                startIntent.putExtra("randomPort", tbRandomPort.isChecked());
                getApplicationContext().startService(startIntent);
            }
        });


        Button openOutside = findViewById(R.id.btnOpenOutside);
        openOutside.setOnClickListener(view -> {
            Libportapat.setRootPath(getApplicationContext().getFilesDir().getAbsolutePath());
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(Libportapat.getUrlForBrowsers()));
            startActivity(browserIntent);
        });

        Button openInside = findViewById(R.id.btnOpenInside);
        openInside.setOnClickListener(view -> {
            if (!isServiceRunning()) {
                Toast.makeText(this, R.string.sBwmNotRunning, Toast.LENGTH_LONG).show();
                return;
            }
            Intent intent = new Intent(MainActivity.this, BrowserActivity.class);
            startActivity(intent);
        });

        Button editConfig = findViewById(R.id.btnEditConfig);
        editConfig.setOnClickListener(view -> {
            if (isServiceRunning()) {
                Toast.makeText(this, R.string.warnCfgApprunning, Toast.LENGTH_LONG).show();
                return;
            }
            Intent intent = new Intent(MainActivity.this, ConfigActivity.class);
            startActivity(intent);
        });

        handler.post(updateTimerThread);

    }


    public boolean isServiceRunning() {
        ActivityManager manager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);

        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (PortaService.class.getName().equals(service.service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    private Runnable updateTimerThread = new Runnable() {
        public void run() {
            if (isServiceRunning()) {
                startStopBtn.setText("STOP");
                status.setText(R.string.stRunning);
            } else {
                startStopBtn.setText("START");
                status.setText(R.string.stStopped);
            }

            handler.postDelayed(this, 500);
        }
    };

    // Best practice: Stop the handler updates when the activity stops
    @Override
    protected void onPause() {
        super.onPause();
        // Stop the repeating messages
        handler.removeCallbacks(updateTimerThread);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Restart the updates if coming back from onPause
        // Note: startTime tracking might need adjustment here for perfect accuracy after long pauses
        handler.post(updateTimerThread);
    }

}