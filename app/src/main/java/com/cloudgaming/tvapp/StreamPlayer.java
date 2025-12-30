package com.cloudgaming.tvapp;

import android.content.Context;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.RenderersFactory;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;

public class StreamPlayer {
    private ExoPlayer player;
    private Context context;

    public StreamPlayer(Context context) {
        this.context = context;
    }

    public ExoPlayer initializePlayer(String codec, int bitrate) {
        // Configuração para Ultra Baixa Latência
        DefaultLoadControl loadControl = new DefaultLoadControl.Builder()
                .setBufferMs(50, 100, 50, 50)
                .build();

        DefaultTrackSelector trackSelector = new DefaultTrackSelector(context);
        trackSelector.setParameters(
                trackSelector.buildUponParameters()
                        .setMaxVideoBitrate(bitrate * 1000000)
        );

        RenderersFactory renderersFactory = new DefaultRenderersFactory(context)
                .setExtensionRendererMode(DefaultRenderersFactory.EXTENSION_RENDERER_MODE_PREFER);

        player = new ExoPlayer.Builder(context, renderersFactory)
                .setLoadControl(loadControl)
                .setTrackSelector(trackSelector)
                .build();

        // Desativar suavização para reduzir latência
        player.setPlaybackParameters(new PlaybackParameters(1.0f));
        
        return player;
    }

    public void playStream(String url) {
        MediaItem mediaItem = MediaItem.fromUri(url);
        player.setMediaItem(mediaItem);
        player.prepare();
        player.play();
    }

    public void release() {
        if (player != null) {
            player.release();
            player = null;
        }
    }
}
