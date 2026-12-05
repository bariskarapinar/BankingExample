package com.myapp.emvposexample.ui;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/**
 * Educational UI Adapter: ViewPager2 Fragment State Adapter for Main Screen Tabs.
 *
 * <p>Instantiates and manages Fragment page lifecycle across all 5 payment protocol sub-modules:</p>
 * <ol>
 *   <li><b>Position 0:</b> {@link EmvTlvFragment} - BER-TLV Decoder &amp; Tag Dictionary</li>
 *   <li><b>Position 1:</b> {@link EmvApduFragment} - ISO 7816 APDU Command Simulator</li>
 *   <li><b>Position 2:</b> {@link Iso8583Fragment} - ISO 8583 Message Packer &amp; Bitmap Matrix</li>
 *   <li><b>Position 3:</b> {@link PaymentSimulatorFragment} - End-to-End Payment Gateway Flow Simulator</li>
 *   <li><b>Position 4:</b> {@link KnowledgeBaseFragment} - EMV &amp; ISO 8583 Master Educational Manual</li>
 * </ol>
 *
 * @author Android UI & Adapters Group
 */
public class MainPagerAdapter extends FragmentStateAdapter {

    /**
     * Constructs the ViewPager2 Fragment State Adapter.
     *
     * @param fragmentActivity Hosting FragmentActivity (MainActivity).
     */
    public MainPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    /**
     * Instantiates the Fragment corresponding to the requested ViewPager2 page position.
     *
     * @param position Tab index position (0 to 4).
     * @return Instantiated Fragment controller.
     */
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                // Tab 1: BER-TLV Decoder & Tag Dictionary
                return new EmvTlvFragment();
            case 1:
                // Tab 2: ISO 7816 APDU Command Simulator
                return new EmvApduFragment();
            case 2:
                // Tab 3: ISO 8583 Message Packer & Inspector
                return new Iso8583Fragment();
            case 3:
                // Tab 4: End-to-End 4-Party Payment Simulator
                return new PaymentSimulatorFragment();
            case 4:
                // Tab 5: EMV & ISO 8583 Master Educational Manual
                return new KnowledgeBaseFragment();
            default:
                return new EmvTlvFragment();
        }
    }

    /**
     * Returns the total count of navigation tabs (5 tabs).
     */
    @Override
    public int getItemCount() {
        return 5;
    }
}
