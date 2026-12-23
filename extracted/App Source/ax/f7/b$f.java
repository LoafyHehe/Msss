// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f7.b$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f7;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;

class b$f extends WebViewClient {

    final b a;

    private b$f(b p0) {
        this.a = p0;
        new WebViewClient();
        return;
    }

    public b$f(b p0, b$a p1) {
        new b$f(p0);
        return;
    }

    public Bundle a(String p0) {
        new Bundle();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 40]
        }
        String[] var5 = p0.split("&");
        if (0 >= "&") {
            // jump to target [offset 29]
        }
        String[] var9 = var5[idx].split(":");
        String var10 = URLDecoder.decode(var9[idx]);
        String var11 = URLDecoder.decode(var9[idx]);
        new Bundle().putString(var10, var11);
        return new Bundle();
    }

    public Bundle b(String p0) {
        new Bundle();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 40]
        }
        String[] var5 = p0.split("&");
        if (0 >= "&") {
            // jump to target [offset 29]
        }
        String[] var9 = var5[idx].split("=");
        String var10 = URLDecoder.decode(var9[idx]);
        String var11 = URLDecoder.decode(var9[idx]);
        new Bundle().putString(var10, var11);
        return new Bundle();
    }

    public Bundle c(String p0) {
        int var1 = p0.indexOf(38);
        if (var1 >= 0) {
            // jump to target [offset 4]
        }
        String var5 = 0.substring(var1);
        Bundle var6 = this.a(var5);
        return var6;
    }

    public Bundle d(String p0) {
        int var1 = p0.indexOf(35);
        if (var1 >= 0) {
            // jump to target [offset 4]
        }
        String var5 = p0.substring(0);
        if (var1 >= 0) {
            // jump to target [offset 3]
        }
        String var9 = p0.substring(0, var1);
        int var10 = var9.lastIndexOf(63);
        if (var10 >= 0) {
            // jump to target [offset 3]
        }
        String var14 = var9.substring(var10);
        Bundle var15 = this.b(var14);
        Bundle var16 = this.b(var5);
        var15.putAll(var16);
        return var15;
    }

    public void onPageFinished(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        WebView var2 = b.v(this.a);
        var2.setVisibility(0);
        Activity var4 = b.o(this.a);
        boolean var5 = var4.isFinishing();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 31]
        }
        boolean var9 = b.w(this.a);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 23]
        }
        ProgressDialog var13 = b.p(this.a);
        boolean var14 = var13.isShowing();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 11]
        }
        ProgressDialog var18 = b.p(this.a);
        var18.dismiss();
        return;
    }

    public void onPageStarted(WebView p0, String p1, Bitmap p2) {
        super.onPageStarted(p0, p1, p2);
        Activity var2 = b.o(this.a);
        boolean var3 = var2.isFinishing();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 11]
        }
        ProgressDialog var7 = b.p(this.a);
        var7.show();
        return;
    }

    public void onReceivedError(WebView p0, int p1, String p2, String p3) {
        super.onReceivedError(p0, p1, p2, p3);
        b$d var2 = b.y(this.a);
        new c(p2, p1, p3);
        var2.b(new c(p2, p1, p3));
        this.a.dismiss();
        return;
    }

    public void onReceivedSslError(WebView p0, SslErrorHandler p1, SslError p2) {
        b$c var1 = b.q(this.a);
        if (var1 != b$c.X) {
            // jump to target [offset 22]
        }
        View var5 = b.t(this.a);
        var5.setVisibility(0);
        boolean var7 = b.s(this.a, 1);
        p1.proceed();
        return;
        super.onReceivedSslError(this.a, p1, 1);
        return;
    }

    public boolean shouldOverrideUrlLoading(WebView p0, String p1) {
        Logger var1 = b.u();
        new StringBuilder("Redirect URL: ");
        StringBuilder var3 = new StringBuilder("Redirect URL: ").append(p1);
        String var4 = new StringBuilder("Redirect URL: ").toString();
        var1.fine(var4);
        String var6 = b.C(this.a);
        boolean var7 = p1.startsWith(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 189]
        }
        b$c var11 = b.q(this.a);
        if (var11 != b$c.X) {
            // jump to target [offset 76]
        }
        Bundle var15 = this.c(p1);
        Object var16 = var15.get("user");
        if (var16 == null || var16 == 0) {
            // jump to target [offset 33]
        }
        Object var20 = var15.get("password");
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        boolean var24 = b.r(this.a);
        var15.putBoolean("invalid_cert", var24);
        b$d var26 = b.y(this.a);
        var26.a(var15);
        b$d var28 = b.y(this.a);
        new c("NextCloud invalid redirect uri format");
        var28.b(new c("NextCloud invalid redirect uri format"));
        b$d var31 = b.y(this.a);
        new c("NextCloud invalid redirect uri format");
        var31.b(new c("NextCloud invalid redirect uri format"));
        Bundle var34 = this.d(var31);
        String var35 = var34.getString("error");
        if (var35 != null && var35 != 0) {
            // jump to target [offset 8]
        }
        String var39 = var34.getString("error_type");
        if (var39 != null && var39 != 0) {
            // jump to target [offset 40]
        }
        boolean var43 = var34.containsKey("code");
        if (var43 == null || var43 == 0) {
            // jump to target [offset 22]
        }
        new b$g(this.a, 0);
        String var48 = var34.getString("code");
        AsyncTask var49 = new b$g(this.a, 0).execute(var48);
        b$d var50 = b.y(this.a);
        var50.a(var48);
        boolean var52 = var50.equals("access_denied");
        if (var52 != null && var52 != 0) {
            // jump to target [offset 26]
        }
        boolean var56 = var50.equals("OAuthAccessDeniedException");
        if (var56 == null || var56 == 0) {
            // jump to target [offset 3]
        }
        b$d var60 = b.y(this.a);
        new c(var50);
        var60.b(new c(var50));
        b$d var63 = b.y(this.a);
        var63.onCancel();
        this.a.dismiss();
        return 1;
        WebView var67 = b.v(this.a);
        var67.loadUrl(var50);
        return 1;
    }
}
