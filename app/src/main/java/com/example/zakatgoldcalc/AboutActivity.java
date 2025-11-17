package com.example.zakatgoldcalc;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        Toolbar toolbar = findViewById(R.id.toolbar_about);
        toolbar.setTitle(getString(R.string.about_label));
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // back arrow
        }

        ImageView ivPhoto = findViewById(R.id.ivProfile);
        TextView tvDetails = findViewById(R.id.tvAboutDetails);
        Button btnGit = findViewById(R.id.btnVisitGit);

        tvDetails.setText(getString(R.string.about_developers));

        // Set profile image (keep only if you have profile_pic, else remove this line)
        ivPhoto.setImageResource(R.drawable.profile_pic);

        // GitHub button
        btnGit.setOnClickListener(v -> {
            String url = getString(R.string.github_url);
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
