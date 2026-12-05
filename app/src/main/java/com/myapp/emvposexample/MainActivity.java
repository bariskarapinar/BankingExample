package com.myapp.emvposexample;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.myapp.emvposexample.ui.MainPagerAdapter;

/**
 * Main Application Activity: Hosts TabLayout and ViewPager2 Navigation Controller.
 *
 * <p>Configures edge-to-edge window setup, top TabLayout navigation tabs, vector icons,
 * and ViewPager2 swipe adapter across all 5 payment protocol sub-modules.</p>
 *
 * @author Android UI & Navigation Group
 */
public class MainActivity extends AppCompatActivity {

    // Tab title string array for the top TabLayout bar
    private final String[] TAB_TITLES = new String[]{
            "EMV TLV Decoder",
            "APDU Simulator",
            "ISO 8583 Engine",
            "End-to-End Flow",
            "Knowledge Base"
    };

    // Vector icon drawable resource IDs for the top TabLayout tabs
    private final int[] TAB_ICONS = new int[]{
            R.drawable.ic_emv_chip,
            R.drawable.ic_apdu_terminal,
            R.drawable.ic_iso_network,
            R.drawable.ic_gateway_sim,
            R.drawable.ic_knowledge_book
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Step 1: Inflate main layout view
        setContentView(R.layout.activity_main);

        // Step 2: Bind TabLayout and ViewPager2 widgets
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        ViewPager2 viewPager = findViewById(R.id.viewPager);

        // Step 3: Attach ViewPager2 Fragment State Adapter
        MainPagerAdapter adapter = new MainPagerAdapter(this);
        viewPager.setAdapter(adapter);

        // Step 4: Attach TabLayoutMediator to bind tab titles and vector icons to ViewPager2 pages
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            if (position < TAB_TITLES.length) {
                tab.setText(TAB_TITLES[position]);
                tab.setIcon(TAB_ICONS[position]);
            }
        }).attach();
    }
}
