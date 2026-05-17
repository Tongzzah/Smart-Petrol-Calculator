package com.example.smartpetrol; // NOTE: Change this package name to match yours

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgPetrolType;
    private RadioButton rbRon95;
    private TextInputEditText etPrice, etUsage;
    private SwitchMaterial switchBudi;
    private MaterialButton btnCalculate;
    private MaterialCardView cardResult;
    private TextView tvTotalCost, tvBudiRebate, tvTotalSaving;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Setup Toolbar for Navigation Menu
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // ADD THIS to hide the default "Smart Petrol" text
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        // 2. Initialize UI Components
        rgPetrolType = findViewById(R.id.rgPetrolType);
        rbRon95 = findViewById(R.id.rbRon95);
        etPrice = findViewById(R.id.etPrice);
        etUsage = findViewById(R.id.etUsage);
        switchBudi = findViewById(R.id.switchBudi);
        btnCalculate = findViewById(R.id.btnCalculate);
        cardResult = findViewById(R.id.cardResult);
        tvTotalCost = findViewById(R.id.tvTotalCost);
        tvBudiRebate = findViewById(R.id.tvBudiRebate);
        tvTotalSaving = findViewById(R.id.tvTotalSaving);

        // Add listener to disable BUDI switch when non-RON95 is selected
        rgPetrolType.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbRon95) {
                switchBudi.setEnabled(true);
            } else {
                switchBudi.setChecked(false); // Turn it off if it was on
                switchBudi.setEnabled(false); // Lock the switch completely
            }
        });

        // 3. Handle Calculation Click
        btnCalculate.setOnClickListener(v -> calculatePetrolCost());
    }

    private void calculatePetrolCost() {
        String priceStr = etPrice.getText().toString();
        String usageStr = etUsage.getText().toString();

        // Validation
        if (priceStr.isEmpty() || usageStr.isEmpty()) {
            Toast.makeText(this, "Please enter price and usage!", Toast.LENGTH_SHORT).show();
            return;
        }

        double pricePerLiter = Double.parseDouble(priceStr);
        double fuelUsage = Double.parseDouble(usageStr);
        boolean isEligible = switchBudi.isChecked();
        boolean isRon95 = rbRon95.isChecked();

        // Step 1: Total petrol cost
        double totalCost = fuelUsage * pricePerLiter;

        // Step 2: BUDI rebate (Applies ONLY if user chose RON95 AND is eligible)
        double budiRebate = 0.0;
        if (isRon95 && isEligible) {
            budiRebate = fuelUsage * 1.99;
        }

        // Step 3: Total saving (Final payable amount based on assignment PDF formula)
        double totalSaving = totalCost - budiRebate;

        // Display Results
        tvTotalCost.setText(String.format("Total Petrol Cost: RM %.2f", totalCost));

        if (budiRebate > 0) {
            tvBudiRebate.setText(String.format("BUDI Rebate: RM %.2f", budiRebate));
            tvBudiRebate.setVisibility(View.VISIBLE);
        } else {
            tvBudiRebate.setVisibility(View.GONE);
        }

        tvTotalSaving.setText(String.format("Total Saving: RM %.2f", totalSaving));

        // Make the results card visible with a cool animation
        cardResult.setVisibility(View.VISIBLE);
        cardResult.setAlpha(0f);
        cardResult.animate().alpha(1f).setDuration(500).start();
    }

    // Connects the menu layout to this Activity
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.nav_menu, menu);
        return true;
    }

    // Handles menu item clicks (Navigation)
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        } else if (id == R.id.nav_home) {
            // Already on home, just show a message
            Toast.makeText(this, "You are on the Home Page", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}