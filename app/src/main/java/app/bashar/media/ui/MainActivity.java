package app.bashar.media.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import app.bashar.media.R;

public class MainActivity extends AppCompatActivity {

    public static final String APP_NAME = "BASHAR";
    public static final String DEVELOPER_NAME = "BASHAR";
    public static final String WHATSAPP_URL = "https://wa.me/967773332124";
    public static final String INSTAGRAM_URL = "https://www.instagram.com/sjn5t?gwpx=OTA0N2N1c250dGU3";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnWhatsapp = findViewById(R.id.btnWhatsapp);
        Button btnInstagram = findViewById(R.id.btnInstagram);

        if (btnWhatsapp != null) {
            btnWhatsapp.setOnClickListener(v -> openWhatsApp());
        }
        if (btnInstagram != null) {
            btnInstagram.setOnClickListener(v -> openInstagram());
        }
    }

    public void openWhatsApp() {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(WHATSAPP_URL)));
        } catch (Exception e) {
            Toast.makeText(this, "تعذر فتح واتساب", Toast.LENGTH_SHORT).show();
        }
    }

    public void openInstagram() {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(INSTAGRAM_URL));
            intent.setPackage("com.instagram.android");
            startActivity(intent);
        } catch (Exception e) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(INSTAGRAM_URL)));
        }
    }
}
