
package com.example.womensafetyalert;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);
        layout.setGravity(Gravity.CENTER);

        TextView title = new TextView(this);
        title.setText("WOMEN SAFETY APPLICATION");
        title.setTextSize(23);
        title.setGravity(Gravity.CENTER);

        layout.addView(title);

        Button sos = new Button(this);
        sos.setText("SOS EMERGENCY");

        sos.setOnClickListener(v -> {
            Intent intent = new Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:112")
            );
            startActivity(intent);
        });

        layout.addView(sos);

        Button contacts = new Button(this);
        contacts.setText("EMERGENCY CONTACTS");

        contacts.setOnClickListener(v ->
            Toast.makeText(this,
                "Emergency Contacts Feature",
                Toast.LENGTH_SHORT).show()
        );

        layout.addView(contacts);

        Button location = new Button(this);
        location.setText("SHARE LOCATION");

        location.setOnClickListener(v ->
            Toast.makeText(this,
                "Location Sharing Feature",
                Toast.LENGTH_SHORT).show()
        );

        layout.addView(location);

        setContentView(layout);
    }
}
