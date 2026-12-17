
package com.example.roaddamageapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class TrackActivity extends Activity {

    EditText complaintId;
    Button trackBtn;
    TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_track);

        complaintId = findViewById(R.id.complaintId);
        trackBtn = findViewById(R.id.trackBtn);
        status = findViewById(R.id.status);

        trackBtn.setOnClickListener(v -> {

            String id = complaintId.getText().toString().trim();

            if (id.isEmpty()) {
                Toast.makeText(this,
                    "Enter Complaint ID",
                    Toast.LENGTH_SHORT).show();
            } else {
                status.setText(
                    "Complaint ID: " + id +
                    "\nStatus: Pending"
                );
            }
        });
    }
}
