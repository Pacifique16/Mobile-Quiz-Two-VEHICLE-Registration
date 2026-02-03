package com.example.quiz_two;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class ViewCarsActivity extends AppCompatActivity {
    private ScrollView carsScrollView;
    private LinearLayout carsContainer;
    private TextView emptyTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_cars);

        initViews();
        loadCars();
    }

    private void initViews() {
        carsScrollView = findViewById(R.id.carsScrollView);
        carsContainer = findViewById(R.id.carsContainer);
        emptyTextView = findViewById(R.id.emptyTextView);
    }

    private void loadCars() {
        try {
            List<Car> cars = CarManager.getInstance().getCars();
            
            if (cars.isEmpty()) {
                carsScrollView.setVisibility(View.GONE);
                emptyTextView.setVisibility(View.VISIBLE);
            } else {
                carsScrollView.setVisibility(View.VISIBLE);
                emptyTextView.setVisibility(View.GONE);
                
                carsContainer.removeAllViews();
                
                for (Car car : cars) {
                    addCarCard(car);
                }
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error loading cars: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void addCarCard(Car car) {
        LinearLayout cardLayout = new LinearLayout(this);
        cardLayout.setOrientation(LinearLayout.VERTICAL);
        cardLayout.setPadding(32, 24, 32, 24);
        cardLayout.setBackgroundColor(Color.parseColor("#F5F5F5"));
        
        // Make card clickable
        cardLayout.setClickable(true);
        cardLayout.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(ViewCarsActivity.this, CarDetailActivity.class);
                intent.putExtra("selected_car", car);
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "Error opening car details", Toast.LENGTH_SHORT).show();
            }
        });
        
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, 24);
        cardLayout.setLayoutParams(cardParams);

        TextView brandText = new TextView(this);
        brandText.setText("Brand: " + car.getBrand());
        brandText.setTextSize(20);
        brandText.setTextColor(Color.BLACK);
        brandText.setPadding(0, 0, 0, 12);

        TextView colorText = new TextView(this);
        colorText.setText("Color: " + car.getColor());
        colorText.setTextSize(18);
        colorText.setTextColor(Color.DKGRAY);
        colorText.setPadding(0, 0, 0, 12);

        TextView plateText = new TextView(this);
        plateText.setText("Plate Number: " + car.getPlateNo());
        plateText.setTextSize(18);
        plateText.setTextColor(Color.DKGRAY);

        TextView tapHint = new TextView(this);
        tapHint.setText("Tap for details");
        tapHint.setTextSize(14);
        tapHint.setTextColor(Color.BLUE);
        tapHint.setPadding(0, 8, 0, 0);

        cardLayout.addView(brandText);
        cardLayout.addView(colorText);
        cardLayout.addView(plateText);
        cardLayout.addView(tapHint);
        
        carsContainer.addView(cardLayout);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCars();
    }
}