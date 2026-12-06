package com.facebook.katana;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Fake Meta Business Suite Home: the Page you act as at the top (tap it to switch), "Create post",
 * "Create reel", "All tools", and a feed post with its own "Share" that must never be tapped.
 */
public class HomeActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout col = FakeFb.column(this);
        LinearLayout top = new LinearLayout(this);
        TextView page = FakeFb.label(this, FakeFb.profile(this), 20);
        page.setContentDescription("Switch account");
        page.setClickable(true);
        page.setOnClickListener(v -> startActivity(new Intent(this, SwitcherActivity.class)));
        top.addView(page);
        top.addView(FakeFb.label(this, " ▾", 20));
        col.addView(top);
        android.widget.Button create = FakeFb.button(this, "Create post");
        create.setOnClickListener(v -> startActivity(new Intent(this, ComposerActivity.class)));
        col.addView(create);
        col.addView(FakeFb.button(this, "Create reel"));
        android.widget.Button tools = FakeFb.button(this, "All tools");
        tools.setOnClickListener(v -> startActivity(new Intent(this, MenuActivity.class)));
        col.addView(tools);
        col.addView(FakeFb.label(this, "Recent post from your Page", 14));
        android.widget.Button feedShare = FakeFb.button(this, "Share");
        feedShare.setOnClickListener(v -> FakeFb.prefs(this).edit()
                .putInt("feedShareTaps", FakeFb.prefs(this).getInt("feedShareTaps", 0) + 1).commit());
        col.addView(feedShare);
        setContentView(col);
    }
}
