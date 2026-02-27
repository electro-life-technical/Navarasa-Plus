package com.np.navarasaplus;

import android.app.Application;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;
import com.adjust.sdk.webbridge.AdjustBridge;

public class MainActivity extends AppCompatActivity {
    WebView moviewWebview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        moviewWebview = findViewById(R.id.movie_webview);
            CookieManager.getInstance().setAcceptThirdPartyCookies(moviewWebview, true);
            moviewWebview.getSettings().setLoadWithOverviewMode(true);
            moviewWebview.getSettings().setUseWideViewPort(true);
            moviewWebview.getSettings().setJavaScriptEnabled(true);
            moviewWebview.getSettings().setDomStorageEnabled(true);
            moviewWebview.getSettings().setMediaPlaybackRequiresUserGesture(false);
            moviewWebview.getSettings().setAllowFileAccess(false);
            moviewWebview.getSettings().setAllowContentAccess(false);
            moviewWebview.getSettings().setSupportZoom(false);
            moviewWebview.getSettings().setBuiltInZoomControls(false);
            moviewWebview.getSettings().setCacheMode(android.webkit.WebSettings.LOAD_DEFAULT);
            moviewWebview.setWebViewClient(new WebViewClient() {
                @Override
                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                    return super.shouldOverrideUrlLoading(view, request);
                }
            });

            AdjustBridge.registerAndGetInstance((Application) this.getApplicationContext(), moviewWebview);

            moviewWebview.loadUrl("https://navarasaplus.online");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (moviewWebview != null) {
            moviewWebview.destroy();
        }
        AdjustBridge.unregister();
    }

    @Override
    public void onBackPressed() {

    }
}