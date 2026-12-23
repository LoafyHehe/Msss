// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.e4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import java.util.List;

public final class e4 extends c1 {

    public final b9 e;
    public Boolean f;
    public String g;

    public e4(b9 p0) {
        new l0("com.google.android.gms.measurement.internal.IMeasurementService");
        k.g(p0);
        new l0("com.google.android.gms.measurement.internal.IMeasurementService").e = p0;
        new l0("com.google.android.gms.measurement.internal.IMeasurementService").g = 0;
        return;
    }

    public final void B1(String p0, boolean p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 138]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 66]
        }
        if (this.f != null && this.f != 0) {
            // jump to target [offset 56]
        }
        boolean var11 = "com.google.android.gms".equals(this.g);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 39]
        }
        int var15 = Binder.getCallingUid();
        boolean var16 = h.a(this.e.u0.q, var15);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 25]
        }
        l var20 = l.a(this.e.u0.q);
        int var21 = Binder.getCallingUid();
        boolean var22 = var20.b(var21);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        Boolean var26 = Boolean.valueOf(0);
        this.f = var26;
        boolean var28 = var26.booleanValue();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 32]
        }
        if (this.g != null && this.g != 0) {
            // jump to target [offset 20]
        }
        int var35 = Binder.getCallingUid();
        boolean var36 = h.b(this.e.u0.q, var35, p0);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 4]
        }
        this.g = p0;
        boolean var41 = p0.equals(this.g);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 3]
        }
        return;
        new StringBuilder("Unknown calling package name '");
        StringBuilder var47 = new StringBuilder("Unknown calling package name '").append(p0);
        StringBuilder var48 = new StringBuilder("Unknown calling package name '").append("'.");
        String var49 = new StringBuilder("Unknown calling package name '").toString();
        new SecurityException(var49);
        throw new SecurityException(var49);
        w1 var52 = this.e.b();
        v1 var53 = w1.m(p0);
        var52.o0.b(var53, "Measurement Service called with invalid calling package. appId");
        throw new SecurityException(var49);
        w1 var56 = this.e.b();
        var56.o0.a("Measurement Service called without app package");
        new SecurityException("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    public final void C1(Runnable p0) {
        z2 var1 = this.e.c();
        boolean var2 = var1.o();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 6]
        }
        p0.run();
        return;
        z2 var8 = this.e.c();
        var8.r(p0);
        return;
    }

    public final List E(String p0, String p1, String p2, boolean p3) {
        this.B1(p0, 1);
        z2 var2 = this.e.c();
        new k3(this, p0, p1, p2);
        x2 var4 = var2.p(new k3(this, p0, p1, p2));
        Object var5 = var4.get();
        int var6 = var5.size();
        new ArrayList(var6);
        Iterator var8 = var5.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 32]
        }
        Object var13 = var8.next();
        if (p3 != null && p3 != 0) {
            // jump to target [offset 15]
        }
        boolean var17 = j9.I(var13.c);
        if (var17 != null && var17 != 0) {
            // jump to target [offset -20]
        }
        new f9(var13);
        boolean var22 = new ArrayList(var6).add(new f9(var13));
        return new ArrayList(var6);
        w1 var24 = this.e.b();
        v1 var25 = w1.m(p0);
        var24.o0.c("Failed to get user properties as. appId", var25, var8);
        return Collections.EMPTY_LIST;
    }

    public final void I(l9 p0, j8 p1, k1 p2) {
        this.w(p0);
        k.g(p0.q);
        z2 var3 = this.e.c();
        new z3(this, p0.q, p1, p2);
        var3.r(new z3(this, p0.q, p1, p2));
        return;
    }

    public final void N0(Bundle p0, l9 p1) {
        this.w(p1);
        k.g(p1.q);
        new c4(this, p0, p1.q, p1);
        this.C1(new c4(this, p0, p1.q, p1));
        return;
    }

    public final void Q0(h p0, l9 p1) {
        k.g(p0);
        k.g(p0.Y);
        this.w(p1);
        new h(p0);
        new h(p0).q = p1.q;
        new i3(this, new h(p0), p1);
        this.C1(new i3(this, new h(p0), p1));
        return;
    }

    public final void R0(f9 p0, l9 p1) {
        k.g(p0);
        this.w(p1);
        new u3(this, p0, p1);
        this.C1(new u3(this, p0, p1));
        return;
    }

    public final o S0(l9 p0) {
        this.w(p0);
        k.d(p0.q);
        z2 var3 = this.e.c();
        new q3(this, p0);
        x2 var5 = var3.q(new q3(this, p0));
        Object var6 = var5.get(10000L, r4, TimeUnit.MILLISECONDS);
        return var6;
        w1 var8 = this.e.b();
        v1 var9 = w1.m(p0.q);
        var8.o0.c("Failed to get consent. appId", var9, var6);
        new o(0);
        return new o(0);
    }

    public final void T0(h0 p0, l9 p1) {
        k.g(p0);
        this.w(p1);
        new r3(this, p0, p1);
        this.C1(new r3(this, p0, p1));
        return;
    }

    public final void Y(long p0, String p1, String p2, String p3) {
        new h3(this, p2, p3, p1, p0, r6);
        this.C1(new h3(this, p2, p3, p1, p0, r6));
        return;
    }

    public final void Y0(l9 p0) {
        k.d(p0.q);
        k.g(p0.B0);
        new d4(this, p0);
        this.r(new d4(this, p0));
        return;
    }

    public final List a1(String p0, String p1, boolean p2, l9 p3) {
        this.w(p3);
        k.g(p3.q);
        z2 var3 = this.e.c();
        new j3(this, p3.q, p0, p1);
        x2 var5 = var3.p(new j3(this, p3.q, p0, p1));
        Object var6 = var5.get();
        int var7 = var6.size();
        new ArrayList(var7);
        Iterator var9 = var6.iterator();
        boolean var10 = var9.hasNext();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 32]
        }
        Object var14 = var9.next();
        if (p2 != null && p2 != 0) {
            // jump to target [offset 15]
        }
        boolean var18 = j9.I(var14.c);
        if (var18 != null && var18 != 0) {
            // jump to target [offset -20]
        }
        new f9(var14);
        boolean var23 = new ArrayList(var7).add(new f9(var14));
        return new ArrayList(var7);
        w1 var25 = this.e.b();
        v1 var26 = w1.m(p3.q);
        var25.o0.c("Failed to query user properties. appId", var26, var9);
        return Collections.EMPTY_LIST;
    }

    public final void c1(l9 p0) {
        this.w(p0);
        new f3(this, p0, 0);
        this.C1(new f3(this, p0, 0));
        return;
    }

    public final void d0(l9 p0, Bundle p1, h1 p2) {
        this.w(p0);
        k.g(p0.q);
        z2 var3 = this.e.c();
        new y3(this, p0, p1, p2, p0.q);
        var3.r(new y3(this, p0, p1, p2, p0.q));
        return;
    }

    public final void e0(l9 p0) {
        this.w(p0);
        new g3(this, p0);
        this.C1(new g3(this, p0));
        return;
    }

    public final void f0(l9 p0) {
        k.d(p0.q);
        this.B1(p0.q, 0);
        new o3(this, p0, 0);
        this.C1(new o3(this, p0, 0));
        return;
    }

    public final String f1(l9 p0) {
        this.w(p0);
        z2 var2 = this.e.c();
        new u8(this.e, p0);
        x2 var4 = var2.p(new u8(this.e, p0));
        Object var5 = var4.get(30000L, r4, TimeUnit.MILLISECONDS);
        return var5;
        w1 var7 = this.e.b();
        v1 var8 = w1.m(p0.q);
        var7.o0.c("Failed to get app instance id. appId", var8, var5);
        return 0;
    }

    public final List i0(String p0, String p1, String p2) {
        this.B1(p0, 1);
        z2 var2 = this.e.c();
        new m3(this, p0, p1, p2);
        x2 var4 = var2.p(new m3(this, p0, p1, p2));
        Object var5 = var4.get();
        return var5;
        w1 var7 = this.e.b();
        var7.o0.b(var5, "Failed to get conditional user properties as");
        return Collections.EMPTY_LIST;
    }

    public final List i1(String p0, String p1, l9 p2) {
        this.w(p2);
        k.g(p2.q);
        z2 var3 = this.e.c();
        new l3(this, p2.q, p0, p1);
        x2 var5 = var3.p(new l3(this, p2.q, p0, p1));
        Object var6 = var5.get();
        return var6;
        w1 var8 = this.e.b();
        var8.o0.b(var6, "Failed to get conditional user properties");
        return Collections.EMPTY_LIST;
    }

    public final void j0(l9 p0) {
        this.w(p0);
        new n3(this, p0, 0);
        this.C1(new n3(this, p0, 0));
        return;
    }

    public final void k0(l9 p0, f p1) {
        this.w(p0);
        new a4(this, p0, p1);
        this.C1(new a4(this, p0, p1));
        return;
    }

    public final void l0(l9 p0) {
        k.d(p0.q);
        k.g(p0.B0);
        new x3(this, p0, 0);
        this.r(new x3(this, p0, 0));
        return;
    }

    public final byte[] n1(h0 p0, String p1) {
        k.d(p1);
        k.g(p0);
        this.B1(p1, 1);
        w1 var4 = this.e.b();
        String var5 = this.e.u0.s0.a(p0.q);
        var4.v0.b(var5, "Log and bundle. event");
        c var7 = this.e.g();
        Class var8 = var7.getClass();
        long var9 = System.nanoTime();
        z2 var10 = this.e.c();
        new t3(this, p0, p1);
        x2 var12 = var10.q(new t3(this, p0, p1));
        Object var13 = var12.get();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 25]
        }
        w1 var17 = this.e.b();
        v1 var18 = w1.m(p1);
        var17.o0.b(var18, "Log and bundle returned null. appId");
        c var20 = this.e.g();
        Class var21 = var20.getClass();
        long var22 = System.nanoTime();
        w1 var23 = this.e.b();
        String var24 = this.e.u0.s0.a(p0.q);
        Integer var25 = Integer.valueOf(r8);
        Long var26 = Long.valueOf(var22, r10);
        var23.v0.d("Log and bundle processed. event, size, time_ms", var24, var25, var26);
        return new byte[0];
        w1 var29 = this.e.b();
        v1 var30 = w1.m(p1);
        String var31 = this.e.u0.s0.a(p0.q);
        var29.o0.d("Failed to log and bundle. appId, event, error", var30, var31, new byte[0]);
        return 0;
    }

    public final void r(Runnable p0) {
        z2 var1 = this.e.c();
        boolean var2 = var1.o();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 6]
        }
        p0.run();
        return;
        z2 var8 = this.e.c();
        var8.t(p0);
        return;
    }

    public final void w(l9 p0) {
        k.g(p0);
        k.d(p0.q);
        this.B1(p0.q, 0);
        j9 var4 = this.e.k0();
        boolean var5 = var4.m(p0.X);
        return;
    }

    public final void w1(l9 p0) {
        k.d(p0.q);
        k.g(p0.B0);
        new p3(this, p0);
        this.r(new p3(this, p0));
        return;
    }
}
