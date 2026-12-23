// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f7.b$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f7;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

class b$e extends WebChromeClient {

    final b a;

    private b$e(b p0) {
        this.a = p0;
        new WebChromeClient();
        return;
    }

    public b$e(b p0, b$a p1) {
        new b$e(p0);
        return;
    }

    public void onReceivedTitle(WebView p0, String p1) {
        super.onReceivedTitle(p0, p1);
        Logger var2 = b.u();
        new StringBuilder("Receive Title: ");
        StringBuilder var4 = new StringBuilder("Receive Title: ").append(p1);
        String var5 = new StringBuilder("Receive Title: ").toString();
        var2.fine(var5);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        boolean var10 = p1.contains("code=");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 29]
        }
        String[] var14 = p1.split("=");
        WebView var15 = b.v(this.a);
        var15.loadData("", "text/html", "utf-8");
        boolean var17 = b.x(this.a, 1);
        return;
        boolean var19 = 1.contains("error=");
        if (var19 == null || var19 == 0) {
            // jump to target [offset 16]
        }
        b$d var23 = b.y(this.a);
        var23.onCancel();
        this.a.dismiss();
        return;
    }
}
