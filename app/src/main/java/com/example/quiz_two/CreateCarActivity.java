package com.example.quiz_two;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CreateCarActivity extends AppCompatActivity {
    private Spinner colorSpinner, brandSpinner;
    private EditText plateNoEditText;
    private Button createButton, viewCarsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_car);

        initViews();
        setupSpinners();
        setupButtons();
    }

    private void initViews() {
        colorSpinner = findViewById(R.id.colorSpinner);
        brandSpinner = findViewById(R.id.brandSpinner);
        plateNoEditText = findViewById(R.id.plateNoEditText);
        createButton = findViewById(R.id.createButton);
        viewCarsButton = findViewById(R.id.viewCarsButton);
    }

    private void setupSpinners() {
        String[] colors = {"Red", "Blue", "Black", "White", "Silver", "Green"};
        String[] brands = {"Toyota", "Honda", "BMW", "Mercedes", "Audi", "Ford"};

        ArrayAdapter<String> colorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, colors);
        colorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        colorSpinner.setAdapter(colorAdapter);

        ArrayAdapter<String> brandAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, brands);
        brandAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        brandSpinner.setAdapter(brandAdapter);
    }

    private void setupButtons() {
        createButton.setOnClickListener(v -> {
            try {
                String color = colorSpinner.getSelectedItem().toString();
                String brand = brandSpinner.getSelectedItem().toString();
                String plateNo = plateNoEditText.getText().toString().trim();

                if (plateNo.isEmpty()) {
                    Toast.makeText(this, "Please enter plate number", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (plateNo.length() < 3) {
                    Toast.makeText(this, "Plate number must be at least 3 characters", Toast.LENGTH_SHORT).show();
                    return;
                }

                Car car = new Car(color, brand, plateNo);
                CarManager.getInstance().addCar(car);
                
                Toast.makeText(this, "Car created successfully!", Toast.LENGTH_SHORT).show();
                plateNoEditText.setText("");
                
            } catch (Exception e) {
                Toast.makeText(this, "Error creating car: " + e.getMessage(), Toast.LENGTH_SHORT).show();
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
}