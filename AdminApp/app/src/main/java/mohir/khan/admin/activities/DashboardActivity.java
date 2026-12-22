package mohir.khan.admin.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import mohir.khan.admin.R;
import mohir.khan.admin.fragments.AlertsFragment;
import mohir.khan.admin.fragments.AppControlFragment;
import mohir.khan.admin.fragments.HomeFragment;
import mohir.khan.admin.fragments.ReportFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        ImageButton btnSecurity = findViewById(R.id.btnToolbarSecurity);
        ImageButton btnSettings = findViewById(R.id.btnToolbarSettings);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        btnSecurity.setOnClickListener(v -> startActivity(new Intent(this, SecurityControlActivity.class)));
        btnSettings.setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));

        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) return loadFragment(new HomeFragment());
            if (id == R.id.nav_apps) return loadFragment(new AppControlFragment());
            if (id == R.id.nav_reports) return loadFragment(new ReportFragment());
            if (id == R.id.nav_alerts) return loadFragment(new AlertsFragment());
            return false;
        });
    }

    private boolean loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
        return true;
    }
}
