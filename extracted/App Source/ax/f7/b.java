// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f7.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f7;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.LinearLayout;
import ax.v6.g0;
import java.util.logging.Logger;

public class b extends g0 {

    private static final Logger C0;
    private String A0;
    private b$c B0;
    private String o0;
    private b$d p0;
    private ProgressDialog q0;
    private WebView r0;
    private LinearLayout s0;
    private View t0;
    private boolean u0;
    private Activity v0;
    private boolean w0;
    private String x0;
    private String y0;
    private String z0;

    static {
        Logger var1 = j.a(b.class);
        b.C0 = var1;
        return;
    }

    public b(Activity p0, b$c p1, String p2, String p3, String p4, String p5, String p6, b$d p7) {
        new g0(p0, g0$b.Z);
        new g0(p0, g0$b.Z).w0 = 0;
        CookieSyncManager var3 = CookieSyncManager.createInstance(p0);
        new g0(p0, g0$b.Z).B0 = p1;
        new g0(p0, g0$b.Z).o0 = p2;
        new g0(p0, g0$b.Z).p0 = p7;
        new g0(p0, g0$b.Z).u0 = 0;
        new g0(p0, g0$b.Z).v0 = p0;
        new g0(p0, g0$b.Z).x0 = p6;
        new g0(p0, g0$b.Z).A0 = p4;
        new g0(p0, g0$b.Z).z0 = p5;
        new g0(p0, g0$b.Z).y0 = p3;
        Context var13 = new g0(p0, g0$b.Z).getContext();
        new b$b(new g0(p0, g0$b.Z), var13);
        new g0(p0, g0$b.Z).r0 = new b$b(new g0(p0, g0$b.Z), var13);
        LayoutInflater var16 = new g0(p0, g0$b.Z).getLayoutInflater();
        View var17 = var16.inflate(2131558516, 0, 0);
        new g0(p0, g0$b.Z).n(var17);
        return;
    }

    public static String A(b p0) {
        return p0.A0;
    }

    public static String B(b p0) {
        return p0.z0;
    }

    public static String C(b p0) {
        return p0.x0;
    }

    public static b D(Activity p0, String p1, String p2, String p3, String p4, String p5, b$d p6) {
        new b(p0, b$c.q, p1, p2, p3, p4, p5, p6);
        new b$a(p6);
        new b(p0, b$c.q, p1, p2, p3, p4, p5, p6).setOnCancelListener(new b$a(p6));
        return new b(p0, b$c.q, p1, p2, p3, p4, p5, p6);
    }

    private void E() {
        this.r0.setVerticalScrollBarEnabled(0);
        this.r0.setHorizontalScrollBarEnabled(0);
        new b$f(this, 0);
        this.r0.setWebViewClient(new b$f(this, 0));
        new b$e(this, 0);
        this.r0.setWebChromeClient(new b$e(this, 0));
        WebSettings var7 = this.r0.getSettings();
        var7.setJavaScriptEnabled(1);
        if (this.B0 != b$c.X) {
            // jump to target [offset 63]
        }
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 11]
        }
        boolean var15 = this.o0.contains("arubadrive.com");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        WebSettings var19 = this.r0.getSettings();
        new StringBuilder("Cx file explorer (");
        StringBuilder var21 = new StringBuilder("Cx file explorer (").append(Build.MODEL);
        StringBuilder var22 = new StringBuilder("Cx file explorer (").append(")");
        String var23 = new StringBuilder("Cx file explorer (").toString();
        var19.setUserAgentString(var23);
        new HashMap();
        Object var26 = new HashMap().put("OCS-APIREQUEST", "true");
        this.r0.loadUrl(this.o0, new HashMap());
        this.r0.loadUrl(this.o0);
        WebSettings var29 = this.r0.getSettings();
        var29.setSavePassword(0);
        WebSettings var31 = this.r0.getSettings();
        var31.setSaveFormData(0);
        new LinearLayout$LayoutParams(-1, -1);
        this.r0.setLayoutParams(new LinearLayout$LayoutParams(-1, -1));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0);
        return;
    }

    public static int h(int p0, float p1, int p2, int p3) {
        if (p1 > p2) {
            // jump to target [offset 5]
        }
        if (4607182418800017408L < p3) {
            // jump to target [offset 4]
        }
        return p0;
    }

    public static Activity o(b p0) {
        return p0.v0;
    }

    public static ProgressDialog p(b p0) {
        return p0.q0;
    }

    public static b$c q(b p0) {
        return p0.B0;
    }

    public static boolean r(b p0) {
        return p0.w0;
    }

    public static boolean s(b p0, boolean p1) {
        p0.w0 = p1;
        return p1;
    }

    public static View t(b p0) {
        return p0.t0;
    }

    public static Logger u() {
        return b.C0;
    }

    public static WebView v(b p0) {
        return p0.r0;
    }

    public static boolean w(b p0) {
        return p0.u0;
    }

    public static boolean x(b p0, boolean p1) {
        p0.u0 = p1;
        return p1;
    }

    public static b$d y(b p0) {
        return p0.p0;
    }

    public static String z(b p0) {
        return p0.y0;
    }

    public void m(Context p0, int p1, int p2, View p3) {
        int var1 = p3.getPaddingTop();
        int var2 = p3.getPaddingBottom();
        float var3 = v.s(p0);
        int var4 = b.h(p2, var3, 800, 1280);
        int var5 = Math.min(var4, p2);
        ViewGroup$LayoutParams var6 = this.s0.getLayoutParams();
        var6.height = var5;
        this.s0.setLayoutParams(var6);
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        Context var2 = this.getContext();
        new ProgressDialog(var2);
        this.q0 = new ProgressDialog(var2);
        boolean var5 = new ProgressDialog(var2).requestWindowFeature(1);
        Context var6 = this.getContext();
        String var7 = var6.getString(2131952151);
        this.q0.setMessage(var7);
        View var9 = this.findViewById(2131362066);
        this.s0 = var9;
        View var11 = this.findViewById(2131362027);
        this.t0 = var11;
        this.E();
        Window var14 = this.getWindow();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 11]
        }
        Window var18 = this.getWindow();
        var18.setSoftInputMode(16);
        return;
    }
}
