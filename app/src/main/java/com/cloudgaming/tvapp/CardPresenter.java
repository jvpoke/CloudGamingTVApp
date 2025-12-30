package com.cloudgaming.tvapp;

import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.leanback.widget.ImageCardView;
import androidx.leanback.widget.Presenter;

public class CardPresenter extends Presenter {
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        ImageCardView cardView = new ImageCardView(parent.getContext());
        cardView.setFocusable(true);
        cardView.setFocusableInTouchMode(true);
        cardView.setBackgroundColor(Color.DKGRAY);
        return new ViewHolder(cardView);
    }

    @Override
    public void onBindViewHolder(ViewHolder viewHolder, Object item) {
        GameItem game = (GameItem) item;
        ImageCardView cardView = (ImageCardView) viewHolder.view;
        cardView.setTitleText(game.getTitle());
        cardView.setContentText("Cloud Gaming");
        cardView.setMainImageDimensions(313, 176);
        // Aqui seria carregada a imagem real
    }

    @Override
    public void onUnbindViewHolder(ViewHolder viewHolder) {
    }
}
