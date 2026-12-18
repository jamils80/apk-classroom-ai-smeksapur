package id.sch.smkn1purwoasri.classroomai;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;

public class MainActivity extends AppCompatActivity {

    private static final String TARGET_URL = "https://jamils80.github.io/manajemen-classroom-ai/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        launchClassroomAI();
        // Langsung tutup launcher agar setiap klik ikon APK selalu membuka ulang tab dengan bersih
        finish();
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

        // Memastikan Android selalu mengangkat/membuka jendela Custom Tab ke layar depan
        customTabsIntent.intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

        try {
            customTabsIntent.intent.setPackage("com.android.chrome");
            customTabsIntent.launchUrl(this, uri);
        } catch (Exception e) {
            try {
                customTabsIntent.intent.setPackage(null);
                customTabsIntent.launchUrl(this, uri);
            } catch (Exception ex) {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, uri);
                browserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(browserIntent);
            }
        }
    }
}
