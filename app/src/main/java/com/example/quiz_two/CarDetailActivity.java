package com.example.quiz_two;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CarDetailActivity extends AppCompatActivity {
    private TextView regNoText, brandText, colorText, plateText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_detail);

        initViews();
        loadCarDetails();
    }

    private void initViews() {
        regNoText = findViewById(R.id.regNoText);
        brandText = findViewById(R.id.brandText);
        colorText = findViewById(R.id.colorText);
        plateText = findViewById(R.id.plateText);
    }

    private void loadCarDetails() {
        try {
            Car car = (Car) getIntent().getSerializableExtra("selected_car");
            
            if (car != null) {
                regNoText.setText("Reg Number: " + car.getRegNo());
                brandText.setText("Brand: " + car.getBrand());
                colorText.setText("Color: " + car.getColor());
                plateText.setText("Plate Number: " + car.getPlateNo());
            } else {
                Toast.makeText(this, "No car data found", Toast.LENGTH_SHORT).show();
                finish();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error loading car details: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}