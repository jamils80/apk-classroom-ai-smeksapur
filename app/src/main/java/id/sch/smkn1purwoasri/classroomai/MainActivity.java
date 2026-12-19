package id.sch.smkn1purwoasri.classroomai;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;

public class MainActivity extends AppCompatActivity {

    private static final String TARGET_URL = "https://jamils80.github.io/manajemen-classroom-ai/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Tampilan tombol cadangan agar APK tidak pernah tertutup sendiri saat dibuka ulang
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(48, 48, 48, 48);

        TextView title = new TextView(this);
        title.setText("Manajemen Classroom AI\nSMKN 1 Purwoasri");
        title.setTextSize(20);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 0, 0, 32);

        Button btnOpen = new Button(this);
        btnOpen.setText("Buka Aplikasi Classroom AI");
        btnOpen.setOnClickListener(v -> launchClassroomAI());

        layout.addView(title);
        layout.addView(btnOpen);
        setContentView(layout);

        // Buka otomatis saat aplikasi dijalankan
        launchClassroomAI();
    }

    private void launchClassroomAI() {
        Uri uri = Uri.parse(TARGET_URL);
        CustomTabColorSchemeParams colorParams = new CustomTabColorSchemeParams.Builder()
                .setToolbarColor(Color.parseColor("#0D6EFD"))
                .build();

        CustomTabsIntent customTabsIntent = new CustomTabsIntent.Builder()
                .setDefaultColorSchemeParams(colorParams)
                .setShowTitle(true)
                .setUrlBarHidingEnabled(true)
                .build();

        try {
            customTabsIntent.intent.setPackage("com.android.chrome");
            customTabsIntent.launchUrl(this, uri);
        } catch (Exception e) {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, uri);
            startActivity(browserIntent);
        }
    }
}
