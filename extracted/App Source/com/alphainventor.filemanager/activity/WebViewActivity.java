// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        this.mWebView.setVerticalScrollBarEnabled(0);
        this.mWebView.setHorizontalScrollBarEnabled(0);
        WebViewActivity$c var3 = new WebViewActivity$c(this, 0);
        this.mWebView.setWebViewClient(var3);
        WebViewActivity$b var5 = new WebViewActivity$b(this, 0);
        this.mWebView.setWebChromeClient(var5);
        WebSettings var7 = this.mWebView.getSettings();
        var7.setJavaScriptEnabled(1);
        String var9 = this.mUri.toString();
        this.mWebView.loadUrl(var9);
        WebSettings var11 = this.mWebView.getSettings();
        var11.setSavePassword(0);
        WebSettings var13 = this.mWebView.getSettings();
        var13.setSaveFormData(0);
        this.mProgress.setVisibility(0);
        return;
    }

    public boolean isContentClipToPadding(boolean p0) {
        return 1;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558441);
        this.setTitle(2131952164);
        this.onSetContentView(1);
        a var5 = this.getSupportActionBar();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        a var9 = this.getSupportActionBar();
        var9.v();
        View var11 = this.findViewById(2131363124);
        this.mWebView = var11;
        View var13 = this.findViewById(2131362775);
        this.mProgress = var13;
        Intent var15 = this.getIntent();
        String var16 = var15.getAction();
        Intent var17 = this.getIntent();
        Uri var18 = var17.getData();
        boolean var19 = "android.intent.action.VIEW".equals(var16);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 25]
        }
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        this.mUri = var18;
        String var27 = this.getString(2131951926);
        this.mDropboxKey = var27;
        this.setUpWebView();
        boolean var30 = this.mWebView.requestFocus();
        return;
        this.finish();
        return;
    }
}
