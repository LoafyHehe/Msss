// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.app.Application;
import android.content.Context;
import ax.c7.g;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class b {

    static boolean e = false;
    static b f;
    static final Object g;
    private Context a;
    private final AtomicInteger b;
    private List c;
    private boolean d;

    static {
        new Object();
        b.g = new Object();
        return;
    }

    public b(Context p0) {
        new Object();
        new AtomicInteger(0);
        new Object().b = new AtomicInteger(0);
        new ArrayList();
        new Object().c = new ArrayList();
        Context var6 = p0.getApplicationContext();
        new Object().a = var6;
        return;
    }

    public static Context a(b p0) {
        return p0.a;
    }

    public static void b(b p0, Context p1) {
        p0.q(p1);
        return;
    }

    public static AtomicInteger c(b p0) {
        return p0.b;
    }

    public static List d(b p0) {
        return p0.c;
    }

    public static void f(Context p0, boolean p1) {
        boolean var1 = b.n();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 98]
        }
        ApplicationReporter.init(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 72]
        }
        Context var9 = p0.getApplicationContext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 17]
        }
        Class var16 = var9.getClass();
        String var17 = var16.getSimpleName();
        b.k(var9);
        b.o();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 63]
        }
        b var23 = c.q("!!Application onCreate was not called");
        new StringBuilder("getApplicationContext:");
        StringBuilder var25 = new StringBuilder("getApplicationContext:").append(0);
        StringBuilder var26 = new StringBuilder("getApplicationContext:").append(", className:");
        StringBuilder var27 = new StringBuilder("getApplicationContext:").append("none");
        String var28 = new StringBuilder("getApplicationContext:").toString();
        b var29 = var23.g(var28);
        b var30 = var29.j();
        var30.h();
        return;
        b var33 = c.h();
        b var34 = var33.f();
        b var35 = var34.b("!Check application null context");
        b var36 = var35.j();
        var36.h();
        return;
    }

    public static b h() {
        if (b.f != null && b.f != 0) {
            // jump to target [offset 23]
        }
        ApplicationReporter.init(0);
        b var5 = c.h();
        b var6 = var5.b("ApplicationHolder not initialized");
        b var7 = var6.j();
        var7.h();
        return b.f;
    }

    public static boolean i() {
        return b.e;
    }

    private void j(Context p0) {
        int var1 = f.d.b(p0, g.a);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        this.d = 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        e var9 = e.f(p0);
        return;
    }

    public static void k(Context p0) {
        if (b.f != null && b.f != 0) {
            // jump to target [offset 18]
        }
        ApplicationReporter.init(p0);
        new b(p0);
        b.f = new b(p0);
        new b(p0).l();
        return;
        throw p0;
    }

    private void l() {
        j.c();
        this.j(this.a);
        d.b(this.a);
        g.b(this.a);
        new Object();
        a.z(new Object());
        a.d(this.a);
        l.t(this.a);
        q.a();
        c var10 = c.n();
        var10.t(this.a, this.d);
        int var12 = j.j(this.a);
        g.A(1);
        j.e0(this.a);
        c.z(this.a);
        g var16 = g.h();
        var16.i(this.a);
        a var18 = a.i();
        var18.j(this.a);
        this.p(this.a);
        new Handler();
        new b$a(this);
        boolean var23 = new Handler().postDelayed(new b$a(this), 1000L, r3);
        return;
    }

    public static boolean n() {
        if (b.f == null || b.f == 0) {
            // jump to target [offset 4]
        }
        return 0;
        throw 0;
    }

    public static void o() {
        b.e = 1;
        return;
    }

    private void p(Application p0) {
        new b$b(this);
        p0.registerActivityLifecycleCallbacks(new b$b(this));
        return;
    }

    private void q(Context p0) {
        new b$c(this);
        new IntentFilter();
        new IntentFilter().addAction("android.intent.action.PACKAGE_ADDED");
        new IntentFilter().addAction("android.intent.action.PACKAGE_CHANGED");
        new IntentFilter().addAction("android.intent.action.PACKAGE_REMOVED");
        new IntentFilter().addDataScheme("package");
        Intent var7 = p0.registerReceiver(new b$c(this), new IntentFilter());
        return;
        p0.printStackTrace();
        return;
    }

    public void e(g p0) {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 9]
        }
        new ArrayList();
        this.c = new ArrayList();
        boolean var6 = new ArrayList().add(p0);
        return;
    }

    public Context g() {
        return this.a;
    }

    public boolean m() {
        int var1 = this.b.get();
        if (var1 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void r(g p0) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 5]
        }
        boolean var4 = this.c.remove(p0);
        return;
    }
}
