package com.example.quiz_two;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.quiz_two.backgroundservice.ServiceManager;

public class CreateCarActivity extends AppCompatActivity {
    private EditText colorEditText, brandEditText, plateNoEditText, regNoEditText;
    private Button createButton, viewCarsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_car);

        initViews();
        setupButtons();
        ServiceManager.startCarMonitorService(this);
    }

    private void initViews() {
        regNoEditText = findViewById(R.id.regNoEditText);
        colorEditText = findViewById(R.id.colorEditText);
        brandEditText = findViewById(R.id.brandEditText);
        plateNoEditText = findViewById(R.id.plateNoEditText);
        createButton = findViewById(R.id.createButton);
        viewCarsButton = findViewById(R.id.viewCarsButton);
    }

    private void setupButtons() {
        createButton.setOnClickListener(v -> {
            try {
                String regNo = regNoEditText.getText().toString().trim();
                String color = colorEditText.getText().toString().trim();
                String brand = brandEditText.getText().toString().trim();
                String plateNo = plateNoEditText.getText().toString().trim();

                if (regNo.isEmpty() || color.isEmpty() || brand.isEmpty() || plateNo.isEmpty()) {
                    Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (plateNo.length() < 3) {
                    Toast.makeText(this, "Plate number must be at least 3 characters", Toast.LENGTH_SHORT).show();
                    return;
                }

                Car car = new Car(regNo, color, brand, plateNo);
                CarManager.getInstance().addCar(car);
                
                Toast.makeText(this, "Car registered successfully!", Toast.LENGTH_SHORT).show();
                clearFields();
                
            } catch (Exception e) {
                Toast.makeText(this, "Error registering car: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        viewCarsButton.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(CreateCarActivity.this, ViewCarsActivity.class);
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "Error opening view cars screen", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void clearFields() {
        regNoEditText.setText("");
        colorEditText.setText("");
        brandEditText.setText("");
        plateNoEditText.setText("");
    }
}
