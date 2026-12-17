
package com.example.roaddamageapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class AdminActivity extends Activity {

    TextView complaintDetails, status;
    Button pendingBtn, approvedBtn, completedBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        complaintDetails = findViewById(R.id.complaintDetails);
        status = findViewById(R.id.status);

        pendingBtn = findViewById(R.id.pendingBtn);
        approvedBtn = findViewById(R.id.approvedBtn);
        completedBtn = findViewById(R.id.completedBtn);

        complaintDetails.setText(
            "Complaint ID: RD001\n" +
            "Location: Main Road\n" +
            "Problem: Road Pothole"
        );

        pendingBtn.setOnClickListener(v ->
            updateStatus("Pending"));

        approvedBtn.setOnClickListener(v ->
            updateStatus("Approved"));

        completedBtn.setOnClickListener(v ->
            updateStatus("Completed"));
    }

    private void updateStatus(String newStatus) {
        status.setText("Status: " + newStatus);

        Toast.makeText(this,
            "Status updated: " + newStatus,
            Toast.LENGTH_SHORT).show();
    }
}
