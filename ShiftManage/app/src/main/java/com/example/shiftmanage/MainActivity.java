/*
 * Project Team: Leo Dang, Quang Duong, Alexi Montesinos, Kyle Moreira
 * Primary Developers: Leo Dang (activity and tab navigation), Alexi Montesinos (toolbar Up).
 * Quang Duong contributed the original statement comment.
 * Date: December 6, 2026 (documentation review)
 * Purpose: Host the dashboard, employee and schedule destinations.
 * External APIs/Libraries: AndroidX Navigation UI (Google), toolbar and bottom navigation,
 * https://developer.android.com/guide/navigation ; AppCompat (Google), activity and toolbar,
 * https://developer.android.com/jetpack/androidx/releases/appcompat .
 * External Code References: Android Studio Empty Views Activity starter (activity and insets).
 * Sources of Help: Google, https://developer.android.com/guide/navigation ; Android Studio
 * with project setup guidance, documentation and this source-comment review. Each member
 * should confirm any additional sources for their work before signing below.
 */

/*
Mobile App Development I -- COMP.4630 Honor Statement

The practice of good ethical behavior is essential for maintaining good order
in the classroom, providing an enriching learning experience for students, and
training as a practicing computing professional upon graduation. This practice
is manifested in the University's Academic Integrity policy. Students are
expected to strictly avoid academic dishonesty and adhere to the Academic
Integrity policy as outlined in the course catalog. Violations will be dealt
with as outlined therein. For this team project, your team must complete the
app’s core design and implementation. Instructor-approved data APIs may supply
external information, but must not replace the team’s own development of major
features. External resources and assistance must be acknowledged as required by
these instructions. Unauthorized assistance and presenting others’ work as your
own are prohibited.
I certify that the work submitted by our team is our own, except for approved
and properly acknowledged external resources, and was completed in a manner
consistent with this document, the course Academic Integrity Policy on Canvas,
and the UMass Lowell Academic Integrity Policy.
Date: 12/06/2026
Names:Leo Dang, Quang Duong, Alexi Montesinos, Kyle Moreira
*/
package com.example.shiftmanage;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.shiftmanage.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private NavController navController;
    private AppBarConfiguration appBarConfiguration;

    /** Connect the toolbar and bottom tabs to the same navigation host and apply system-bar insets. */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        setSupportActionBar(binding.toolbar);

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_activity_main);
        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();
            appBarConfiguration = new AppBarConfiguration.Builder(
                    R.id.navigation_dashboard, R.id.navigation_employees, R.id.navigation_schedule)
                    .build();
            NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
            NavigationUI.setupWithNavController(binding.navView, navController);
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    /** Delegate toolbar Up to the navigation host, falling back to the activity when unhandled. */
    @Override
    public boolean onSupportNavigateUp() {
        return (navController != null
                && NavigationUI.navigateUp(navController, appBarConfiguration))
                || super.onSupportNavigateUp();
    }
}
