package aq.metallists.portaparty;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import aq.metallists.portaparty.databinding.ActivityBrowserBinding;
import aq.metallists.portaparty.databinding.ActivityConfigBinding;
import libportapat.Libportapat;

public class ConfigActivity extends AppCompatActivity {
    private ActivityConfigBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityConfigBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        androidx.appcompat.widget.Toolbar tb = findViewById(R.id.tbMainToolbar2);
        tb.setTitleTextColor(Color.WHITE);
        tb.setTitle(Libportapat.getVersionStr("Porta Config"));
        setSupportActionBar(tb);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.configmenu, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.bceLoadConfig) {
            EditText cfgEdit = findViewById(R.id.etConfigEditor);
            cfgEdit.setText(Libportapat.configRead());
            return true;
        }
        if (id == R.id.bceWriteConfig) {
            EditText cfgEdit = findViewById(R.id.etConfigEditor);
            String cfgNew = cfgEdit.getText().toString();

            try {
                Libportapat.configWrite(cfgNew);
                Toast.makeText(this, "Config saved!", Toast.LENGTH_SHORT).show();
            } catch (Exception x) {
                Toast.makeText(this, "Error saving:\n" + x.getMessage(), Toast.LENGTH_LONG).show();
            }

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}