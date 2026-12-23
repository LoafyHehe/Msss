// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import ax.bd.p2;
import ax.fc.c;
import ax.fc.e;
import ax.fc.g;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class b {

    public static final e[] x;
    public String a;
    public e1 b;
    public final Context c;
    public final g d;
    public final g e;
    public final o0 f;
    public final Object g;
    public final Object h;
    public h0 i;
    public b$c j;
    public IInterface k;
    public final ArrayList l;
    public r0 m;
    public byte n;
    public final b$a o;
    public final b$b p;
    public final short q;
    public final String r;
    public String s;
    public c t;
    public boolean u;
    public u0 v;
    public final AtomicInteger w;

    static {
        b.x = new e[0];
        return;
    }

    public b(Context p0, Looper p1, b1 p2, g p3, int p4, b$a p5, b$b p6, String p7) {
        new Object();
        new Object().a = 0;
        new Object();
        new Object().g = new Object();
        new Object();
        new Object().h = new Object();
        new ArrayList();
        new Object().l = new ArrayList();
        new Object().n = 1;
        new Object().t = 0;
        new Object().u = 0;
        new Object().v = 0;
        new AtomicInteger(0);
        new Object().w = new AtomicInteger(0);
        k.h(p0, "Context must not be null");
        new Object().c = p0;
        k.h(p1, "Looper must not be null");
        k.h(p2, "Supervisor must not be null");
        new Object().d = p2;
        k.h(p3, "API availability must not be null");
        new Object().e = p3;
        new o0(new Object(), p1);
        new Object().f = new o0(new Object(), p1);
        new Object().q = p4;
        new Object().o = p5;
        new Object().p = p6;
        new Object().r = p7;
        return;
    }

    public static void B(b p0) {
        if (p0.n != 3) {
            // jump to target [offset 7]
        }
        p0.u = 1;
        int var5 = p0.w.get();
        Message var6 = p0.f.obtainMessage(4, var5, 16);
        boolean var7 = p0.f.sendMessage(var6);
        return;
        throw var6;
    }

    public static boolean C(b p0, int p1, int p2, IInterface p3) {
        if (p0.n == p1) {
            // jump to target [offset 7]
        }
        return 0;
        0.D(p2, p3);
        return 1;
        throw 1;
    }

    public boolean A() {
        return (this instanceof d);
    }

    public final void D(int p0, IInterface p1) {
        if (p0 == 4) {
            // jump to target [offset 4]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        if (1 != 1) {
            // jump to target [offset 3]
        }
        k.a(1);
        this.n = p0;
        this.k = p1;
        if (p0 == 1) {
            // jump to target [offset 272]
        }
        if (p0 == 2) {
            // jump to target [offset 20]
        }
        if (p0 == 3) {
            // jump to target [offset 17]
        }
        if (p0 == 4) {
            // jump to target [offset 4]
        }
        k.g(p1);
        long var26 = System.currentTimeMillis();
        if (this.m == null || this.m == 0) {
            // jump to target [offset 71]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 67]
        }
        new StringBuilder("Calling connect() while still connected, missing disconnect() for ");
        StringBuilder var34 = new StringBuilder("Calling connect() while still connected, missing disconnect() for ").append(this.b.a);
        StringBuilder var35 = new StringBuilder("Calling connect() while still connected, missing disconnect() for ").append(" on com.google.android.gms");
        String var36 = new StringBuilder("Calling connect() while still connected, missing disconnect() for ").toString();
        int var37 = Log.e("GmsClient", var36);
        k.g(this.b.a);
        Class var39 = this.b.getClass();
        if (this.r != null && this.r != 0) {
            // jump to target [offset 7]
        }
        Class var43 = this.c.getClass();
        Class var44 = this.d.getClass();
        new y0(this.b.a, this.b.b);
        this.d.d(new y0(this.b.a, this.b.b), this.m);
        int var47 = this.w.incrementAndGet();
        int var48 = this.w.get();
        new r0(this, var48);
        this.m = new r0(this, var48);
        String var51 = this.y();
        boolean var52 = this.z();
        new e1(var51, var52);
        this.b = new e1(var51, var52);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 32]
        }
        int var58 = this.i();
        if (var58 < 17895000) {
            // jump to target [offset 3]
        }
        String var62 = String.valueOf(this.b.a);
        String var63 = "Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(var62);
        new IllegalStateException(var63);
        throw new IllegalStateException(var63);
        k.g(this.b.a);
        Class var67 = this.b.getClass();
        if (this.r != null && this.r != 0) {
            // jump to target [offset 12]
        }
        Class var71 = this.c.getClass();
        String var72 = var71.getName();
        new y0(this.b.a, this.b.b);
        c var74 = this.d.c(new y0(this.b.a, this.b.b), new IllegalStateException(var63), var72, 0);
        boolean var75 = var74.k();
        if (var75 != null && var75 != 0) {
            // jump to target [offset 115]
        }
        new StringBuilder("unable to connect to service: ");
        StringBuilder var80 = new StringBuilder("unable to connect to service: ").append(this.b.a);
        StringBuilder var81 = new StringBuilder("unable to connect to service: ").append("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ");
        String var82 = new StringBuilder("unable to connect to service: ").toString();
        int var83 = Log.w("GmsClient", var82);
        if (var74.X != -1) {
            // jump to target [offset 4]
        }
        if (var74.Y == null || var74.Y == 0) {
            // jump to target [offset 14]
        }
        new Bundle();
        new Bundle().putParcelable("pendingIntent", var74.Y);
        int var92 = this.w.get();
        new t0(this, 16, new Bundle());
        Message var94 = this.f.obtainMessage(7, var92, -1, new t0(this, 16, new Bundle()));
        boolean var95 = this.f.sendMessage(var94);
        if (this.m == null || this.m == 0) {
            // jump to target [offset 42]
        }
        k.g(this.b.a);
        Class var100 = this.b.getClass();
        if (this.r != null && this.r != 0) {
            // jump to target [offset 7]
        }
        Class var104 = this.c.getClass();
        Class var105 = this.d.getClass();
        new y0(this.b.a, this.b.b);
        this.d.d(new y0(this.b.a, this.b.b), this.m);
        this.m = new Bundle();
        return;
        throw this.m;
    }

    public final boolean a() {
        if (this.n != 4) {
            // jump to target [offset 4]
        }
        return 0;
        throw 0;
    }

    public final void b() {
        int var1 = this.w.incrementAndGet();
        int var2 = this.l.size();
        if (0 >= var2) {
            // jump to target [offset 16]
        }
        Object var6 = this.l.get(0);
        var6.b();
        var6.clear();
        this.i = 0;
        this.D(1, 0);
        return;
        throw 0;
        throw 1;
    }

    public void d(String p0) {
        this.a = p0;
        this.b();
        return;
    }

    public final void e(b$c p0) {
        this.j = p0;
        this.D(2, 0);
        return;
    }

    public final boolean f() {
        if (this.n == 2) {
            // jump to target [offset 7]
        }
        if (this.n != 3) {
            // jump to target [offset 3]
        }
        return 0;
        throw this.n;
    }

    public final String g() {
        boolean var1 = this.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 5]
        }
        return "com.google.android.gms";
        u.p("Failed to connect when checking package");
        return 0;
    }

    public final boolean h() {
        return 1;
    }

    public int i() {
        return g.a;
    }

    public final void j(h p0, Set p1) {
        Bundle var1 = this.u();
        new Bundle();
        new e(6, this.q, g.a, 0, 0, e.x0, new Bundle(), 0, e.y0, e.y0, 1, 0, 0, this.s);
        String var4 = this.c.getPackageName();
        new e(6, this.q, g.a, 0, 0, e.x0, new Bundle(), 0, e.y0, e.y0, 1, 0, 0, this.s).Z = var4;
        new e(6, this.q, g.a, 0, 0, e.x0, new Bundle(), 0, e.y0, e.y0, 1, 0, 0, this.s).p0 = var1;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 13]
        }
        Object[] var10 = p1.toArray(new Scope[0]);
        new e(6, this.q, g.a, 0, 0, e.x0, new Bundle(), 0, e.y0, e.y0, 1, 0, 0, this.s).o0 = var10;
        boolean var12 = this.o();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 27]
        }
        Account var16 = this.s();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 11]
        }
        new Account("<<default account>>", "com.google");
        new e(6, this.q, g.a, 0, 0, e.x0, new Bundle(), 0, e.y0, e.y0, 1, 0, 0, this.s).q0 = new Account("<<default account>>", "com.google");
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        IBinder var25 = p0.asBinder();
        new e(6, this.q, g.a, 0, 0, e.x0, new Bundle(), 0, e.y0, e.y0, 1, 0, 0, this.s).n0 = var25;
        new e(6, this.q, g.a, 0, 0, e.x0, new Bundle(), 0, e.y0, e.y0, 1, 0, 0, this.s).r0 = b.x;
        e[] var28 = this.t();
        new e(6, this.q, g.a, 0, 0, e.x0, new Bundle(), 0, e.y0, e.y0, 1, 0, 0, this.s).s0 = var28;
        boolean var30 = this.A();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 4]
        }
        new e(6, this.q, g.a, 0, 0, e.x0, new Bundle(), 0, e.y0, e.y0, 1, 0, 0, this.s).v0 = 1;
        if (this.i == null || this.i == 0) {
            // jump to target [offset 19]
        }
        int var38 = this.w.get();
        new q0(this, var38);
        this.i.n(new q0(this, var38), new e(6, this.q, g.a, 0, 0, e.x0, new Bundle(), 0, e.y0, e.y0, 1, 0, 0, this.s));
        int var41 = Log.w("GmsClient", "mServiceBroker is null, client disconnected");
        return;
        throw "GmsClient";
        int var44 = Log.w("GmsClient", "IGmsServiceBroker.getService failed", "GmsClient");
        int var45 = this.w.get();
        new s0(this, 8, 0, 0);
        Message var47 = this.f.obtainMessage(1, var45, -1, new s0(this, 8, 0, 0));
        boolean var48 = this.f.sendMessage(var47);
        return;
        throw var47;
        int var51 = Log.w("GmsClient", "IGmsServiceBroker.getService failed", var47);
        int var52 = this.w.get();
        Message var53 = this.f.obtainMessage(6, var52, 3);
        boolean var54 = this.f.sendMessage(var53);
        return;
    }

    public final e[] k() {
        if (this.v != null && this.v != 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 0.X;
    }

    public final String l() {
        return this.a;
    }

    public final void m(p2 p0) {
        new u(p0);
        boolean var2 = p0.q.q.v0.post(new u(p0));
        return;
    }

    public boolean o() {
        return 0;
    }

    public final void q() {
        int var1 = this.i();
        int var2 = this.e.b(this.c, var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 31]
        }
        this.D(1, 0);
        new b$d(this);
        this.j = new b$d(this);
        int var9 = this.w.get();
        Message var10 = this.f.obtainMessage(3, var9, var2, 0);
        boolean var11 = this.f.sendMessage(var10);
        return;
        new b$d(this);
        this.e(new b$d(this));
        return;
    }

    public abstract IInterface r(IBinder p0);

    public Account s() {
        return 0;
    }

    public e[] t() {
        return b.x;
    }

    public Bundle u() {
        new Bundle();
        return new Bundle();
    }

    public Set v() {
        return Collections.EMPTY_SET;
    }

    public final IInterface w() {
        if (this.n == 5) {
            // jump to target [offset 27]
        }
        boolean var4 = this.a();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 13]
        }
        k.h(this.k, "Client is connected but service is null");
        return this.k;
        new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        new DeadObjectException();
        throw new DeadObjectException();
        throw new DeadObjectException();
    }

    public abstract String x();

    public abstract String y();

    public boolean z() {
        int var1 = this.i();
        if (var1 < 211700000) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
