package aq.metallists.portaparty;

import static java.util.logging.Level.INFO;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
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
        // configure file inputs
        vue.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(
                    WebView webView,
                    ValueCallback<Uri[]> filePathCallback,
                    FileChooserParams fileChooserParams
            ) {

                if (BrowserActivity.this.filePathCallback != null) {
                    BrowserActivity.this.filePathCallback.onReceiveValue(null);
                }
                BrowserActivity.this.filePathCallback = filePathCallback;

                Intent intent = fileChooserParams.createIntent();
                try {
                    fileChooserLauncher.launch(intent);
                } catch (Exception e) {
                    BrowserActivity.this.filePathCallback = null;
                    return false;
                }
                return true;
            }
            @Override
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                String tag = "WebViewConsole";
                String message = consoleMessage.message() + " (" + consoleMessage.sourceId() + ":" + consoleMessage.lineNumber() + ")";

                switch (consoleMessage.messageLevel()) {
                    case ERROR:
                        Log.e(tag, message);
                        break;
                    case WARNING:
                        Log.w(tag, message);
                        break;
                    case LOG:
                        Log.i(tag, message);
                        break;
                    case DEBUG:
                    case TIP:
                        Log.d(tag, message);
                        break;
                }
                return true;
            }
        });
        Libportapat.setRootPath(getApplicationContext().getFilesDir().getAbsolutePath());
        vue.loadUrl(Libportapat.getUrlForBrowsers());
    }

    private ValueCallback<Uri[]> filePathCallback;
    private final ActivityResultLauncher<Intent> fileChooserLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (filePathCallback == null) return;

                        Uri[] uris = WebChromeClient.FileChooserParams.parseResult(
                                result.getResultCode(),
                                result.getData()
                        );
                        filePathCallback.onReceiveValue(uris);
                        filePathCallback = null;
                    }
            );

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