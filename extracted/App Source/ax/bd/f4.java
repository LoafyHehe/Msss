// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import ax.mg.g;
import ax.wc.q0;
import ax.zo.a;
import org.json.JSONObject;

public class f4 implements h4, a, q0 {

    public final Object q;

    public f4() {
        super();
        AtomicInteger var1 = new AtomicInteger(0);
        this.q = var1;
        return;
    }

    public f4(d3 p0) {
        super();
        k.g(p0);
        this.q = p0;
        return;
    }

    public f4(g p0) {
        super();
        File var1 = new File(p0.c, "com.crashlytics.settings.json");
        this.q = var1;
        return;
    }

    public f4(Object p0) {
        this.q = p0;
        super();
        return;
    }

    public f4(boolean p0) {
        super();
        AtomicBoolean var1 = new AtomicBoolean(p0);
        this.q = var1;
        return;
    }

    public Object a() {
        j0.e(a0.b);
        o var1 = new o(this.q, a0.b);
        return var1;
    }

    public w1 b() {
        throw 0;
    }

    public z2 c() {
        throw 0;
    }

    public ax.a0.c d() {
        throw 0;
    }

    public Context f() {
        throw 0;
    }

    public ax.nc.c g() {
        throw 0;
    }

    public Object get() {
        Class var1 = this.q.q.getClass();
        a var2 = new a(r.q);
        s var3 = new s(this.q.q);
        ax.m1.c var4 = e.a(var2, var3);
        return var4;
    }

    public JSONObject h() {
        boolean var1 = Log.isLoggable("FirebaseCrashlytics", 3);
        if (var1) {
            int var2 = Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        boolean var3 = this.q.exists();
        if (var3) {
            FileInputStream var4 = new FileInputStream(this.q);
            String var5 = g.i(var4);
            JSONObject var6 = new JSONObject(var5);
        } else {
            boolean var11 = Log.isLoggable("FirebaseCrashlytics", 2);
            if (var11) {
                int var12 = Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
            }
            g.b(null, "Error while closing settings cache file.");
            return null;
        }
        int var13 = Log.e(var7, "Failed to fetch cached settings", var8);
        g.b(var4, "Error while closing settings cache file.");
        return var4;
        g.b(var4, "Error while closing settings cache file.");
        throw var7;
    }

    public void i() {
        d3.m(this.q.p0);
        this.q.p0.i();
        return;
    }
}
