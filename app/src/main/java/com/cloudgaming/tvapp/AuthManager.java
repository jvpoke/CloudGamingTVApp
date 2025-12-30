package com.cloudgaming.tvapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.CookieManager;

public class AuthManager {
    private static final String PREFS_NAME = "CloudGamingPrefs";
    private SharedPreferences prefs;

    public AuthManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void saveToken(String platform, String token) {
        prefs.edit().putString(platform + "_token", token).apply();
    }

    public String getToken(String platform) {
        return prefs.getString(platform + "_token", null);
    }

    public void syncCookies() {
        CookieManager.getInstance().flush();
    }
}
