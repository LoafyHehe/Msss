// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.WebViewActivity$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;

class WebViewActivity$c extends WebViewClient {

    final WebViewActivity a;

    private WebViewActivity$c(WebViewActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public WebViewActivity$c(WebViewActivity p0, WebViewActivity$a p1) {
        this(p0);
        return;
    }

    public void onPageFinished(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        ProgressBar var2 = WebViewActivity.access$400(this.a);
        var2.setVisibility(8);
        return;
    }

    public void onPageStarted(WebView p0, String p1, Bitmap p2) {
        super.onPageStarted(p0, p1, p2);
        return;
    }

    public void onReceivedError(WebView p0, int p1, String p2, String p3) {
        super.onReceivedError(p0, p1, p2, p3);
        return;
    }

    public boolean shouldOverrideUrlLoading(WebView p0, String p1) {
        String var1 = WebViewActivity.access$200(this.a);
        boolean var2 = p1.startsWith(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 24]
        }
        Uri var6 = Uri.parse(p1);
        Intent var7 = new Intent("android.intent.action.VIEW", var6);
        this.a.startActivity(var7);
        this.a.finish();
        return 1;
        WebView var11 = WebViewActivity.access$300(this.a);
        var11.loadUrl(this.a);
        return 1;
    }
}
