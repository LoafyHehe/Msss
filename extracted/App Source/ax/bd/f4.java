// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import ax.a0.c;
import ax.mg.g;
import ax.nc.c;
import ax.wc.q0;
import ax.zo.a;
import org.json.JSONObject;

public class f4 implements h4, a, q0 {

    public final Object q;

    public f4() {
        new Object();
        new AtomicInteger(0);
        new Object().q = new AtomicInteger(0);
        return;
    }

    public f4(d3 p0) {
        new Object();
        k.g(p0);
        new Object().q = p0;
        return;
    }

    public f4(g p0) {
        new Object();
        new File(p0.c, "com.crashlytics.settings.json");
        new Object().q = new File(p0.c, "com.crashlytics.settings.json");
        return;
    }

    public f4(Object p0) {
        this.q = p0;
        new Object();
        return;
    }

    public f4(boolean p0) {
        new Object();
        new AtomicBoolean(p0);
        new Object().q = new AtomicBoolean(p0);
        return;
    }

    public Object a() {
        j0.e(a0.b);
        new o(this.q, a0.b);
        return new o(this.q, a0.b);
    }

    public w1 b() {
        throw 0;
    }

    public z2 c() {
        throw 0;
    }

    public c d() {
        throw 0;
    }

    public Context f() {
        throw 0;
    }

    public c g() {
        throw 0;
    }

    public Object get() {
        Class var1 = this.q.q.getClass();
        new a(r.q);
        new s(this.q.q);
        c var4 = e.a(new a(r.q), new s(this.q.q));
        return var4;
    }

    public JSONObject h() {
        boolean var1 = Log.isLoggable("FirebaseCrashlytics", 3);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        int var5 = Log.d("FirebaseCrashlytics", "Checking for cached settings...", 0);
        boolean var6 = this.q.exists();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 28]
        }
        new FileInputStream(this.q);
        String var11 = g.i(new FileInputStream(this.q));
        new JSONObject(var11);
        boolean var13 = Log.isLoggable("FirebaseCrashlytics", 2);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        int var17 = Log.v("FirebaseCrashlytics", "Settings file does not exist.", new FileInputStream(this.q));
        g.b(new FileInputStream(this.q), "Error while closing settings cache file.");
        return new FileInputStream(this.q);
        int var20 = Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", "Settings file does not exist.");
        g.b(var13, "Error while closing settings cache file.");
        return new FileInputStream(this.q);
        g.b(new FileInputStream(this.q), "Error while closing settings cache file.");
        throw "FirebaseCrashlytics";
    }

    public void i() {
        d3.m(this.q.p0);
        this.q.p0.i();
        return;
    }
}
