package com.facebook.katana;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/**
 * Fake Business Suite account list: the active Page first, a few other Pages, an Instagram account
 * (to be skipped), "View all (40)" (opens only on a real touch) and "Business settings".
 */
public class SwitcherActivity extends Activity {
    static final String[] FIRST = {"Digital Random Page", "Zodiac Stars", "Better Life Tips", "Motivation Idea"};

    static List<String> allPages() {
        List<String> out = new ArrayList<>();
        for (String n : FIRST) out.add(n);
        for (int i = 1; i <= 35; i++) out.add(String.format("Test Page %02d", i));
        out.add("Cambodia Food");
        return out;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout col = FakeFb.column(this);
        if (getIntent().getBooleanExtra("all", false)) {
            col.addView(FakeFb.label(this, "All Pages", 22));
            for (String n : allPages()) col.addView(choice(n));
            ScrollView sv = new ScrollView(this);
            sv.addView(col);
            setContentView(sv);
            return;
        }
        String current = FakeFb.profile(this);
        col.addView(choice(current));
        col.addView(FakeFb.label(this, "✓", 14));
        for (String n : FIRST) if (!n.equals(current)) col.addView(choice(n));
        col.addView(FakeFb.label(this, "@zodiacstars", 16));
        col.addView(FakeFb.label(this, "Instagram", 12));
        TextView all = FakeFb.label(this, "View all (" + allPages().size() + ")", 16);
        all.setClickable(false);
        all.setPadding(24, 40, 24, 40);
        all.setOnTouchListener((v, e) -> {
            if (e.getAction() == android.view.MotionEvent.ACTION_UP) {
                startActivity(new Intent(this, SwitcherActivity.class).putExtra("all", true));
            }
            return true;
        });
        col.addView(all);
        TextView settings = FakeFb.label(this, "Business settings", 16);
        settings.setClickable(true);
        col.addView(settings);
        setContentView(col);
    }

    private TextView choice(String n) {
        TextView t = FakeFb.label(this, n, 18);
        t.setClickable(true);
        t.setPadding(24, 40, 24, 40);
        t.setOnClickListener(v -> {
            FakeFb.prefs(this).edit().putString("profile", n).commit();
            setContentView(FakeFb.label(this, "Switching to " + n + "…", 18));
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                startActivity(new Intent(this, HomeActivity.class)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK));
                finish();
            }, 1500);
        });
        return t;
    }
}
