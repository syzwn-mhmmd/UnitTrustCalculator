package com.example.unittrustcalculator;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    EditText etAmount, etRate, etMonths;
    Button btnCalculate;
    TextView tvResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Bind UI elements
        etAmount = view.findViewById(R.id.et_amount);
        etRate = view.findViewById(R.id.et_rate);
        etMonths = view.findViewById(R.id.et_months);
        btnCalculate = view.findViewById(R.id.btn_calculate);
        tvResult = view.findViewById(R.id.tv_result);

        // Set Click Listener
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDividend();
            }
        });

        return view;
    }

    private void calculateDividend() {
        String amountStr = etAmount.getText().toString();
        String rateStr = etRate.getText().toString();
        String monthsStr = etMonths.getText().toString();

        // Validation: Check if empty
        if (amountStr.isEmpty() || rateStr.isEmpty() || monthsStr.isEmpty()) {
            Toast.makeText(getActivity(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Convert to numbers
        double amount = Double.parseDouble(amountStr);
        double rate = Double.parseDouble(rateStr);
        int months = Integer.parseInt(monthsStr);

        // Validation: Max 12 months
        if (months > 12 || months < 1) {
            Toast.makeText(getActivity(), "Months must be between 1 and 12", Toast.LENGTH_SHORT).show();
            return;
        }

        // CALCULATION LOGIC (From Assignment)
        // Monthly Dividend = (Rate / 12) x Invested Fund
        // Note: Rate is percent, so divide by 100.
        // If user enters 5.0, it means 0.05

        double rateDecimal = rate / 100.0;
        double monthlyDividend = (rateDecimal / 12.0) * amount;
        double totalDividend = monthlyDividend * months;

        // Display Result (2 decimal places)
        // String.format("%.2f", value) rounds to 2 decimals
        tvResult.setText("Total Dividend: RM " + String.format("%.2f", totalDividend));
    }
}