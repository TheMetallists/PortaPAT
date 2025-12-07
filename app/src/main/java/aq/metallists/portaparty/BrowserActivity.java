package aq.metallists.portaparty;

import android.graphics.Color;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import aq.metallists.portaparty.databinding.ActivityBrowserBinding;
import libportapat.Libportapat;

public class BrowserActivity extends AppCompatActivity {
    private ActivityBrowserBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBrowserBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        androidx.appcompat.widget.Toolbar tb = findViewById(R.id.tbMainToolbar2);
        tb.setTitleTextColor(Color.WHITE);
        tb.setTitle(Libportapat.getVersionStr("Porta Browser"));
        setSupportActionBar(tb);

        WebView vue = findViewById(R.id.webvw);
        vue.getSettings().setJavaScriptEnabled(true);
        vue.getSettings().setDomStorageEnabled(true);
        vue.setWebViewClient(new WebViewClient());
        Libportapat.setRootPath(getApplicationContext().getFilesDir().getAbsolutePath());
        vue.loadUrl(Libportapat.getUrlForBrowsers());
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.browsermenu, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.bwmReload) {
            WebView vue = findViewById(R.id.webvw);
            vue.reload();
            return true;
        }
        if (id == R.id.bwmHome) {
            WebView vue = findViewById(R.id.webvw);
            Libportapat.setRootPath(getApplicationContext().getFilesDir().getAbsolutePath());
            vue.loadUrl(Libportapat.getUrlForBrowsers());
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}