
package com.rozari.debianremote;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.graphics.Color;
import android.view.Gravity;

public class MainActivity extends Activity {

    private WebView web;
    private LinearLayout toolbar;

    private final String URL =
        "https://ideal-space-cod-9j5gr59xpx297w4-6080.app.github.dev/";

    private float zoom = 1.0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.BLACK);

        toolbar = new LinearLayout(this);
        toolbar.setOrientation(LinearLayout.HORIZONTAL);
        toolbar.setGravity(Gravity.CENTER_VERTICAL);
        toolbar.setBackgroundColor(Color.rgb(25, 25, 25));

        addButton("‹", () -> {
            if (web.canGoBack()) web.goBack();
        });

        addButton("↻", () -> web.reload());

        addButton("−", () -> {
            zoom = Math.max(0.5f, zoom - 0.1f);
            web.evaluateJavascript(
                "document.body.style.zoom='" + zoom + "'", null
            );
        });

        addButton("+", () -> {
            zoom = Math.min(2.0f, zoom + 0.1f);
            web.evaluateJavascript(
                "document.body.style.zoom='" + zoom + "'", null
            );
        });

        addButton("100%", () -> {
            zoom = 1.0f;
            web.evaluateJavascript(
                "document.body.style.zoom='1'", null
            );
        });

        addButton("Hide", () -> {
            toolbar.setVisibility(
                toolbar.getVisibility() == View.VISIBLE
                    ? View.GONE : View.VISIBLE
            );
        });

        root.addView(toolbar,
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 48
            )
        );

        web = new WebView(this);

        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);

        // Desktop-style viewport
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);

        // Zoom support
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setTextZoom(100);

        // Rendering
        settings.setMediaPlaybackRequiresUserGesture(false);

        web.setInitialScale(75);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());

        web.setBackgroundColor(Color.BLACK);

        root.addView(web,
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0, 1
            )
        );

        setContentView(root);

        if (savedInstanceState != null) {
            web.restoreState(savedInstanceState);
        } else {
            web.loadUrl(URL);
        }
    }

    private void addButton(String title, Runnable action) {
        Button button = new Button(this);
        button.setText(title);
        button.setTextColor(Color.WHITE);
        button.setTextSize(12);
        button.setBackgroundColor(Color.TRANSPARENT);
        button.setOnClickListener(v -> action.run());

        toolbar.addView(button,
            new LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.MATCH_PARENT,
                1
            )
        );
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) {
            web.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (web != null) web.destroy();
        super.onDestroy();
    }
}
