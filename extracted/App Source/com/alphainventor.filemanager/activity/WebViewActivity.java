// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.WebViewActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.ProgressBar;
import ax.m6.d;
import ax.q0.b;

public class WebViewActivity extends d {

    private String mDropboxKey;
    private ProgressBar mProgress;
    private Uri mUri;
    private WebView mWebView;

    public WebViewActivity() {
        super();
        return;
    }

    public static String access$200(WebViewActivity p0) {
        return p0.mDropboxKey;
    }

    public static WebView access$300(WebViewActivity p0) {
        return p0.mWebView;
    }

    public static ProgressBar access$400(WebViewActivity p0) {
        return p0.mProgress;
    }

    private void setUpWebView() {
        this.mWebView.setVerticalScrollBarEnabled(false);
        this.mWebView.setHorizontalScrollBarEnabled(false);
        WebViewActivity$c var1 = new WebViewActivity$c(this, null);
        this.mWebView.setWebViewClient(var1);
        WebViewActivity$b var2 = new WebViewActivity$b(this, null);
        this.mWebView.setWebChromeClient(var2);
        WebSettings var3 = this.mWebView.getSettings();
        var3.setJavaScriptEnabled(true);
        String var4 = this.mUri.toString();
        this.mWebView.loadUrl(var4);
        WebSettings var5 = this.mWebView.getSettings();
        var5.setSavePassword(false);
        WebSettings var6 = this.mWebView.getSettings();
        var6.setSaveFormData(false);
        this.mProgress.setVisibility(0);
        return;
    }

    public boolean isContentClipToPadding(boolean p0) {
        return true;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558441);
        this.setTitle(2131952164);
        this.onSetContentView(true);
        a var1 = this.getSupportActionBar();
        if (var1 != null) {
            a var2 = this.getSupportActionBar();
            var2.v();
        }
        View var3 = this.findViewById(2131363124);
        this.mWebView = var3;
        View var4 = this.findViewById(2131362775);
        this.mProgress = var4;
        Intent var5 = this.getIntent();
        String var6 = var5.getAction();
        Intent var7 = this.getIntent();
        Uri var8 = var7.getData();
        boolean var9 = "android.intent.action.VIEW".equals(var6);
        if (var9) {
            if (var8 == null) {
            } else {
                this.mUri = var8;
                String var10 = this.getString(2131951926);
                this.mDropboxKey = var10;
                this.setUpWebView();
                boolean var11 = this.mWebView.requestFocus();
                return;
            }
        }
        this.finish();
        return;
    }
}
