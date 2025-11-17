package com.example.zakatgoldcalc;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etWeight, etPrice;
    private RadioButton rbKeep, rbWear;
    private TextView tvTotalValue, tvPayableValue, tvTotalZakat;
    private Button btnCalculate, btnReset;
    private Toolbar myToolbar;
    private MaterialCardView resultsCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // toolbar
        myToolbar = findViewById(R.id.my_toolbar);
        if (myToolbar != null) {
            setSupportActionBar(myToolbar);
            myToolbar.setTitleTextColor(Color.BLACK);
            if (myToolbar.getOverflowIcon() != null) myToolbar.getOverflowIcon().setTint(Color.BLACK);
            if (myToolbar.getNavigationIcon() != null) myToolbar.getNavigationIcon().setTint(Color.BLACK);
        }

        // inputs
        etWeight = findViewById(R.id.etWeight);
        etPrice  = findViewById(R.id.etPrice);
        rbKeep   = findViewById(R.id.rbKeep);
        rbWear   = findViewById(R.id.rbWear);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset     = findViewById(R.id.btnReset);

        // results
        tvTotalValue   = findViewById(R.id.tvTotalValue);
        tvPayableValue = findViewById(R.id.tvPayableValue);
        tvTotalZakat   = findViewById(R.id.tvTotalZakat);
        resultsCard    = findViewById(R.id.resultsCard);

        // listeners
        btnCalculate.setOnClickListener(v -> doCalculate());
        btnReset.setOnClickListener(v -> doReset());

        // root : mainCoordinator from your layout
        View root = findViewById(R.id.mainCoordinator);
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets sys = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(sys.left, sys.top, sys.right, sys.bottom);
                return insets;
            });
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_about) {
            // Open AboutActivity
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        } else if (id == R.id.action_share) {

            String githubUrl = getString(R.string.github_url);
            String shareText = githubUrl;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Zakat Gold Calculator");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }


    private void doCalculate() {
        String wStr = safeText(etWeight);
        String pStr = safeText(etPrice);

        if (TextUtils.isEmpty(wStr) || TextUtils.isEmpty(pStr)) {
            Toast.makeText(this, "Please enter both weight and price per gram.", Toast.LENGTH_SHORT).show();
            return;
        }

        double weight, price;
        try {
            weight = Double.parseDouble(wStr);
            price  = Double.parseDouble(pStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numeric values (e.g. 100, 520.00).", Toast.LENGTH_LONG).show();
            return;
        }

        if (weight < 0 || price < 0) {
            Toast.makeText(this, "Values cannot be negative.", Toast.LENGTH_SHORT).show();
            return;
        }

        double uruf = (rbWear != null && rbWear.isChecked()) ? 200.0 : 85.0;
        double totalValue = weight * price;
        double excessGram = Math.max(0.0, weight - uruf);
        double payableValue = excessGram * price;
        double totalZakat = payableValue * 0.025;

        tvTotalValue.setText(formatRM(totalValue));
        tvPayableValue.setText(formatRM(payableValue));
        tvTotalZakat.setText(formatRM(totalZakat));

        Toast.makeText(this, "Calculation complete", Toast.LENGTH_SHORT).show();
    }

    private void doReset() {
        if (etWeight != null) etWeight.setText("");
        if (etPrice != null) etPrice.setText("");
        if (rbKeep != null) rbKeep.setChecked(true);
        if (tvTotalValue != null) tvTotalValue.setText("RM 0.00");
        if (tvPayableValue != null) tvPayableValue.setText("RM 0.00");
        if (tvTotalZakat != null) tvTotalZakat.setText("RM 0.00");
        Toast.makeText(this, "Reset complete", Toast.LENGTH_SHORT).show();
    }

    private String safeText(TextInputEditText et) {
        return et == null || et.getText() == null ? "" : et.getText().toString().trim();
    }

    private String formatRM(double amount) {
        return String.format(Locale.US, "RM %.2f", amount);
    }
}
