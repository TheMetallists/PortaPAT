package aq.metallists.portaparty;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import org.w3c.dom.Comment;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import libportapat.Libportapat;

public class PortaService extends Service {
    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private void showToast(String message) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG).show();
            }
        });
    }

    public static final String NOTIFICATION_CHAN = "FG_NOTCHAN_ID";

    private PowerManager.WakeLock wakeLock;
    private WifiManager.WifiLock wifiLock;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        try {
            Libportapat.setRootPath(getApplicationContext().getFilesDir().getAbsolutePath());
            Libportapat.setCachePath(getApplicationContext().getCacheDir().getAbsolutePath());
            Libportapat.setRandomizePort(intent.getBooleanExtra("randomPort", false));
        } catch (Exception x) {
            x.printStackTrace();
            this.showToast("ERROR SETTING CONFIG, SEE LOGCAT.");
            stopSelf();
            return START_NOT_STICKY;
        }

        Intent notificationIntent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(this,
                0, notificationIntent, PendingIntent.FLAG_IMMUTABLE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            // Create the NotificationChannel.

            NotificationChannel mChannel = new NotificationChannel(
                    NOTIFICATION_CHAN,
                    "Foreground service notifications",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            mChannel.setDescription(
                    "Per Android API specifications, each long-running service must be foreground and have a notification"
            );

            NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            nm.createNotificationChannel(mChannel);
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, NOTIFICATION_CHAN)
                .setSmallIcon(R.drawable.trayicon)
                .setContentTitle("PortaPAT is running")
                .setContentText("Click here to configure/stop PortaPAT.")
                .setOngoing(true)
                .setContentIntent(pendingIntent)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        startForeground(1, builder.build());

        PowerManager powerManager = (PowerManager) getSystemService(POWER_SERVICE);
        wakeLock = powerManager.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "PortaParty::PORTALOCK");
        wakeLock.acquire(788400000000L); // 25 years, should do the trick
        WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(WIFI_SERVICE);
        WifiManager.WifiLock wifiLock = wifiManager.createWifiLock(WifiManager.WIFI_MODE_FULL, "PortaParty::PortaWifiLock");
        wifiLock.acquire();

        try {
            Libportapat.start();
        } catch (Exception x) {
            x.printStackTrace();
            String msg = x.getMessage();
            if (msg == null) {
                msg = "<UNK!>";
            }
            showToast("ERROR STARTING THE SERVICE: \n".concat(msg));
            stopSelf();
        }


        return START_NOT_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (wakeLock != null && wakeLock.isHeld())
            wakeLock.release();
        if (wifiLock != null && wifiLock.isHeld())
            wifiLock.release();
        Libportapat.stop();
    }

}
