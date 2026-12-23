// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import ax.fc.c;
import ax.gc.c;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

public final class v implements d$a, d$b {

    public final LinkedList e;
    public final a$f f;
    public final a g;
    public final m h;
    public final HashSet i;
    public final HashMap j;
    public final int k;
    public final h0 l;
    public boolean m;
    public final ArrayList n;
    public c o;
    public int p;
    public final d q;

    public v(d p0, c p1) {
        new Object();
        new Object().q = p0;
        new LinkedList();
        new Object().e = new LinkedList();
        new HashSet();
        new Object().i = new HashSet();
        new HashMap();
        new Object().j = new HashMap();
        new ArrayList();
        new Object().n = new ArrayList();
        new Object().o = 0;
        new Object().p = 0;
        Looper var13 = p0.v0.getLooper();
        c$a var14 = p1.a();
        new c(var14.a, var14.b, var14.c, var14.d);
        a$f var16 = p1.c.a.a(p1.a, var13, new c(var14.a, var14.b, var14.c, var14.d), p1.d, new Object(), new Object());
        if (p1.b == null || p1.b == 0) {
            // jump to target [offset 11]
        }
        if ((var16 instanceof b) == null || (var16 instanceof b) == 0) {
            // jump to target [offset 7]
        }
        var16.s = p1.b;
        new Object().f = var16;
        new Object().g = p1.e;
        new m();
        new Object().h = new m();
        new Object().k = p1.g;
        boolean var29 = var16.o();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 31]
        }
        c$a var33 = p1.a();
        new c(var33.a, var33.b, var33.c, var33.d);
        new h0(p0.n0, p0.v0, new c(var33.a, var33.b, var33.c, var33.d));
        new Object().l = new h0(p0.n0, p0.v0, new c(var33.a, var33.b, var33.c, var33.d));
        return;
        new Object().l = p0.n0;
        return;
    }

    public final void a(c p0) {
        Iterator var1 = this.i.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 26]
        }
        Object var6 = var1.next();
        boolean var7 = j.a(p0, c.n0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        String var11 = this.f.g();
        Class var12 = var6.getClass();
        throw 0;
        var6.clear();
        return;
    }

    public final void b(Status p0) {
        k.c(this.q.v0);
        this.c(p0, 0, 0);
        return;
    }

    public final void c(Status p0, Exception p1, boolean p2) {
        k.c(this.q.v0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 3]
        }
        if (1 == 0) {
            // jump to target [offset 41]
        }
        Iterator var11 = this.e.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 28]
        }
        Object var16 = var11.next();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 7]
        }
        if (var16.a != 2) {
            // jump to target [offset -17]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 6]
        }
        var16.a(p0);
        var16.b(p1);
        var11.remove();
        return;
        g.l("Status XOR exception should be null");
        return;
    }

    public final void d() {
        new ArrayList(this.e);
        int var2 = new ArrayList(this.e).size();
        if (0 >= var2) {
            // jump to target [offset 29]
        }
        Object var6 = new ArrayList(this.e).get(0);
        boolean var7 = this.f.a();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = this.h(var6);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        boolean var15 = this.e.remove(var6);
        return;
    }

    public final void e() {
        k.c(this.q.v0);
        this.o = 0;
        this.a(c.n0);
        if (this.m == null || this.m == 0) {
            // jump to target [offset 17]
        }
        this.q.v0.removeMessages(11, this.g);
        this.q.v0.removeMessages(9, this.g);
        this.m = 0;
        Collection var10 = this.j.values();
        Iterator var11 = var10.iterator();
        boolean var12 = var11.hasNext();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 9]
        }
        this.d();
        this.g();
        return;
        Object var19 = var11.next();
        Class var20 = var19.getClass();
        throw 0;
    }

    public final void f(int p0) {
        k.c(this.q.v0);
        this.o = 0;
        this.m = 1;
        String var4 = this.f.l();
        Class var5 = this.h.getClass();
        new StringBuilder("The connection to Google Play services was lost");
        if (p0 != 1) {
            // jump to target [offset 8]
        }
        StringBuilder var10 = new StringBuilder("The connection to Google Play services was lost").append(" due to service disconnection.");
        if (" due to service disconnection." != 3) {
            // jump to target [offset 7]
        }
        StringBuilder var14 = new StringBuilder("The connection to Google Play services was lost").append(" due to dead object exception.");
        if (var4 == null || var4 == 0) {
            // jump to target [offset 10]
        }
        StringBuilder var18 = new StringBuilder("The connection to Google Play services was lost").append(" Last reason for disconnect: ");
        StringBuilder var19 = new StringBuilder("The connection to Google Play services was lost").append(var4);
        String var20 = new StringBuilder("The connection to Google Play services was lost").toString();
        new Status(20, var20, 0, 0);
        this.h.a(1, new Status(20, var20, 0, 0));
        Message var23 = Message.obtain(this.q.v0, 9, this.g);
        boolean var24 = this.q.v0.sendMessageDelayed(var23, 5000L, this.h);
        Message var25 = Message.obtain(this.q.v0, 11, this.g);
        boolean var26 = this.q.v0.sendMessageDelayed(var25, 120000L, 5000L);
        this.q.p0.a.clear();
        Collection var28 = this.j.values();
        Iterator var29 = var28.iterator();
        boolean var30 = var29.hasNext();
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        return;
        Object var35 = var29.next();
        Class var36 = var35.getClass();
        throw 0;
    }

    public final void g() {
        this.q.v0.removeMessages(12, this.g);
        Message var2 = this.q.v0.obtainMessage(12, this.g);
        boolean var3 = this.q.v0.sendMessageDelayed(var2, this.q.q, r4);
        return;
    }

    public final boolean h(o0 p0) {
        if ((p0 instanceof b0) != null && (p0 instanceof b0) != 0) {
            // jump to target [offset 24]
        }
        boolean var4 = this.f.o();
        p0.d(this.h, var4);
        p0.c(this);
        return 1;
        this.w(1);
        this.f.d("DeadObjectException thrown while running ApiCallRunner.");
        return 1;
        e[] var11 = p0.g(this);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 76]
        }
        if (r8 != null && r8 != 0) {
            // jump to target [offset 3]
        }
        e[] var18 = this.f.k();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 4]
        }
        new s(r10);
        if (0 >= r11) {
            // jump to target [offset 20]
        }
        long var26 = new e[0][idx].k();
        Long var27 = Long.valueOf(var26, r14);
        Object var28 = new s(r10).put(new e[0][idx].q, var27);
        if (0 >= new e[0]) {
            // jump to target [offset 30]
        }
        Object var32 = new s(r10).get(var11[idx].q);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 19]
        }
        long var36 = var32.longValue();
        long var37 = var11[idx].k();
        if (r16 >= 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 24]
        }
        boolean var44 = this.f.o();
        p0.d(this.h, var44);
        p0.c(this);
        return 1;
        this.w(1);
        this.f.d("DeadObjectException thrown while running ApiCallRunner.");
        return 1;
        Class var51 = this.f.getClass();
        String var52 = var51.getName();
        long var53 = 0.k();
        new StringBuilder(var52);
        StringBuilder var55 = new StringBuilder(var52).append(" could not execute call because it requires feature (");
        StringBuilder var56 = new StringBuilder(var52).append(0.q);
        StringBuilder var57 = new StringBuilder(var52).append(", ");
        StringBuilder var58 = new StringBuilder(var52).append(var53, new s(r10));
        StringBuilder var59 = new StringBuilder(var52).append(").");
        String var60 = new StringBuilder(var52).toString();
        int var61 = Log.w("GoogleApiManager", var60);
        if (this.q.w0 == null || this.q.w0 == 0) {
            // jump to target [offset 104]
        }
        boolean var65 = this.h.f(this);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 98]
        }
        new w(this.g, 0);
        int var70 = this.n.indexOf(new w(this.g, 0));
        if (var70 < 0) {
            // jump to target [offset 27]
        }
        Object var74 = this.n.get(var70);
        this.q.v0.removeMessages(15, var74);
        Message var76 = Message.obtain(this.q.v0, 15, var74);
        boolean var77 = this.q.v0.sendMessageDelayed(var76, 5000L, new StringBuilder(var52));
        boolean var78 = this.n.add(this.q.v0);
        Message var79 = Message.obtain(this.q.v0, 15, this.q.v0);
        boolean var80 = this.q.v0.sendMessageDelayed(var79, 5000L, new StringBuilder(var52));
        Message var81 = Message.obtain(this.q.v0, 16, this.q.v0);
        boolean var82 = this.q.v0.sendMessageDelayed(var81, 120000L, 5000L);
        new c(2, 0);
        boolean var84 = this.i(new c(2, 0));
        if (var84 != null && var84 != 0) {
            // jump to target [offset 9]
        }
        boolean var88 = this.q.b(new c(2, 0), this.k);
        return var44;
        new j(0);
        this.q.b(new j(0));
        return 5000L;
    }

    public final boolean i(c p0) {
        return 0;
        throw r0;
    }

    public final boolean j(boolean p0) {
        k.c(this.q.v0);
        boolean var2 = this.f.a();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 41]
        }
        boolean var6 = this.j.isEmpty();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 33]
        }
        boolean var10 = this.h.a.isEmpty();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 18]
        }
        boolean var14 = this.h.b.isEmpty();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        this.f.d("Timing out service connection.");
        return 1;
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        this.g();
        return 0;
    }

    public final void k() {
        k.c(this.q.v0);
        boolean var2 = this.f.a();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 241]
        }
        boolean var6 = this.f.f();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        k.g(this.q.n0);
        boolean var11 = this.f.h();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        int var15 = this.f.i();
        int var16 = this.q.p0.a.get(var15, -1);
        if (var16 == -1) {
            // jump to target [offset 4]
        }
        int var20 = this.q.p0.a.size();
        if (0 >= var20) {
            // jump to target [offset 18]
        }
        int var24 = this.q.p0.a.keyAt(0);
        if (var24 <= var15) {
            // jump to target [offset 9]
        }
        int var28 = this.q.p0.a.get(var24);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        if (-1 != -1) {
            // jump to target [offset 9]
        }
        int var35 = this.q.p0.b.b(this.q.n0, var15);
        this.q.p0.a.put(var15, var35);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 56]
        }
        new c(var35, 0);
        Class var41 = this.f.getClass();
        String var42 = var41.getName();
        String var43 = new c(var35, 0).toString();
        new StringBuilder();
        StringBuilder var45 = new StringBuilder().append("The service for ");
        StringBuilder var46 = new StringBuilder().append(var42);
        StringBuilder var47 = new StringBuilder().append(" is not available: ");
        StringBuilder var48 = new StringBuilder().append(var43);
        String var49 = new StringBuilder().toString();
        int var50 = Log.w("GoogleApiManager", var49);
        this.m(new c(var35, 0), 0);
        return;
        new y(new c(var35, 0), var49, this.g);
        boolean var54 = var49.o();
        if (var54 == null || var54 == 0) {
            // jump to target [offset 72]
        }
        k.g(this.l);
        if (this.l.j == null || this.l.j == 0) {
            // jump to target [offset 5]
        }
        this.l.j.b();
        int var63 = System.identityHashCode(this.l);
        Integer var64 = Integer.valueOf(var63);
        this.l.i.h = var64;
        Looper var66 = this.l.f.getLooper();
        a$f var67 = this.l.g.a(this.l.e, var66, this.l.i, this.l.i.g, this.l, this.l);
        this.l.j = var67;
        this.l.k = new y(new c(var35, 0), var49, this.g);
        if (this.l.h == null || this.l.h == 0) {
            // jump to target [offset 15]
        }
        boolean var73 = this.l.h.isEmpty();
        if (var73 == null || var73 == 0) {
            // jump to target [offset 3]
        }
        this.l.j.p();
        new g0(this.l);
        boolean var79 = this.l.j.post(new g0(this.l));
        var49.e(new y(new c(var35, 0), var49, this.g));
        return;
        new c(10);
        this.m(new c(10), this.l.j);
        return;
        new c(10);
        this.m(new c(10), this.l.j);
        return;
    }

    public final void l(o0 p0) {
        k.c(this.q.v0);
        boolean var2 = this.f.a();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 16]
        }
        boolean var6 = this.h(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        this.g();
        return;
        boolean var12 = this.e.add(p0);
        return;
        boolean var14 = this.e.add(p0);
        if (this.o == null || this.o == 0) {
            // jump to target [offset 15]
        }
        if (this.o.X == null || this.o.X == 0) {
            // jump to target [offset 11]
        }
        if (this.o.Y == null || this.o.Y == 0) {
            // jump to target [offset 7]
        }
        this.m(this.o, 0);
        return;
        this.k();
        return;
    }

    public final void m(c p0, RuntimeException p1) {
        k.c(this.q.v0);
        if (this.l == null || this.l == 0) {
            // jump to target [offset 9]
        }
        if (this.l.j == null || this.l.j == 0) {
            // jump to target [offset 5]
        }
        this.l.j.b();
        k.c(this.q.v0);
        this.o = 0;
        this.q.p0.a.clear();
        this.a(p0);
        if ((this.f instanceof e) == null || (this.f instanceof e) == 0) {
            // jump to target [offset 26]
        }
        if (p0.X == 24) {
            // jump to target [offset 20]
        }
        this.q.X = 1;
        Message var20 = this.q.v0.obtainMessage(19);
        boolean var21 = this.q.v0.sendMessageDelayed(var20, 300000L, r5);
        if (p0.X != 4) {
            // jump to target [offset 8]
        }
        this.b(d.y0);
        return;
        boolean var27 = this.e.isEmpty();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 5]
        }
        this.o = d.y0;
        return;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 12]
        }
        k.c(this.q.v0);
        this.c(0, p1, 0);
        return;
        if (this.q.w0 == null || this.q.w0 == 0) {
            // jump to target [offset 74]
        }
        Status var42 = d.c(this.g, 0);
        this.c(var42, 0, 1);
        boolean var44 = this.e.isEmpty();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 3]
        }
        boolean var48 = this.i(0);
        if (var48 != null && var48 != 0) {
            // jump to target [offset 51]
        }
        boolean var52 = this.q.b(0, this.k);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 41]
        }
        if (0.X != 18) {
            // jump to target [offset 4]
        }
        this.m = 1;
        if (this.m == null || this.m == 0) {
            // jump to target [offset 20]
        }
        Message var63 = Message.obtain(this.q.v0, 9, this.g);
        boolean var64 = this.q.v0.sendMessageDelayed(var63, 5000L, this.g);
        return;
        Status var66 = d.c(this.g, this.q.v0);
        this.b(var66);
        return;
        Status var69 = d.c(this.g, var66);
        this.b(var69);
        return;
    }

    public final void n() {
        Looper var1 = Looper.myLooper();
        Looper var2 = this.q.v0.getLooper();
        if (var1 != var2) {
            // jump to target [offset 6]
        }
        this.e();
        return;
        new s(this);
        boolean var9 = this.q.v0.post(new s(this));
        return;
    }

    public final void o(c p0) {
        k.c(this.q.v0);
        Class var2 = this.f.getClass();
        String var3 = var2.getName();
        String var4 = String.valueOf(p0);
        new StringBuilder("onSignInFailed for ");
        StringBuilder var6 = new StringBuilder("onSignInFailed for ").append(var3);
        StringBuilder var7 = new StringBuilder("onSignInFailed for ").append(" with ");
        StringBuilder var8 = new StringBuilder("onSignInFailed for ").append(var4);
        String var9 = new StringBuilder("onSignInFailed for ").toString();
        this.f.d(var9);
        this.m(p0, 0);
        return;
    }

    public final void p() {
        k.c(this.q.v0);
        this.b(d.x0);
        Class var3 = this.h.getClass();
        this.h.a(0, d.x0);
        Set var5 = this.j.keySet();
        Object[] var6 = var5.toArray(new g[0]);
        if (0 >= new g[0]) {
            // jump to target [offset 20]
        }
        new j();
        new n0(var6[idx], new j());
        this.l(new n0(var6[idx], new j()));
        new c(4);
        this.a(new c(4));
        boolean var15 = this.f.a();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 10]
        }
        new p2(this);
        this.f.m(new p2(this));
        return;
    }

    public final void r(c p0) {
        this.m(p0, 0);
        return;
    }

    public final void w(int p0) {
        Looper var1 = Looper.myLooper();
        Looper var2 = this.q.v0.getLooper();
        if (var1 != var2) {
            // jump to target [offset 6]
        }
        this.f(p0);
        return;
        new t(this, p0);
        boolean var9 = this.q.v0.post(new t(this, p0));
        return;
    }
}
