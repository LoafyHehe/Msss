// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.gc.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.gc;

import android.content.Context;
import android.os.Looper;
import ax.bd.o0;
import ax.fd.c0;
import ax.hc.a;
import ax.hc.d;
import ax.hc.i0;
import ax.hc.z;

public abstract class c {

    public final Context a;
    public final String b;
    public final a c;
    public final a$d d;
    public final a e;
    public final Looper f;
    public final int g;
    public final z h;
    public final o0 i;
    public final d j;

    public c(Context p0, a p1, a$d p2, c$a p3) {
        new Object();
        k.h(p0, "Null context is not permitted.");
        k.h(p1, "Api must not be null.");
        k.h(p3, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context var5 = p0.getApplicationContext();
        k.h(var5, "The provided context did not have an application context.");
        new Object().a = var5;
        if (Build$VERSION.SDK_INT < 30) {
            // jump to target [offset 7]
        }
        String var11 = p0.getAttributionTag();
        new Object().b = 0;
        new Object().c = p1;
        new Object().d = p2;
        new Object().f = p3.b;
        new a(p1, p2, 0);
        new Object().e = new a(p1, p2, 0);
        new z(new Object());
        new Object().h = new z(new Object());
        d var20 = d.e(var5);
        new Object().j = var20;
        int var22 = var20.q0.getAndIncrement();
        new Object().g = var22;
        new Object().i = p3.a;
        Message var25 = var20.v0.obtainMessage(7, new Object());
        boolean var26 = var20.v0.sendMessage(var25);
        return;
    }

    public final c$a a() {
        new Object();
        if ((this.d instanceof a$d$b) == null || (this.d instanceof a$d$b) == 0) {
            // jump to target [offset 24]
        }
        GoogleSignInAccount var5 = this.d.i();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 15]
        }
        if (var5.Z != null && var5.Z != 0) {
            // jump to target [offset 3]
        }
        new Account(var5.Z, "com.google");
        if ((this.d instanceof a$d$a) == null || (this.d instanceof a$d$a) == 0) {
            // jump to target [offset 9]
        }
        Account var16 = this.d.j();
        new Object().a = var16;
        if ((this.d instanceof a$d$b) == null || (this.d instanceof a$d$b) == 0) {
            // jump to target [offset 18]
        }
        GoogleSignInAccount var21 = this.d.i();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 5]
        }
        HashSet var25 = Collections.EMPTY_SET.k();
        if (new Object().b != null && new Object().b != 0) {
            // jump to target [offset 10]
        }
        new b(0);
        new Object().b = new b(0);
        boolean var31 = new b(0).addAll(Collections.EMPTY_SET);
        Class var32 = this.a.getClass();
        String var33 = var32.getName();
        new Object().d = var33;
        String var35 = this.a.getPackageName();
        new Object().c = var35;
        return new Object();
    }

    public final c0 b(int p0, i0 p1) {
        new j();
        if (p1.c == null || p1.c == 0) {
            // jump to target [offset 108]
        }
        boolean var5 = this.j.a();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        l var9 = l.a();
        if (var9.a == null || var9.a == 0) {
            // jump to target [offset 54]
        }
        if (var9.a.X == null || var9.a.X == 0) {
            // jump to target [offset 48]
        }
        Object var16 = this.j.s0.get(this.e);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 34]
        }
        if ((var16.f instanceof b) == null || (var16.f instanceof b) == 0) {
            // jump to target [offset 30]
        }
        if (var16.f.v == null || var16.f.v == 0) {
            // jump to target [offset 22]
        }
        boolean var26 = var16.f.f();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 16]
        }
        d var30 = c0.a(var16, var16.f, p1.c);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 12]
        }
        var16.p = var16.p;
        if (var30 == null || var30 == 0) {
            // jump to target [offset 7]
        }
        long var38 = System.currentTimeMillis();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 6]
        }
        long var42 = SystemClock.elapsedRealtime();
        new c0(this.j, p1.c, this.e, 0L, var42, var42, var26);
        if (new c0(this.j, p1.c, this.e, 0L, var42, var42, var26) == null || new c0(this.j, p1.c, this.e, 0L, var42, var42, var26) == 0) {
            // jump to target [offset 13]
        }
        Class var47 = this.j.v0.getClass();
        new q(this.j.v0);
        new j().a.c(new q(this.j.v0), new c0(this.j, p1.c, this.e, 0L, var42, var42, var26));
        new m0(p0, p1, new j(), this.i);
        int var51 = this.j.r0.get();
        new e0(new m0(p0, p1, new j(), this.i), var51, this);
        Message var53 = this.j.v0.obtainMessage(4, new e0(new m0(p0, p1, new j(), this.i), var51, this));
        boolean var54 = this.j.v0.sendMessage(var53);
        return new j().a;
    }
}
