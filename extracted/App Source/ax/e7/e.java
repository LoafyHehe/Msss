// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e7.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e7;

import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import ax.b2.f;
import java.util.regex.Pattern;

public final class e {

    private static final Pattern o;
    private final Handler a;
    private final Runnable b;
    private final String c;
    private final e$a d;
    private final long e;
    private final Runnable f;
    private boolean g;
    private boolean h;
    private boolean i;
    private String j;
    private String k;
    private boolean l;
    private e m;
    private final g n;

    static {
        Pattern var1 = Pattern.compile("https://[^\\s<>\\\"']+", 2);
        e.o = var1;
        return;
    }

    public e(String p0, e$a p1, long p2, Runnable p3) {
        new Object();
        Looper var2 = Looper.getMainLooper();
        new Handler(var2);
        new Object().a = new Handler(var2);
        new b(new Object(), 0);
        new Object().f = new b(new Object(), 0);
        new c(new Object());
        new Object().n = new c(new Object());
        new Object().b = p3;
        new Object().c = p0;
        new Object().d = p1;
        new Object().e = p2;
        return;
    }

    public static void a(e p0) {
        p0.p();
        return;
    }

    public static void b(e p0, String p1) {
        p0.r(p1);
        return;
    }

    public static void c(e p0, f p1, e$a p2) {
        p0.q(p1, p2);
        return;
    }

    private void e() {
        new q0(this, 1);
        boolean var2 = this.a.post(new q0(this, 1));
        return;
    }

    public static String f(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Matcher var5 = e.o.matcher(p0);
        boolean var6 = var5.find();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 109]
        }
        String var10 = var5.group();
        boolean var11 = var10.endsWith(".");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 90]
        }
        boolean var15 = var10.endsWith(",");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 82]
        }
        boolean var19 = var10.endsWith(";");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 74]
        }
        boolean var23 = var10.endsWith(")");
        if (var23 == null || var23 == 0) {
            // jump to target [offset 11]
        }
        int var27 = var10.indexOf(40);
        if (var27 >= 0) {
            // jump to target [offset 3]
        }
        new URI(var10);
        String var32 = new URI(var10).getScheme();
        boolean var33 = "https".equalsIgnoreCase(var32);
        if (var33 == null || var33 == 0) {
            // jump to target [offset -66]
        }
        String var37 = new URI(var10).getHost();
        if (var37 == null || var37 == 0) {
            // jump to target [offset -72]
        }
        String var41 = new URI(var10).getRawUserInfo();
        if (var41 != null && var41 != 0) {
            // jump to target [offset -78]
        }
        int var45 = new URI(var10).getPort();
        if (var45 == -1) {
            // jump to target [offset 20]
        }
        int var49 = new URI(var10).getPort();
        if (var49 <= 0) {
            // jump to target [offset -91]
        }
        int var53 = new URI(var10).getPort();
        if (var53 > 65535) {
            // jump to target [offset -100]
        }
        return var10;
        String var58 = d.p(1, 0, var10);
        return 0;
    }

    private void p() {
        this.a.removeCallbacks(this.f);
        SshAuthenticationService.c(this);
        if (this.m == null || this.m == 0) {
            // jump to target [offset 10]
        }
        this.m.c(this.n);
        this.m = 0;
        if (this.l == null || this.l == 0) {
            // jump to target [offset 9]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 5]
        }
        this.d.q(this);
        return;
    }

    private void q(f p0, e$a p1) {
        if (p1 != e$a.ON_DESTROY) {
            // jump to target [offset 5]
        }
        this.d();
        return;
    }

    private void r(String p0) {
        if (this.k != null && this.k != 0) {
            // jump to target [offset 4]
        }
        new StringBuilder();
        String var5 = a0.c(new StringBuilder(), this.k, "\n\n", p0);
        this.k = var5;
        String var7 = e.f(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        this.j = var7;
        if (this.l != null && this.l != 0) {
            // jump to target [offset 20]
        }
        this.l = 1;
        boolean var16 = this.m();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 11]
        }
        boolean var20 = this.a.postDelayed(this.f, this.e, "\n\n");
        if (this.d == null || this.d == 0) {
            // jump to target [offset 5]
        }
        this.d.B(this);
        return;
    }

    public void d() {
        if (this.g == null || this.g == 0) {
            // jump to target [offset 6]
        }
        return;
        this.h = 1;
        this.g = 1;
        this.e();
        this.b.run();
        return;
        throw this.b;
    }

    public boolean g(boolean p0) {
        if (this.g == null || this.g == 0) {
            // jump to target [offset 9]
        }
        return this.h;
        this.g = 1;
        this.i = this.h;
        this.e();
        return 1;
        throw this.h;
    }

    public String h() {
        return this.c;
    }

    public String i() {
        return this.k;
    }

    public String j() {
        return this.j;
    }

    public boolean k() {
        return this.h;
        throw this.h;
    }

    public boolean l() {
        if (this.g == null || this.g == 0) {
            // jump to target [offset 14]
        }
        if (this.i != null && this.i != 0) {
            // jump to target [offset 10]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 6]
        }
        return 0;
        throw 0;
    }

    public boolean m() {
        return this.g;
        throw this.g;
    }

    public boolean n() {
        return this.i;
        throw this.i;
    }

    public void o(Context p0) {
        SshAuthenticationService.d(p0, this);
        return;
    }

    public boolean s(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 25]
        }
        String var4 = p0.trim();
        boolean var5 = var4.isEmpty();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        new d(this, p0, 0);
        boolean var10 = this.a.post(new d(this, p0, 0));
        return 1;
        return 0;
    }

    public void t(e p0) {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        e$b var5 = p0.b();
        if (var5 != e$b.q) {
            // jump to target [offset 6]
        }
        this.d();
        return;
        if (this.m == p0) {
            // jump to target [offset 16]
        }
        if (this.m == null || this.m == 0) {
            // jump to target [offset 7]
        }
        this.m.c(this.n);
        this.m = p0;
        p0.a(this.n);
        return;
    }
}
