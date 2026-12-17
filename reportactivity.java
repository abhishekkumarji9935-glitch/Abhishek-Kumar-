
package com.example.roaddamageapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ReportActivity extends Activity {

    EditText location, description;
    Button submitBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        location = findViewById(R.id.location);
        description = findViewById(R.id.description);
        submitBtn = findViewById(R.id.submitBtn);

        submitBtn.setOnClickListener(v -> {

            String loc = location.getText().toString().trim();
            String desc = description.getText().toString().trim();

            if (loc.isEmpty() || desc.isEmpty()) {
                Toast.makeText(this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                    "Report submitted successfully",
                    Toast.LENGTH_LONG).show();
            }
        });
    }
}
