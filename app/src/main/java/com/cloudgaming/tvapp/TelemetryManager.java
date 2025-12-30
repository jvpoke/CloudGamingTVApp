package com.cloudgaming.tvapp;

import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;

public class TelemetryManager {
    private ExoPlayer player;
    private TextView telemetryView;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean isEnabled = false;

    public TelemetryManager(ExoPlayer player, TextView telemetryView) {
        this.player = player;
        this.telemetryView = telemetryView;
    }

    public void start() {
        isEnabled = true;
        updateTelemetry();
    }

    public void stop() {
        isEnabled = false;
        handler.removeCallbacksAndMessages(null);
    }

    private void updateTelemetry() {
        if (!isEnabled) return;

        Format format = player.getVideoFormat();
        DecoderCounters counters = player.getVideoDecoderCounters();
        
        if (format != null && counters != null) {
            String info = String.format("Res: %dx%d\nCodec: %s\nFPS: %.1f\nDropped: %d\nBitrate: %.2f Mbps",
                    format.width, format.height, format.sampleMimeType,
                    format.frameRate, counters.droppedVideoBufferCount,
                    (player.getPlaybackParameters().speed * format.bitrate) / 1000000.0);
            telemetryView.setText(info);
        }

        handler.postDelayed(this::updateTelemetry, 1000);
    }
}
