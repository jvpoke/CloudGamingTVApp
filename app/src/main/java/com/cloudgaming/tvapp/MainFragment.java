package com.cloudgaming.tvapp;

import android.os.Bundle;
import androidx.leanback.app.BrowseSupportFragment;
import androidx.leanback.widget.ArrayObjectAdapter;
import androidx.leanback.widget.HeaderItem;
import androidx.leanback.widget.ListRow;
import androidx.leanback.widget.ListRowPresenter;

public class MainFragment extends BrowseSupportFragment {
    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        setupUIElements();
        loadRows();
    }

    private void setupUIElements() {
        setTitle("Cloud Gaming TV");
        setHeadersState(HEADERS_ENABLED);
        setHeadersTransitionOnBackEnabled(true);
        setBrandColor(getResources().getColor(android.R.color.black));
    }

    private void loadRows() {
        ArrayObjectAdapter rowsAdapter = new ArrayObjectAdapter(new ListRowPresenter());
        
        // xCloud Row
        HeaderItem xcloudHeader = new HeaderItem(0, "Xbox Cloud Gaming");
        ArrayObjectAdapter xcloudAdapter = new ArrayObjectAdapter(new CardPresenter());
        xcloudAdapter.add(new GameItem("xCloud Play", "https://www.xbox.com/pt-br/play", R.drawable.xcloud_logo));
        rowsAdapter.add(new ListRow(xcloudHeader, xcloudAdapter));

        // Boosteroid Row
        HeaderItem boosteroidHeader = new HeaderItem(1, "Boosteroid");
        ArrayObjectAdapter boosteroidAdapter = new ArrayObjectAdapter(new CardPresenter());
        boosteroidAdapter.add(new GameItem("Boosteroid Play", "https://cloud.boosteroid.com/dashboard", R.drawable.boosteroid_logo));
        rowsAdapter.add(new ListRow(boosteroidHeader, boosteroidAdapter));

        // Settings Row
        HeaderItem settingsHeader = new HeaderItem(2, "Configurações");
        ArrayObjectAdapter settingsAdapter = new ArrayObjectAdapter(new CardPresenter());
        settingsAdapter.add(new GameItem("Ajustes", "settings", R.drawable.settings_icon));
        rowsAdapter.add(new ListRow(settingsHeader, settingsAdapter));

        setAdapter(rowsAdapter);
    }
}
