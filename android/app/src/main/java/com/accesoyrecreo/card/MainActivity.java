package com.accesoyrecreo.card;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class MainActivity extends Activity {
    private WebView card;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        card = new WebView(this);
        card.setBackgroundColor(Color.rgb(11, 18, 32));
        card.getSettings().setJavaScriptEnabled(true);
        card.getSettings().setDomStorageEnabled(true);
        card.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String scheme = uri.getScheme();
                if ("file".equals(scheme)) {
                    if (uri.getLastPathSegment() != null
                            && uri.getLastPathSegment().endsWith(".vcf")) {
                        shareContact();
                        return true;
                    }
                    return false;
                }
                if ("http".equals(scheme) || "https".equals(scheme)
                        || "tel".equals(scheme) || "mailto".equals(scheme)) {
                    openExternal(uri);
                    return true;
                }
                return true;
            }
        });
        setContentView(card);
        card.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        if (card != null && card.canGoBack()) {
            card.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (card != null) {
            card.destroy();
            card = null;
        }
        super.onDestroy();
    }

    private void openExternal(Uri uri) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, uri));
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(this, "No app is available to open this link.", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareContact() {
        try (InputStream stream = getAssets().open("andreinahidalgo.vcf")) {
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int length;
            while ((length = stream.read(buffer)) != -1) {
                output.write(buffer, 0, length);
            }
            String vCard = new String(output.toByteArray(), StandardCharsets.UTF_8);
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/vcard");
            share.putExtra(Intent.EXTRA_SUBJECT, "Andreina Hidalgo");
            share.putExtra(Intent.EXTRA_TEXT, vCard);
            startActivity(Intent.createChooser(share, "Save contact"));
        } catch (IOException exception) {
            Toast.makeText(this, "Contact card is unavailable.", Toast.LENGTH_SHORT).show();
        }
    }
}
