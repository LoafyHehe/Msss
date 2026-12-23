// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.b9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import ax.a0.c;
import ax.nc.c;
import ax.xc.j5;
import ax.xc.k5;
import ax.xc.m5;
import ax.xc.t5;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public final class b9 implements h4 {

    public static b9 T0;
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public FileLock F0;
    public FileChannel G0;
    public ArrayList H0;
    public ArrayList I0;
    public long J0;
    public final HashMap K0;
    public final HashMap L0;
    public final HashMap M0;
    public final HashMap N0;
    public j6 O0;
    public String P0;
    public t8 Q0;
    public long R0;
    public final x8 S0;
    public final b2 X;
    public v Y;
    public e2 Z;
    public f8 n0;
    public e o0;
    public final e9 p0;
    public final u2 q;
    public f6 q0;
    public m7 r0;
    public final p8 s0;
    public n2 t0;
    public final d3 u0;
    public final AtomicBoolean v0;
    public boolean w0;
    public long x0;
    public ArrayList y0;
    public final LinkedList z0;

    public b9(c9 p0) {
        new Object();
        new AtomicBoolean(0);
        new Object().v0 = new AtomicBoolean(0);
        new LinkedList();
        new Object().z0 = new LinkedList();
        new HashMap();
        new Object().N0 = new HashMap();
        new x8(new Object());
        new Object().S0 = new x8(new Object());
        d3 var10 = d3.r(p0.q, 0, 0);
        new Object().u0 = var10;
        new Object().J0 = -1L;
        new g8(new Object());
        new Object().s0 = new g8(new Object());
        new n8(new Object());
        new n8(new Object()).k();
        new Object().p0 = new n8(new Object());
        new n8(new Object());
        new n8(new Object()).k();
        new Object().X = new n8(new Object());
        new u2(new Object());
        new u2(new Object()).k();
        new Object().q = new u2(new Object());
        new HashMap();
        new Object().K0 = new HashMap();
        new HashMap();
        new Object().L0 = new HashMap();
        new HashMap();
        new Object().M0 = new HashMap();
        z2 var30 = new Object().c();
        new q8(new Object(), p0);
        var30.r(new q8(new Object(), p0));
        return;
    }

    public static b9 B(Service p0) {
        Context var1 = p0.getApplicationContext();
        k.g(var1);
        if (b9.T0 != null && b9.T0 != 0) {
            // jump to target [offset 28]
        }
        if (b9.T0 != null && b9.T0 != 0) {
            // jump to target [offset 17]
        }
        new c9(p0);
        new b9(new c9(p0));
        b9.T0 = new b9(new c9(p0));
        throw new b9(new c9(p0));
        return b9.T0;
    }

    public static final void C(j5 p0, String p1) {
        List var1 = p0.l();
        int var2 = var1.size();
        if (0 >= var2) {
            // jump to target [offset 32]
        }
        Object var6 = var1.get(0);
        String var7 = var6.r();
        boolean var8 = p1.equals(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 13]
        }
        p0.g();
        p0.X.F(0);
        return;
        return;
    }

    public static String K(String p0, Map p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        Set var4 = p1.entrySet();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 46]
        }
        Object var10 = var5.next();
        Object var11 = var10.getKey();
        boolean var12 = p0.equalsIgnoreCase(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset -22]
        }
        Object var16 = var10.getValue();
        boolean var17 = var16.isEmpty();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 16]
        }
        Object var21 = var10.getValue();
        Object var22 = var21.get(0);
        return var22;
        return 0;
    }

    public static void Q(Context p0, Intent p1) {
        if (Build$VERSION.SDK_INT >= 34) {
            // jump to target [offset 6]
        }
        p0.sendBroadcast(p1);
        return;
        BroadcastOptions var6 = BroadcastOptions.makeBasic();
        BroadcastOptions var7 = var6.setShareIdentityEnabled(1);
        Bundle var8 = var7.toBundle();
        p0.sendBroadcast(p1, 0, var8);
        return;
    }

    public static final boolean R(l9 p0) {
        boolean var1 = TextUtils.isEmpty(p0.X);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static final void S(t5 p0) {
        p0.g();
        p0.X.i0(9223372036854775807L, r2);
        p0.g();
        p0.X.j0(-9223372036854775808L, r2);
        int var5 = p0.a0();
        if (0 >= var5) {
            // jump to target [offset 73]
        }
        k5 var9 = p0.X.U1(0);
        long var10 = var9.v();
        long var11 = p0.X.b2();
        if (r6 >= 0) {
            // jump to target [offset 16]
        }
        long var15 = var9.v();
        p0.g();
        p0.X.i0(var15, r3);
        long var18 = var9.v();
        long var19 = p0.X.d2();
        if (r6 <= 0) {
            // jump to target [offset 16]
        }
        long var23 = var9.v();
        p0.g();
        p0.X.j0(var23, var18);
        return;
    }

    public static final void T(n8 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 25]
        }
        if (p0.Y == null || p0.Y == 0) {
            // jump to target [offset 3]
        }
        return;
        Class var8 = p0.getClass();
        String var9 = String.valueOf(var8);
        String var10 = "Component not initialized: ".concat(var9);
        d.u(var10);
        return;
        d.u("Upload Component not created");
        return;
    }

    public static final Boolean U(l9 p0) {
        boolean var1 = TextUtils.isEmpty(p0.L0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 34]
        }
        w0 var5 = w0.b(p0.L0);
        int var6 = var5.a.ordinal();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 18]
        }
        if (var6 == 1) {
            // jump to target [offset 15]
        }
        if (var6 == 2) {
            // jump to target [offset 9]
        }
        if (var6 == 3) {
            // jump to target [offset 3]
        }
        return Boolean.FALSE;
        return Boolean.TRUE;
        return 0;
        return p0.y0;
    }

    public static final void d0(j5 p0, int p1, String p2) {
        List var1 = p0.l();
        int var2 = var1.size();
        if (0 >= var2) {
            // jump to target [offset 22]
        }
        Object var6 = var1.get(0);
        String var7 = var6.r();
        boolean var8 = "_err".equals(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return;
        m5 var13 = n5.C();
        var13.l("_err");
        var13.n(0, var8);
        g9 var16 = var13.i();
        m5 var17 = n5.C();
        var17.l("_ev");
        var17.m(p2);
        g9 var20 = var17.i();
        p0.n(var16);
        p0.n(var20);
        return;
    }

    public final void A() {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        if (this.w0 != null && this.w0 != 0) {
            // jump to target [offset 409]
        }
        this.w0 = 1;
        z2 var8 = this.c();
        var8.i();
        if (this.F0 == null || this.F0 == 0) {
            // jump to target [offset 19]
        }
        boolean var13 = this.F0.isValid();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        w1 var17 = this.b();
        var17.w0.a("Storage concurrent access okay");
        File var19 = this.u0.q.getFilesDir();
        new File(var19, "google_app_measurement.db");
        String var21 = new File(var19, "google_app_measurement.db").getPath();
        new File(var21);
        new RandomAccessFile(new File(var21), "rw");
        FileChannel var24 = e.m(new RandomAccessFile(new File(var21), "rw"));
        this.G0 = var24;
        FileLock var26 = var24.tryLock();
        this.F0 = var26;
        if (var26 == null || var26 == 0) {
            // jump to target [offset 274]
        }
        w1 var31 = this.b();
        var31.w0.a("Storage concurrent access okay");
        z2 var33 = this.c();
        var33.i();
        if (this.G0 == null || this.G0 == 0) {
            // jump to target [offset 63]
        }
        boolean var38 = this.G0.isOpen();
        if (var38 != null && var38 != 0) {
            // jump to target [offset 3]
        }
        ByteBuffer var42 = ByteBuffer.allocate(4);
        FileChannel var43 = this.G0.position(0L, "rw");
        int var44 = this.G0.read(var42);
        if (var44 == 4) {
            // jump to target [offset 23]
        }
        if (var44 == -1) {
            // jump to target [offset 49]
        }
        w1 var51 = this.b();
        Integer var52 = Integer.valueOf(var44);
        var51.r0.b(var52, "Unexpected data length. Bytes read");
        Buffer var54 = var51.r0.flip();
        int var55 = var51.r0.getInt();
        w1 var56 = this.b();
        var56.o0.b(var52, "Failed to read from channel");
        w1 var58 = this.b();
        var58.o0.a("Bad channel to read from");
        l1 var60 = this.u0.q();
        var60.j();
        z2 var62 = this.c();
        var62.i();
        if (var55 <= var60.n0) {
            // jump to target [offset 22]
        }
        w1 var67 = this.b();
        Integer var68 = Integer.valueOf(var55);
        Integer var69 = Integer.valueOf(var60.n0);
        var67.o0.c("Panic: can't downgrade version. Previous, current version", var68, var69);
        return;
        if (var55 >= var69) {
            // jump to target [offset 185]
        }
        z2 var75 = this.c();
        var75.i();
        if (this.G0 == null || this.G0 == 0) {
            // jump to target [offset 92]
        }
        boolean var80 = this.G0.isOpen();
        if (var80 != null && var80 != 0) {
            // jump to target [offset 3]
        }
        ByteBuffer var84 = ByteBuffer.allocate(4);
        ByteBuffer var85 = var84.putInt(var69);
        Buffer var86 = var84.flip();
        FileChannel var87 = this.G0.truncate(0L, "rw");
        int var88 = this.G0.write(var84);
        this.G0.force(var67.o0);
        long var90 = this.G0.size();
        if (var67.o0 == null || var67.o0 == 0) {
            // jump to target [offset 24]
        }
        w1 var94 = this.b();
        long var95 = this.G0.size();
        Long var96 = Long.valueOf(var95, 4L);
        var94.o0.b(var96, "Error writing to channel. Bytes written");
        w1 var98 = this.b();
        Integer var99 = Integer.valueOf(var55);
        Integer var100 = Integer.valueOf(var69);
        var98.w0.c("Storage version upgraded. Previous, current version", var99, var100);
        return;
        w1 var103 = this.b();
        var103.o0.b(var98.w0, "Failed to write to channel");
        w1 var105 = this.b();
        var105.o0.a("Failed to write to channel");
        w1 var107 = this.b();
        Integer var108 = Integer.valueOf(var55);
        Integer var109 = Integer.valueOf(var100);
        var107.o0.c("Storage version upgrade failed. Previous, current version", var108, var109);
        return;
        w1 var112 = this.b();
        var112.o0.a("Storage concurrent data access panic");
        w1 var114 = this.b();
        var114.r0.b(var112.o0, "Storage lock already acquired");
        w1 var116 = this.b();
        var116.o0.b(var112.o0, "Failed to access storage lock file");
        w1 var118 = this.b();
        var118.o0.b(var112.o0, "Failed to acquire storage lock");
        return;
    }

    public final int D(String p0, n p1) {
        z3 var1 = this.q.D(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 8]
        }
        p1.e(k4.n0, m.s0);
        return 1;
        b9.T(this.Y);
        d2 var8 = this.Y.m0(m.s0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 36]
        }
        String var12 = var8.s();
        w0 var13 = w0.b(var12);
        if (var13.a != i4.Y) {
            // jump to target [offset 20]
        }
        i4 var17 = this.q.m(m.s0, k4.n0);
        if (var17 == i4.X) {
            // jump to target [offset 12]
        }
        p1.e(k4.n0, m.r0);
        if (var17 != i4.n0) {
            // jump to target [offset 16]
        }
        p1.e(k4.n0, m.Y);
        boolean var26 = this.q.C(i4.n0, k4.n0);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    public final HashMap E(k5 p0) {
        new HashMap();
        e9 var2 = this.j0();
        new HashMap();
        List var4 = p0.q();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 34]
        }
        Object var10 = var5.next();
        String var11 = var10.r();
        boolean var12 = var11.startsWith("gad_");
        if (var12 == null || var12 == 0) {
            // jump to target [offset -22]
        }
        Serializable var16 = e9.x(var10);
        if (var16 == null || var16 == 0) {
            // jump to target [offset -28]
        }
        String var20 = var10.r();
        Object var21 = new HashMap().put(var20, var16);
        Set var22 = new HashMap().entrySet();
        Iterator var23 = var22.iterator();
        boolean var24 = var23.hasNext();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 26]
        }
        Object var28 = var23.next();
        Object var29 = var28.getKey();
        Object var30 = var28.getValue();
        String var31 = String.valueOf(var30);
        Object var32 = new HashMap().put(var29, var31);
        return new HashMap();
    }

    public final void F() {
        z2 var1 = this.c();
        var1.i();
        boolean var3 = this.z0.isEmpty();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 90]
        }
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 12]
        }
        new t8(this, this.u0);
        this.Q0 = new t8(this, this.u0);
        if (r4 == null || r4 == 0) {
            // jump to target [offset 3]
        }
        return;
        c var16 = this.g();
        Class var17 = var16.getClass();
        long var18 = SystemClock.elapsedRealtime();
        Object var19 = a1.C0.a(0);
        int var20 = var19.intValue();
        long var21 = Math.max(0L, r3, var20, 0);
        w1 var22 = this.b();
        Long var23 = Long.valueOf(var21, new t8(this, this.u0));
        var22.w0.b(var23, "Scheduling notify next app runnable, delay in ms");
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 12]
        }
        new t8(this, this.u0);
        this.Q0 = new t8(this, this.u0);
        new t8(this, this.u0).b(var21, new t8(this, this.u0));
        return;
    }

    public final boolean G(long p0, String p1) {
        Long var1 = Long.valueOf(1L, r6);
        v var2 = this.g0();
        var2.W();
        new y8(this);
        v var5 = this.g0();
        var5.U(p1, p0, r12, this.J0, r14, new y8(this));
        if (new y8(this).c == null || new y8(this).c == 0) {
            // jump to target [offset 8]
        }
        boolean var10 = new y8(this).c.isEmpty();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 5]
        }
        c9 var14 = new y8(this).a.k();
        var14.g();
        var14.X.b0();
        int var17 = new y8(this).c.size();
        if (0 >= var17) {
            // jump to target [offset 1586]
        }
        Object var21 = new y8(this).c.get(0);
        c9 var22 = var21.k();
        u2 var23 = this.f0();
        String var24 = new y8(this).a.q();
        String var25 = var22.p();
        boolean var26 = var23.x(var24, var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 134]
        }
        w1 var30 = this.b();
        String var31 = new y8(this).a.q();
        v1 var32 = w1.m(var31);
        String var33 = var22.p();
        String var34 = this.u0.s0.a(var33);
        var30.r0.c("Dropping blocked raw event. appId", var32, var34);
        u2 var36 = this.f0();
        String var37 = new y8(this).a.q();
        String var38 = var36.e(var37, "measurement.upload.blacklist_internal");
        boolean var39 = "1".equals(var38);
        if (var39 != null && var39 != 0) {
            // jump to target [offset 65]
        }
        u2 var43 = this.f0();
        String var44 = new y8(this).a.q();
        String var45 = var43.e(var44, "measurement.upload.blacklist_public");
        boolean var46 = "1".equals(var45);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 3]
        }
        String var50 = var22.p();
        boolean var51 = "_err".equals(var50);
        if (var51 != null && var51 != 0) {
            // jump to target [offset 32]
        }
        j9 var55 = this.k0();
        String var56 = new y8(this).a.q();
        String var57 = var22.p();
        j9.y(this.S0, var56, 11, "_ev", var57, 0);
        String var59 = var22.p();
        boolean var60 = var59.equals("purchase");
        if (var60 != null && var60 != 0) {
            // jump to target [offset 18]
        }
        boolean var64 = var59.equals("_iap");
        if (var64 != null && var64 != 0) {
            // jump to target [offset 12]
        }
        boolean var68 = var59.equals("ecommerce_purchase");
        if (var68 == null || var68 == 0) {
            // jump to target [offset 3]
        }
        m5 var72 = n5.C();
        var72.l("_ct");
        if (0 != null && 0 != 0) {
            // jump to target [offset 29]
        }
        String var77 = new y8(this).a.q();
        boolean var78 = this.P(var77, "purchase");
        if (var78 == null || var78 == 0) {
            // jump to target [offset 17]
        }
        boolean var82 = this.P(var77, "_iap");
        if (var82 == null || var82 == 0) {
            // jump to target [offset 11]
        }
        boolean var86 = this.P(var77, "ecommerce_purchase");
        if (var86 == null || var86 == 0) {
            // jump to target [offset 5]
        }
        var72.m("returning");
        g9 var91 = var72.i();
        var22.n(var91);
        String var93 = var22.p();
        String var94 = k0.l("_ai", m4.Z, m4.X);
        boolean var95 = var93.equals(var94);
        if (var95 == null || var95 == 0) {
            // jump to target [offset 109]
        }
        var22.g();
        var22.X.G("_ai");
        w1 var101 = this.b();
        var101.w0.a("Renaming ad_impression to _ai");
        w1 var103 = this.b();
        String var104 = var103.o();
        boolean var105 = Log.isLoggable(var104, 5);
        if (var105 == null || var105 == 0) {
            // jump to target [offset 73]
        }
        int var109 = var22.X.r();
        if (0 >= var109) {
            // jump to target [offset 62]
        }
        n5 var113 = var22.m(0);
        String var114 = var113.r();
        boolean var115 = "ad_platform".equals(var114);
        if (var115 == null || var115 == 0) {
            // jump to target [offset 43]
        }
        n5 var119 = var22.m(0);
        String var120 = var119.t();
        // ... (1705 additional opcodes)
    }

    public final void H(t5 p0, long p1, boolean p2) {
        if (1 == p2) {
            // jump to target [offset 6]
        }
        b9.T(this.Y);
        String var5 = p0.s();
        h9 var6 = this.Y.e0(var5, "_lte");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 38]
        }
        String var10 = p0.s();
        c var11 = this.g();
        Class var12 = var11.getClass();
        long var13 = System.currentTimeMillis();
        long var14 = var6.e.longValue();
        Long var15 = Long.valueOf(var14, r9);
        new h9(var10, "auto", "_lte", var13, r7, var15);
        String var17 = p0.s();
        c var18 = this.g();
        Class var19 = var18.getClass();
        long var20 = System.currentTimeMillis();
        Long var21 = Long.valueOf(p1, r13);
        new h9(var17, "auto", "_lte", var20, r7, var21);
        h6 var23 = i6.B();
        var23.g();
        var23.X.D("_lte");
        c var26 = this.g();
        Class var27 = var26.getClass();
        long var28 = System.currentTimeMillis();
        var23.g();
        var23.X.C(var28, "auto");
        long var31 = new h9(var17, "auto", "_lte", var20, r7, var21).e.longValue();
        var23.g();
        var23.X.G(var31, r7);
        g9 var34 = var23.i();
        int var35 = e9.R(p0, "_lte");
        if (var35 < 0) {
            // jump to target [offset 13]
        }
        p0.g();
        p0.X.d0(var35, var34);
        p0.X.g();
        p0.X.X.e0(var34);
        if (p0.X.X <= 0) {
            // jump to target [offset 28]
        }
        b9.T(this.Y);
        boolean var47 = this.Y.d0(new h9(var17, "auto", "_lte", var20, r7, var21));
        if (1 == p2) {
            // jump to target [offset 5]
        }
        w1 var51 = this.b();
        var51.w0.c("Updated engagement user property. scope, value", "session-scoped", new h9(var17, "auto", "_lte", var20, r7, var21).e);
        return;
    }

    public final boolean I(j5 p0, j5 p1) {
        String var1 = p0.p();
        boolean var2 = "_e".equals(var1);
        k.a(var2);
        e9 var4 = this.j0();
        g9 var5 = p0.i();
        n5 var6 = e9.q(var5, "_sc");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        String var10 = 0.t();
        e9 var11 = this.j0();
        g9 var12 = p1.i();
        n5 var13 = e9.q(var12, "_pc");
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        String var17 = var13.t();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 111]
        }
        boolean var21 = var17.equals(var10);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 105]
        }
        String var25 = p0.p();
        boolean var26 = "_e".equals(var25);
        k.a(var26);
        e9 var28 = this.j0();
        g9 var29 = p0.i();
        n5 var30 = e9.q(var29, "_et");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 75]
        }
        boolean var34 = var30.u();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 69]
        }
        long var38 = var30.v();
        if (r6 > 0) {
            // jump to target [offset 3]
        }
        long var42 = var30.v();
        e9 var43 = this.j0();
        g9 var44 = p1.i();
        n5 var45 = e9.q(var44, "_et");
        if (var45 == null || var45 == 0) {
            // jump to target [offset 15]
        }
        long var49 = var45.v();
        if (r8 <= 0) {
            // jump to target [offset 7]
        }
        long var53 = var45.v();
        e9 var54 = this.j0();
        Long var55 = Long.valueOf(var42, var13);
        e9.o(p1, "_et", var55);
        e9 var57 = this.j0();
        Long var58 = Long.valueOf(1L, "_et");
        e9.o(p0, "_fr", var58);
        return 1;
        return 0;
    }

    public final boolean J() {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        b9.T(this.Y);
        long var5 = this.Y.E("select count(1) > 0 from raw_events", 0);
        if (r4 == null || r4 == 0) {
            // jump to target [offset 3]
        }
        b9.T(this.Y);
        String var10 = this.Y.q();
        boolean var11 = TextUtils.isEmpty(var10);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final void L() {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        if (r6 <= 0) {
            // jump to target [offset 61]
        }
        c var7 = this.g();
        Class var8 = var7.getClass();
        long var9 = SystemClock.elapsedRealtime();
        long var10 = Math.abs(var9, r3);
        if (var10 <= 0) {
            // jump to target [offset 33]
        }
        w1 var14 = this.b();
        Long var15 = Long.valueOf(3600000L, r7);
        var14.w0.b(var15, "Upload has been suspended. Will update scheduling later in approximately ms");
        e2 var17 = this.h0();
        var17.a();
        b9.T(this.n0);
        this.n0.m();
        return;
        this.x0 = 0L;
        boolean var23 = this.u0.h();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 822]
        }
        boolean var27 = this.J();
        if (var27 != null && var27 != 0) {
            // jump to target [offset 4]
        }
        c var31 = this.g();
        Class var32 = var31.getClass();
        long var33 = System.currentTimeMillis();
        l var34 = this.e0();
        Object var35 = a1.P.a(0);
        long var36 = var35.longValue();
        long var37 = Math.max(0L, r5, var36, r9);
        b9.T(this.Y);
        long var39 = this.Y.E("select count(1) > 0 from raw_events where realtime = 1", 0);
        if (r13 == null || r13 == 0) {
            // jump to target [offset 4]
        }
        b9.T(this.Y);
        long var44 = this.Y.E("select count(1) > 0 from queue where has_realtime = 1", 0);
        if (r13 == null || r13 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 66]
        }
        l var51 = this.e0();
        String var52 = var51.m("debug.firebase.analytics.app");
        boolean var53 = TextUtils.isEmpty(var52);
        if (var53 != null && var53 != 0) {
            // jump to target [offset 30]
        }
        boolean var57 = ".none.".equals(var52);
        if (var57 != null && var57 != 0) {
            // jump to target [offset 22]
        }
        l var61 = this.e0();
        Object var62 = a1.K.a(0);
        long var63 = var62.longValue();
        long var64 = Math.max(0L, r5, var63, r14);
        l var65 = this.e0();
        Object var66 = a1.J.a(0);
        long var67 = var66.longValue();
        long var68 = Math.max(0L, r5, var67, r14);
        l var69 = this.e0();
        Object var70 = a1.I.a(0);
        long var71 = var70.longValue();
        long var72 = Math.max(0L, r5, var71, r14);
        long var73 = this.r0.q0.a();
        long var74 = this.r0.r0.a();
        b9.T(this.Y);
        long var76 = this.Y.F("select max(bundle_end_timestamp) from queue", 0, 0L, r5);
        b9.T(this.Y);
        long var78 = this.Y.F("select max(timestamp) from raw_events", 0, 0L, r5);
        long var79 = Math.max(var76, "select max(bundle_end_timestamp) from queue", var78, var15);
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 7]
        }
        long var83 = Math.abs(var79, var15);
        long var84 = Math.abs(var73, r16);
        long var85 = Math.abs(0L, r18);
        long var86 = Math.max(var84, "select max(bundle_end_timestamp) from queue", 0L, r5);
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        if (this.Y <= 0) {
            // jump to target [offset 7]
        }
        long var93 = Math.min(var83, var15, var86, "select max(bundle_end_timestamp) from queue");
        b9.T(this.n0);
        boolean var95 = this.n0.N(var86, "select max(bundle_end_timestamp) from queue", var72, r14);
        if (var95 != null && var95 != 0) {
            // jump to target [offset 4]
        }
        if (var95 == null || var95 == 0) {
            // jump to target [offset 66]
        }
        if (var95 < 0) {
            // jump to target [offset 62]
        }
        l var105 = this.e0();
        Object var106 = a1.R.a(0);
        int var107 = var106.intValue();
        int var108 = Math.max(0, var107);
        int var109 = Math.min(20, var108);
        if (0 >= var109) {
            // jump to target [offset 41]
        }
        l var113 = this.e0();
        Object var114 = a1.Q.a(0);
        long var115 = var114.longValue();
        long var116 = Math.max(0L, var85, var115, var72);
        if (var114 <= 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 29]
        }
        // ... (234 additional opcodes)
    }

    public final void M() {
        z2 var1 = this.c();
        var1.i();
        if (this.C0 != null && this.C0 != 0) {
            // jump to target [offset 55]
        }
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 51]
        }
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 3]
        }
        w1 var12 = this.b();
        var12.w0.a("Stopping uploading service(s)");
        if (this.y0 != null && this.y0 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var18 = this.y0.size();
        if (0 >= var18) {
            // jump to target [offset 14]
        }
        Object var22 = this.y0.get(0);
        var22.run();
        k.g(this.y0);
        this.y0.clear();
        return;
        w1 var27 = this.b();
        Boolean var28 = Boolean.valueOf(this.C0);
        Boolean var29 = Boolean.valueOf(this.D0);
        Boolean var30 = Boolean.valueOf(this.E0);
        var27.w0.d("Not stopping services. fetch, network, upload", var28, var29, var30);
        return;
    }

    public final Boolean N(d2 p0) {
        long var1 = p0.P();
        if (r6 == null || r6 == 0) {
            // jump to target [offset 30]
        }
        b var5 = c.a(this.u0.q);
        String var6 = p0.D();
        PackageInfo var7 = var5.b(0, var6);
        long var8 = p0.P();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 36]
        }
        return Boolean.TRUE;
        b var13 = c.a(this.u0.q);
        String var14 = Boolean.TRUE.D();
        PackageInfo var15 = var13.b(0, var14);
        String var16 = Boolean.TRUE.N();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 11]
        }
        boolean var20 = var16.equals(var15.versionName);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        return Boolean.TRUE;
        return Boolean.FALSE;
        return 0;
    }

    public final l9 O(String p0) {
        b9.T(this.Y);
        d2 var2 = this.Y.m0(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 246]
        }
        String var6 = var2.N();
        boolean var7 = TextUtils.isEmpty(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        Boolean var11 = this.N(var2);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 24]
        }
        boolean var15 = var11.booleanValue();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 18]
        }
        w1 var19 = this.b();
        v1 var20 = w1.m(p0);
        var19.o0.b(var20, "App version does not match; dropping. appId");
        return 0;
        String var23 = var19.o0.G();
        String var24 = var19.o0.N();
        long var25 = var19.o0.P();
        d3.m("App version does not match; dropping. appId".p0);
        "App version does not match; dropping. appId".p0.i();
        d3.m("App version does not match; dropping. appId".p0);
        "App version does not match; dropping. appId".p0.i();
        d3.m("App version does not match; dropping. appId".p0);
        "App version does not match; dropping. appId".p0.i();
        d3.m("App version does not match; dropping. appId".p0);
        "App version does not match; dropping. appId".p0.i();
        String var34 = var19.o0.J();
        d3.m("App version does not match; dropping. appId".p0);
        "App version does not match; dropping. appId".p0.i();
        Boolean var37 = var19.o0.w();
        long var38 = var19.o0.b();
        d3.m("App version does not match; dropping. appId".p0);
        "App version does not match; dropping. appId".p0.i();
        l4 var41 = this.a(p0);
        String var42 = var41.g();
        boolean var43 = var19.o0.y();
        d3.m("App version does not match; dropping. appId".p0);
        "App version does not match; dropping. appId".p0.i();
        l4 var46 = this.a(p0);
        z var47 = this.o0(p0);
        d3.m("App version does not match; dropping. appId".p0);
        "App version does not match; dropping. appId".p0.i();
        d3.m("App version does not match; dropping. appId".p0);
        "App version does not match; dropping. appId".p0.i();
        String var52 = var19.o0.C();
        String var53 = var19.o0.s();
        int var54 = var19.o0.t();
        new l9(p0, var23, var24, var25, var24, var19.o0.l, var19.o0.m, new l9(), var19.o0.n, var24, 0, var19.o0.o, 0, var34, 0L, r17, 0, var19.o0.p, 0, var37, var38, r23, var19.o0.s, var42, "", 0, var43, var19.o0.v, r30, var46.b, var47.b, var19.o0.x, var19.o0.B, r35, var52, var53, 0L, r39, var54);
        return new l9(p0, var23, var24, var25, var24, var19.o0.l, var19.o0.m, new l9(), var19.o0.n, var24, 0, var19.o0.o, 0, var34, 0L, r17, 0, var19.o0.p, 0, var37, var38, r23, var19.o0.s, var42, "", 0, var43, var19.o0.v, r30, var46.b, var47.b, var19.o0.x, var19.o0.B, r35, var52, var53, 0L, r39, var54);
        w1 var57 = this.b();
        var57.v0.b(p0, "No app data available; dropping");
        return var23;
    }

    public final boolean P(String p0, String p1) {
        b9.T(this.Y);
        d0 var2 = this.Y.I("events", p0, p1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 13]
        }
        if (r2 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public final void V(f9 p0, l9 p1) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        boolean var4 = b9.R(p1);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        if (p1.q0 != null && p1.q0 != 0) {
            // jump to target [offset 6]
        }
        d2 var11 = this.b0(p1);
        return;
        j9 var13 = this.k0();
        int var14 = var13.p0(p0.X);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 32]
        }
        j9 var18 = this.k0();
        l var19 = this.e0();
        String var20 = j9.n(p0.X, 24, 1);
        if (p0.X == null || p0.X == 0) {
            // jump to target [offset 8]
        }
        int var24 = p0.X.length();
        j9 var25 = this.k0();
        j9.y(this.S0, p1.q, var14, "_ev", var20, 0);
        return;
        j9 var28 = this.k0();
        Object var29 = p0.k();
        int var30 = var28.v(var29, p0.X);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 52]
        }
        j9 var34 = this.k0();
        l var35 = this.e0();
        String var36 = j9.n(p0.X, 24, 1);
        Object var37 = p0.k();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 11]
        }
        if ((var37 instanceof String) != null && (var37 instanceof String) != 0) {
            // jump to target [offset 10]
        }
        if ((var37 instanceof CharSequence) == null || (var37 instanceof CharSequence) == 0) {
            // jump to target [offset 3]
        }
        String var47 = var37.toString();
        int var48 = var47.length();
        j9 var49 = this.k0();
        j9.y(this.S0, p1.q, var30, "_ev", var36, var48);
        return;
        j9 var52 = this.k0();
        Object var53 = var47.k();
        Object var54 = var52.w(var53, p0.X);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 347]
        }
        boolean var58 = "_sid".equals(p0.X);
        if (var58 == null || var58 == 0) {
            // jump to target [offset 116]
        }
        k.g(p1.q);
        b9.T(this.Y);
        h9 var64 = this.Y.e0(p1.q, "_sno");
        if (var64 == null || var64 == 0) {
            // jump to target [offset 17]
        }
        if ((var64.e instanceof Long) == null || (var64.e instanceof Long) == 0) {
            // jump to target [offset 11]
        }
        long var71 = var64.e.longValue();
        if (var64 == null || var64 == 0) {
            // jump to target [offset 15]
        }
        w1 var75 = this.b();
        var75.r0.b(var64.e, "Retrieved last session number from database does not contain a valid (long) value");
        b9.T(this.Y);
        d0 var78 = this.Y.I("events", p1.q, "_s");
        if (var78 == null || var78 == 0) {
            // jump to target [offset 23]
        }
        w1 var82 = this.b();
        Long var83 = Long.valueOf(var78.c, "_sid");
        var82.w0.b(var83, "Backfill the session number. Last used session number");
        Long var85 = Long.valueOf(0L, var83);
        new f9(var47.Y, r18, var85, "_sno", var47.o0);
        this.V(new f9(var47.Y, r18, var85, "_sno", var47.o0), p1);
        k.g(p1.q);
        k.g(var47.o0);
        new h9(p1.q, var47.o0, p0.X, var47.Y, var29, var54);
        w1 var91 = this.b();
        String var92 = this.u0.s0.c(new h9(p1.q, var47.o0, p0.X, var47.Y, var29, var54).c);
        var91.w0.c("Setting user property", var92, var54);
        b9.T(this.Y);
        this.Y.W();
        boolean var96 = (var37 instanceof CharSequence).equals(new h9(p1.q, var47.o0, p0.X, var47.Y, var29, var54).c);
        if (var96 == null || var96 == 0) {
            // jump to target [offset 35]
        }
        b9.T(this.Y);
        h9 var101 = this.Y.e0(p1.q, (var37 instanceof CharSequence));
        if (var101 == null || var101 == 0) {
            // jump to target [offset 24]
        }
        boolean var105 = new h9(p1.q, var47.o0, p0.X, var47.Y, var29, var54).e.equals(var101.e);
        if (var105 != null && var105 != 0) {
            // jump to target [offset 16]
        }
        b9.T(this.Y);
        this.Y.c0(p1.q, "_lair");
        d2 var111 = this.b0(p1);
        b9.T(this.Y);
        boolean var113 = this.Y.d0(new h9(p1.q, var47.o0, p0.X, var47.Y, var29, var54));
        boolean var114 = "_sid".equals(p0.X);
        if (var114 == null || var114 == 0) {
            // jump to target [offset 61]
        }
        b9.T(this.p0);
        boolean var119 = TextUtils.isEmpty(p1.D0);
        if (var119 == null || var119 == 0) {
            // jump to target [offset 5]
        }
        // ... (50 additional opcodes)
    }

    public final void W(String p0, l9 p1) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        boolean var4 = b9.R(p1);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p1.q0 != null && p1.q0 != 0) {
            // jump to target [offset 6]
        }
        d2 var12 = this.b0(p1);
        return;
        Boolean var14 = b9.U(p1);
        boolean var15 = "_npa".equals(p0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 55]
        }
        if (var14 == null || var14 == 0) {
            // jump to target [offset 53]
        }
        w1 var22 = this.b();
        var22.v0.a("Falling back to manifest metadata value for ad personalization");
        c var24 = this.g();
        Class var25 = var24.getClass();
        long var26 = System.currentTimeMillis();
        boolean var27 = var14.booleanValue();
        if (1 == var27) {
            // jump to target [offset 5]
        }
        Long var31 = Long.valueOf(1L, "Falling back to manifest metadata value for ad personalization");
        new f9(var26, r4, var31, "_npa", "auto");
        this.V(new f9(var26, r4, var31, "_npa", "auto"), p1);
        return;
        w1 var35 = this.b();
        String var36 = this.u0.s0.c(1);
        var35.v0.b(var36, "Removing user property");
        b9.T(this.Y);
        this.Y.W();
        d2 var40 = this.b0(p1);
        boolean var41 = "_id".equals(1);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 19]
        }
        b9.T(this.Y);
        k.g("Falling back to manifest metadata value for ad personalization");
        this.Y.c0("Falling back to manifest metadata value for ad personalization", "_lair");
        b9.T(this.Y);
        k.g("Falling back to manifest metadata value for ad personalization");
        this.Y.c0("Falling back to manifest metadata value for ad personalization", "_lair");
        b9.T(this.Y);
        this.Y.X();
        w1 var53 = this.b();
        String var54 = this.u0.s0.c("_lair");
        var53.v0.b(var54, "User property removed");
        b9.T(this.Y);
        this.Y.Y();
        return;
        b9.T(this.Y);
        this.Y.Y();
        throw this.Y;
    }

    public final void X(l9 p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        k.g(p0);
        k.d(p0.q);
        boolean var6 = b9.R(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return;
        b9.T(this.Y);
        d2 var12 = this.Y.m0(p0.q);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 44]
        }
        String var16 = var12.G();
        boolean var17 = TextUtils.isEmpty(var16);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 34]
        }
        boolean var21 = TextUtils.isEmpty(p0.X);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 26]
        }
        var12.f(0L, r14);
        b9.T(this.Y);
        this.Y.n0(var12, 0);
        b9.T(this.q);
        this.q.i();
        Object var30 = this.q.q0.remove(p0.q);
        if (p0.q0 != null && p0.q0 != 0) {
            // jump to target [offset 6]
        }
        d2 var34 = this.b0(p0);
        return;
        if (p0.q0 != null && p0.q0 != 0) {
            // jump to target [offset 13]
        }
        c var39 = this.g();
        Class var40 = var39.getClass();
        long var41 = System.currentTimeMillis();
        if (p0.v0 == null || p0.v0 == 0) {
            // jump to target [offset 24]
        }
        if (p0.v0 == 1) {
            // jump to target [offset 22]
        }
        w1 var48 = this.b();
        v1 var49 = w1.m(p0.q);
        Integer var50 = Integer.valueOf(p0.v0);
        var48.r0.c("Incorrect app type, assuming installed app. appId, appType", var49, var50);
        b9.T(this.Y);
        this.Y.W();
        b9.T(this.Y);
        h9 var55 = this.Y.e0(p0.q, "_npa");
        Boolean var56 = b9.U(p0);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 21]
        }
        boolean var60 = "auto".equals(var55.b);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 3]
        }
        if (var56 == null || var56 == 0) {
            // jump to target [offset 47]
        }
        boolean var67 = var56.booleanValue();
        if (1 == var67) {
            // jump to target [offset 5]
        }
        Long var71 = Long.valueOf(1L, r16);
        new f9(var41, r19, var71, "_npa", "auto");
        if (var55 == null || var55 == 0) {
            // jump to target [offset 12]
        }
        boolean var76 = var55.e.equals(new f9(var41, r19, var71, "_npa", "auto").Z);
        if (var76 != null && var76 != 0) {
            // jump to target [offset 13]
        }
        this.V(new f9(var41, r19, var71, "_npa", "auto"), p0);
        if (var76 == null || var76 == 0) {
            // jump to target [offset 5]
        }
        this.W(new f9(var41, r19, var71, "_npa", "auto"), p0);
        l var85 = this.e0();
        boolean var86 = var85.s(0, a1.d1);
        if (var86 == null || var86 == 0) {
            // jump to target [offset 12]
        }
        this.a0(p0, p0.M0, var41);
        this.a0(p0, var41, 1L);
        d2 var92 = this.b0(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 13]
        }
        b9.T(this.Y);
        d0 var97 = this.Y.I("events", p0.q, "_f");
        b9.T(0);
        d0 var99 = 0.I("events", p0.q, "_v");
        if (var99 != null && var99 != 0) {
            // jump to target [offset 704]
        }
        if (1 != null && 1 != 0) {
            // jump to target [offset 605]
        }
        Long var106 = Long.valueOf(var41, r19);
        new f9(var41, r19, var106, "_fot", "auto");
        this.V(new f9(var41, r19, var106, "_fot", "auto"), p0);
        z2 var109 = this.c();
        var109.i();
        k.g(this.t0);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 8]
        }
        boolean var115 = p0.q.isEmpty();
        if (var115 == null || var115 == 0) {
            // jump to target [offset 7]
        }
        d3.m(this.t0.a.p0);
        this.t0.a.p0.i();
        // ... (325 additional opcodes)
    }

    public final void Y(h p0, l9 p1) {
        k.d(p0.q);
        k.g(p0.X);
        k.g(p0.Y);
        k.d(p0.Y.X);
        z2 var5 = this.c();
        var5.i();
        this.l0();
        boolean var8 = b9.R(p1);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p1.q0 != null && p1.q0 != 0) {
            // jump to target [offset 6]
        }
        d2 var16 = this.b0(p1);
        return;
        new h(p0);
        new h(p0).n0 = 0;
        b9.T(this.Y);
        this.Y.W();
        b9.T(this.Y);
        k.g(new h(p0).q);
        h var24 = this.Y.i0(new h(p0).q, new h(p0).Y.X);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 42]
        }
        boolean var28 = var24.X.equals(new h(p0).X);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 32]
        }
        w1 var32 = this.b();
        String var33 = this.u0.s0.c(new h(p0).Y.X);
        var32.r0.d("Updating a conditional user property with different origin. name, origin, origin (from DB)", var33, new h(p0).X, var24.X);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 52]
        }
        if (var24.n0 == null || var24.n0 == 0) {
            // jump to target [offset 48]
        }
        new h(p0).X = var24.X;
        new h(p0).Z = var24.Z;
        new h(p0).q0 = var24.q0;
        new h(p0).o0 = var24.o0;
        new h(p0).r0 = var24.r0;
        new h(p0).n0 = 1;
        Object var47 = new h(p0).Y.k();
        new f9(var24.Y.Y, var24.X, var47, new h(p0).Y.X, var24.Y.o0);
        new h(p0).Y = new f9(var24.Y.Y, var24.X, var47, new h(p0).Y.X, var24.Y.o0);
        boolean var50 = TextUtils.isEmpty(new h(p0).o0);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 26]
        }
        Object var54 = new h(p0).Y.k();
        new f9(new h(p0).Z, var24.Y.Y, var54, new h(p0).Y.X, new h(p0).Y.o0);
        new h(p0).Y = new f9(new h(p0).Z, var24.Y.Y, var54, new h(p0).Y.X, new h(p0).Y.o0);
        new h(p0).n0 = new h(p0).Y;
        if (new h(p0).n0 == null || new h(p0).n0 == 0) {
            // jump to target [offset 101]
        }
        k.g(new h(p0).q);
        Object var62 = new h(p0).Y.k();
        k.g(var62);
        new h9(new h(p0).q, new h(p0).X, new h(p0).Y.X, new h(p0).Y.Y, new h(p0).Y.X, var62);
        b9.T(this.Y);
        boolean var66 = this.Y.d0(new h9(new h(p0).q, new h(p0).X, new h(p0).Y.X, new h(p0).Y.Y, new h(p0).Y.X, var62));
        if (var66 == null || var66 == 0) {
            // jump to target [offset 22]
        }
        w1 var70 = this.b();
        String var71 = this.u0.s0.c(new h9(new h(p0).q, new h(p0).X, new h(p0).Y.X, new h(p0).Y.Y, new h(p0).Y.X, var62).c);
        var70.v0.d("User property updated immediately", new h(p0).q, var71, new h9(new h(p0).q, new h(p0).X, new h(p0).Y.X, new h(p0).Y.Y, new h(p0).Y.X, var62).e);
        w1 var73 = this.b();
        v1 var74 = w1.m(new h(p0).q);
        String var75 = this.u0.s0.c(var71);
        var73.o0.d("(2)Too many active user properties, ignoring", var74, var75, new h9(new h(p0).q, new h(p0).X, new h(p0).Y.X, new h(p0).Y.Y, new h(p0).Y.X, var62).e);
        if (1 == null || 1 == 0) {
            // jump to target [offset 16]
        }
        if (new h(p0).r0 == null || new h(p0).r0 == 0) {
            // jump to target [offset 12]
        }
        new h0(new h(p0).r0, new h(p0).Z, var75);
        this.l(new h0(new h(p0).r0, new h(p0).Z, var75), p1);
        b9.T(this.Y);
        boolean var86 = this.Y.h0(new h(p0));
        if (var86 == null || var86 == 0) {
            // jump to target [offset 32]
        }
        w1 var90 = this.b();
        String var91 = this.u0.s0.c(new h(p0).Y.X);
        Object var92 = new h(p0).Y.k();
        var90.v0.d("Conditional property added", new h(p0).q, var91, var92);
        w1 var94 = this.b();
        v1 var95 = w1.m(var92.q);
        String var96 = var91.s0.c(var92.Y.X);
        Object var97 = var92.Y.k();
        var94.o0.d("Too many conditional properties, ignoring", var95, var96, var97);
        b9.T(this.Y);
        this.Y.X();
        b9.T(this.Y);
        this.Y.Y();
        return;
        b9.T(this.Y);
        this.Y.Y();
        throw this.Y;
    }

    public final void Z(h p0, l9 p1) {
        k.d(p0.q);
        k.g(p0.Y);
        k.d(p0.Y.X);
        z2 var4 = this.c();
        var4.i();
        this.l0();
        boolean var7 = b9.R(p1);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p1.q0 != null && p1.q0 != 0) {
            // jump to target [offset 6]
        }
        d2 var15 = this.b0(p1);
        return;
        b9.T(this.Y);
        this.Y.W();
        d2 var19 = this.b0(p1);
        k.g(p0.q);
        b9.T(this.Y);
        h var22 = this.Y.i0(p0.q, p0.Y.X);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 95]
        }
        w1 var26 = this.b();
        String var27 = this.u0.s0.c(p0.Y.X);
        var26.v0.c("Removing conditional user property", p0.q, var27);
        b9.T(this.Y);
        this.Y.j0(p0.q, p0.Y.X);
        if (var22.n0 == null || var22.n0 == 0) {
            // jump to target [offset 18]
        }
        b9.T(this.Y);
        this.Y.c0(p0.q, p0.Y.X);
        if (p0.q.t0 == null || p0.q.t0 == 0) {
            // jump to target [offset 63]
        }
        if (p0.q.t0.X == null || p0.q.t0.X == 0) {
            // jump to target [offset 8]
        }
        Bundle var42 = p0.q.t0.X.u();
        j9 var43 = this.k0();
        h0 var44 = var43.M(p0.q.t0.q, var42, var22.X, p0.q.t0.Z, r7, 1);
        k.g(var44);
        this.l(var44, p1);
        w1 var47 = this.b();
        v1 var48 = w1.m(var44.q);
        String var49 = var43.s0.c(var44.Y.X);
        var47.r0.c("Conditional user property doesn't exist", var48, var49);
        b9.T(this.Y);
        this.Y.X();
        b9.T(this.Y);
        this.Y.Y();
        return;
        b9.T(this.Y);
        this.Y.Y();
        throw this.Y;
    }

    public final l4 a(String p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        Object var4 = this.K0.get(p0);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 36]
        }
        b9.T(this.Y);
        l4 var9 = this.Y.D(p0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        z2 var13 = this.c();
        var13.i();
        this.l0();
        Object var16 = this.K0.put(p0, l4.c);
        b9.T(this.Y);
        this.Y.P(p0, l4.c);
        return l4.c;
    }

    public final void a0(l9 p0, long p1) {
        b9.T(this.Y);
        k.g(p0.q);
        d2 var3 = this.Y.m0(p0.q);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 234]
        }
        j9 var7 = this.k0();
        String var8 = var3.G();
        boolean var9 = TextUtils.isEmpty(p0.X);
        boolean var10 = TextUtils.isEmpty(var8);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 215]
        }
        if (var10 != null && var10 != 0) {
            // jump to target [offset 213]
        }
        k.g(p0.X);
        boolean var18 = p0.X.equals(var8);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 204]
        }
        w1 var22 = this.b();
        String var23 = var3.D();
        v1 var24 = w1.m(var23);
        var22.r0.b(var24, "New GMP App Id passed in. Removing cached database data. appId");
        b9.T(this.Y);
        String var27 = var3.D();
        this.Y.j();
        this.Y.i();
        k.d(var27);
        SQLiteDatabase var31 = this.Y.Z();
        int var32 = var31.delete("events", "app_id=?", var31);
        int var33 = var31.delete("user_attributes", "app_id=?", var31);
        int var34 = var31.delete("conditional_properties", "app_id=?", var31);
        int var35 = var31.delete("apps", "app_id=?", var31);
        int var36 = var31.delete("raw_events", "app_id=?", var31);
        int var37 = var31.delete("raw_events_metadata", "app_id=?", var31);
        int var38 = var31.delete("event_filters", "app_id=?", var31);
        int var39 = var31.delete("property_filters", "app_id=?", var31);
        int var40 = var31.delete("audience_filter_values", "app_id=?", var31);
        int var41 = var31.delete("consent_settings", "app_id=?", var31);
        int var42 = var31.delete("default_event_params", "app_id=?", var31);
        int var43 = var31.delete("trigger_uris", "app_id=?", var31);
        Object var44 = dc.X.q.get();
        Class var45 = var44.getClass();
        boolean var46 = this.Y.q.Z.s(0, a1.j1);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 12]
        }
        int var50 = var31.delete("no_data_mode_events", "app_id=?", var31);
        if (var32 <= 0) {
            // jump to target [offset 18]
        }
        d3.m(this.Y.q.o0);
        Integer var55 = Integer.valueOf(var32);
        this.Y.q.o0.w0.c("Deleted application data. app, records", var27, var55);
        d3.m(this.Y.q.o0);
        v1 var58 = w1.m(0);
        this.Y.q.o0.o0.c("Error deleting application data. appId, error", var58, this.Y.q.o0.w0);
        if (var58 == null || var58 == 0) {
            // jump to target [offset 99]
        }
        long var63 = var58.P();
        if (a1.j1 == null || a1.j1 == 0) {
            // jump to target [offset 14]
        }
        long var67 = var58.P();
        if (r10 == null || r10 == 0) {
            // jump to target [offset 4]
        }
        String var71 = var58.N();
        long var72 = var58.P();
        if (var58 != null && var58 != 0) {
            // jump to target [offset 13]
        }
        if (var71 == null || var71 == 0) {
            // jump to target [offset 11]
        }
        boolean var79 = var71.equals(p0.Y);
        if (var79 != null && var79 != 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 46]
        }
        new Bundle();
        new Bundle().putString("_pv", var71);
        new f0(new Bundle());
        new h0("_au", new f0(new Bundle()), "auto", p1, r10);
        l var90 = this.e0();
        boolean var91 = var90.s(0, a1.e1);
        if (var91 == null || var91 == 0) {
            // jump to target [offset 6]
        }
        this.i(new h0("_au", new f0(new Bundle()), "auto", p1, r10), p0);
        return;
        this.j(new h0("_au", new f0(new Bundle()), "auto", p1, r10), p0);
        return;
    }

    public final w1 b() {
        k.g(this.u0);
        d3.m(this.u0.o0);
        return this.u0.o0;
    }

    public final d2 b0(l9 p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        k.g(p0);
        k.d(p0.q);
        boolean var6 = p0.C0.isEmpty();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 12]
        }
        new z8(this, p0.C0);
        Object var11 = this.M0.put(p0.q, new z8(this, p0.C0));
        b9.T(this.Y);
        d2 var13 = this.Y.m0(p0.q);
        l4 var14 = this.a(p0.q);
        l4 var15 = l4.c(100, p0.B0);
        l4 var16 = var14.j(var15);
        boolean var17 = var16.i(k4.X);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 9]
        }
        String var21 = this.r0.n(p0.q, p0.w0);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 34]
        }
        new d2(this.u0, p0.q);
        boolean var26 = var16.i(k4.Y);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 9]
        }
        String var30 = this.o(var16);
        new d2(this.u0, p0.q).F(var30);
        boolean var32 = var16.i(k4.X);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 5]
        }
        new d2(this.u0, p0.q).I("");
        boolean var37 = var32.i(k4.X);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 176]
        }
        if ("" == null || "" == 0) {
            // jump to target [offset 174]
        }
        d3.m(new d2(this.u0, p0.q).a.p0);
        new d2(this.u0, p0.q).a.p0.i();
        boolean var46 = "".equals(new d2(this.u0, p0.q).e);
        if (var46 != null && var46 != 0) {
            // jump to target [offset 158]
        }
        d3.m(new d2(this.u0, p0.q).a.p0);
        new d2(this.u0, p0.q).a.p0.i();
        boolean var52 = TextUtils.isEmpty(new d2(this.u0, p0.q).e);
        new d2(this.u0, p0.q).I("");
        if (p0.w0 == null || p0.w0 == 0) {
            // jump to target [offset 114]
        }
        Class var57 = this.r0.getClass();
        boolean var58 = var32.i(k4.X);
        if (var58 == null || var58 == 0) {
            // jump to target [offset 7]
        }
        Pair var62 = this.r0.m(var30);
        new Pair(this.u0, Boolean.FALSE);
        boolean var64 = "00000000-0000-0000-0000-000000000000".equals(new Pair(this.u0, Boolean.FALSE).first);
        if (var64 != null && var64 != 0) {
            // jump to target [offset 81]
        }
        if (var52 != null && var52 != 0) {
            // jump to target [offset 79]
        }
        boolean var71 = var32.i(k4.Y);
        if (var71 == null || var71 == 0) {
            // jump to target [offset 11]
        }
        String var75 = this.o(var32);
        new d2(this.u0, p0.q).F(var75);
        b9.T(this.Y);
        h9 var78 = this.Y.e0(var30, "_id");
        if (var78 == null || var78 == 0) {
            // jump to target [offset 100]
        }
        b9.T(this.Y);
        h9 var83 = this.Y.e0(var30, "_lair");
        if (var83 != null && var83 != 0) {
            // jump to target [offset 87]
        }
        c var87 = this.g();
        Class var88 = var87.getClass();
        long var89 = System.currentTimeMillis();
        Long var90 = Long.valueOf(1L, "00000000-0000-0000-0000-000000000000");
        new h9(var30, "auto", "_lair", var89, k4.Y, var90);
        b9.T(this.Y);
        boolean var93 = this.Y.d0(new h9(var30, "auto", "_lair", var89, k4.Y, var90));
        String var94 = new d2(this.u0, p0.q).E();
        boolean var95 = TextUtils.isEmpty(var94);
        if (var95 == null || var95 == 0) {
            // jump to target [offset -168]
        }
        boolean var99 = new h9(var30, "auto", "_lair", var89, k4.Y, var90).i(k4.Y);
        if (var99 == null || var99 == 0) {
            // jump to target [offset -174]
        }
        String var103 = this.o(new h9(var30, "auto", "_lair", var89, k4.Y, var90));
        new d2(this.u0, p0.q).F(var103);
        String var105 = new d2(this.u0, p0.q).E();
        boolean var106 = TextUtils.isEmpty(var105);
        if (var106 == null || var106 == 0) {
            // jump to target [offset -193]
        }
        boolean var110 = var103.i(k4.Y);
        if (var110 == null || var110 == 0) {
            // jump to target [offset -199]
        }
        String var114 = this.o(var103);
        new d2(this.u0, p0.q).F(var114);
        new d2(this.u0, p0.q).H(p0.X);
        boolean var117 = TextUtils.isEmpty(p0.t0);
        if (var117 != null && var117 != 0) {
            // jump to target [offset 5]
        }
        // ... (174 additional opcodes)
    }

    public final z2 c() {
        k.g(this.u0);
        d3.m(this.u0.p0);
        return this.u0.p0;
    }

    public final List c0(Bundle p0, l9 p1) {
        z2 var1 = this.c();
        var1.i();
        fd.a();
        l var4 = this.e0();
        boolean var5 = var4.s(p1.q, a1.Q0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 302]
        }
        if (p1.q != null && p1.q != 0) {
            // jump to target [offset 4]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 164]
        }
        int[] var15 = p0.getIntArray("uriSources");
        long[] var16 = p0.getLongArray("uriTimestamps");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 150]
        }
        if (var16 == null || var16 == 0) {
            // jump to target [offset 137]
        }
        if (p0 == r7) {
            // jump to target [offset 4]
        }
        if (0 >= p0) {
            // jump to target [offset 138]
        }
        b9.T(this.Y);
        k.d(p1.q);
        this.Y.i();
        this.Y.j();
        SQLiteDatabase var33 = this.Y.Z();
        String var34 = String.valueOf(var15[idx]);
        String var35 = String.valueOf(var16[idx], r11);
        int var36 = var33.delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", var35);
        d3.m(this.Y.q.o0);
        String var38 = String.valueOf(var36);
        int var39 = var38.length();
        new StringBuilder(var39);
        StringBuilder var41 = new StringBuilder(var39).append("Pruned ");
        StringBuilder var42 = new StringBuilder(var39).append(var36);
        StringBuilder var43 = new StringBuilder(var39).append(" trigger URIs. appId, source, timestamp");
        String var44 = new StringBuilder(var39).toString();
        Integer var45 = Integer.valueOf(var15[idx]);
        Long var46 = Long.valueOf(var16[idx], r11);
        this.Y.q.o0.w0.d(var44, p1.q, var45, var46);
        d3.m(this.Y.q.o0);
        v1 var49 = w1.m(p1.q);
        this.Y.q.o0.o0.c("Error pruning trigger URIs. appId", var49, var44);
        w1 var51 = this.b();
        var51.o0.a("Uri sources and timestamps do not match");
        b9.T(this.Y);
        k.d(p1.q);
        this.Y.i();
        this.Y.j();
        new ArrayList();
        SQLiteDatabase var58 = this.Y.Z();
        Cursor var59 = var58.query("trigger_uris", var58, "app_id=?", var58, 0, 0, "rowid", 0);
        boolean var60 = var59.moveToFirst();
        if (var60 == null || var60 == 0) {
            // jump to target [offset 63]
        }
        String var64 = var59.getString(0);
        if (var64 != null && var64 != 0) {
            // jump to target [offset 9]
        }
        long var68 = var59.getLong(1);
        int var69 = var59.getInt(2);
        new c8(var69, "", var68, "app_id=?");
        boolean var71 = new ArrayList().add(new c8(var69, "", var68, "app_id=?"));
        boolean var72 = var59.moveToNext();
        if (var72 != null && var72 != 0) {
            // jump to target [offset -35]
        }
        d3.m(this.Y.q.o0);
        v1 var77 = w1.m(p1.q);
        this.Y.q.o0.o0.c("Error querying trigger uris. appId", var77, new ArrayList());
        if (var59 == null || var59 == 0) {
            // jump to target [offset 5]
        }
        var59.close();
        return Collections.EMPTY_LIST;
        if (var59 == null || var59 == 0) {
            // jump to target [offset 5]
        }
        var59.close();
        throw Collections.EMPTY_LIST;
        new ArrayList();
        return new ArrayList();
    }

    public final c d() {
        return this.u0.Y;
    }

    public final long e() {
        c var1 = this.g();
        Class var2 = var1.getClass();
        long var3 = System.currentTimeMillis();
        this.r0.j();
        this.r0.i();
        long var6 = this.r0.s0.a();
        if (r8 != null && r8 != 0) {
            // jump to target [offset 29]
        }
        d3.k(this.r0.q.r0);
        SecureRandom var11 = this.r0.q.r0.h0();
        int var12 = var11.nextInt(86400000);
        this.r0.s0.b(86400000, r5);
        return var3;
    }

    public final l e0() {
        k.g(this.u0);
        return this.u0.Z;
    }

    public final Context f() {
        return this.u0.q;
    }

    public final u2 f0() {
        b9.T(this.q);
        return this.q;
    }

    public final c g() {
        k.g(this.u0);
        return this.u0.t0;
    }

    public final v g0() {
        b9.T(this.Y);
        return this.Y;
    }

    public final void h(h0 p0, String p1) {
        b9.T(this.Y);
        d2 var2 = this.Y.m0(p1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 278]
        }
        String var6 = var2.N();
        boolean var7 = TextUtils.isEmpty(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        Boolean var11 = this.N(var2);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 28]
        }
        boolean var15 = "_ui".equals(p0.q);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 40]
        }
        w1 var19 = this.b();
        v1 var20 = w1.m(p1);
        var19.r0.b(var20, "Could not find package. appId");
        boolean var22 = var19.r0.booleanValue();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 18]
        }
        w1 var26 = this.b();
        v1 var27 = w1.m(p1);
        var26.o0.b(var27, "App version does not match; dropping event. appId");
        return;
        String var30 = var27.G();
        String var31 = var27.N();
        long var32 = var27.P();
        d3.m(var2.a.p0);
        var2.a.p0.i();
        d3.m(var2.a.p0);
        var2.a.p0.i();
        d3.m(var2.a.p0);
        var2.a.p0.i();
        d3.m(var2.a.p0);
        var2.a.p0.i();
        String var41 = var27.J();
        d3.m(var2.a.p0);
        var2.a.p0.i();
        Boolean var44 = var27.w();
        long var45 = var27.b();
        d3.m(var2.a.p0);
        var2.a.p0.i();
        l4 var48 = this.a("App version does not match; dropping event. appId");
        String var49 = var48.g();
        boolean var50 = var27.y();
        d3.m(var2.a.p0);
        var2.a.p0.i();
        l4 var53 = this.a("App version does not match; dropping event. appId");
        z var54 = this.o0("App version does not match; dropping event. appId");
        d3.m(var2.a.p0);
        var2.a.p0.i();
        d3.m(var2.a.p0);
        var2.a.p0.i();
        String var59 = var27.C();
        String var60 = var27.s();
        int var61 = var27.t();
        new l9(p1, var30, var31, var32, var53.b, var27.l, var27.m, new l9(), var27.n, var30, 0, var27.o, 0, var41, 0L, var32, 0, var27.p, 0, var44, var45, r24, var27.s, var49, "", 0, var50, var27.v, r31, var53.b, var54.b, var27.x, var27.B, r36, var59, var60, 0L, r40, var61);
        this.i(var26.o0, new l9(p1, var30, var31, var32, var53.b, var27.l, var27.m, new l9(), var27.n, var30, 0, var27.o, 0, var41, 0L, var32, 0, var27.p, 0, var44, var45, r24, var27.s, var49, "", 0, var50, var27.v, r31, var53.b, var54.b, var27.x, var27.B, r36, var59, var60, 0L, r40, var61));
        return;
        w1 var65 = this.b();
        var65.v0.b(p1, "No app data available; dropping event");
        return;
    }

    public final e2 h0() {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 3]
        }
        return this.Z;
        d.u("Network broadcast receiver not created");
        return 0;
    }

    public final void i(h0 p0, l9 p1) {
        k.d(p1.q);
        x1 var2 = x1.a(p0);
        j9 var3 = this.k0();
        b9.T(this.Y);
        this.Y.i();
        this.Y.j();
        SQLiteDatabase var7 = this.Y.Z();
        Cursor var8 = var7.rawQuery("select parameters from default_event_params where app_id=?", var7);
        boolean var9 = var8.moveToFirst();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 20]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.w0.a("Default event parameters not found");
        byte[] var15 = var8.getBlob(0);
        j5 var16 = k5.A();
        c9 var17 = e9.Q(var16, var15);
        g9 var18 = var17.i();
        e9 var19 = this.Y.q.o0.w0.X.j0();
        List var20 = var18.q();
        Bundle var21 = e9.p(var20);
        var8.close();
        d3.m(this.Y.q.o0);
        v1 var24 = w1.m(p1.q);
        this.Y.q.o0.o0.c("Failed to retrieve default event parameters. appId", var24, var21);
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b(var21, "Error selecting default event parameters");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 5]
        }
        var8.close();
        var3.t(var2.d, var8);
        j9 var33 = this.k0();
        l var34 = this.e0();
        Class var35 = var34.getClass();
        int var36 = var34.q(p1.q, a1.Y);
        int var37 = Math.min(var36, 100);
        int var38 = Math.max(var37, 25);
        var33.r(var21, var38);
        h0 var40 = var21.b();
        l var41 = this.e0();
        boolean var42 = var41.s(var8, a1.h1);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 3]
        }
        boolean var46 = "_cmp".equals(var40.q);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 48]
        }
        String var50 = var40.X.q.getString("_cis");
        boolean var51 = "referrer API v2".equals(var50);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 30]
        }
        String var55 = var40.X.q.getString("gclid");
        boolean var56 = TextUtils.isEmpty(var55);
        if (var56 != null && var56 != 0) {
            // jump to target [offset 16]
        }
        new f9(var40.Z, 100, var55, "_lgclid", "auto");
        this.V(new f9(var40.Z, 100, var55, "_lgclid", "auto"), p1);
        this.j(var40, p1);
        return;
        if (var55 == null || var55 == 0) {
            // jump to target [offset 5]
        }
        var55.close();
        throw var40;
    }

    public final e i0() {
        b9.T(this.o0);
        return this.o0;
    }

    public final void j(h0 p0, l9 p1) {
        k.g(p1);
        k.d(p1.q);
        z2 var3 = this.c();
        var3.i();
        this.l0();
        x1 var6 = x1.a(p0);
        z2 var7 = this.c();
        var7.i();
        if (this.O0 == null || this.O0 == 0) {
            // jump to target [offset 12]
        }
        if (this.P0 == null || this.P0 == 0) {
            // jump to target [offset 8]
        }
        boolean var15 = this.P0.equals(p1.q);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 4]
        }
        j9.b0(this.O0, var6.d, 0);
        h0 var20 = var6.b();
        e9 var21 = this.j0();
        boolean var22 = TextUtils.isEmpty(p1.X);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        return;
        if (p1.q0 != null && p1.q0 != 0) {
            // jump to target [offset 6]
        }
        d2 var30 = this.b0(p1);
        return;
        if (p1.A0 == null || p1.A0 == 0) {
            // jump to target [offset 58]
        }
        boolean var35 = p1.A0.contains(var20.q);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 34]
        }
        Bundle var39 = var20.X.u();
        var39.putLong("ga_safelisted", 1L, r13);
        new f0(var39);
        new h0(var20.q, new f0(var39), var20.Y, var20.Z, r18);
        w1 var43 = this.b();
        var43.v0.d("Dropping non-safelisted event. appId, event name, origin", p1.q, var20.q, var20.Y);
        return;
        b9.T(this.Y);
        this.Y.W();
        boolean var48 = var20.q.equals("Dropping non-safelisted event. appId, event name, origin".q);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 98]
        }
        b9.T(this.Y);
        boolean var53 = this.Y.x(p1.q, var20.q);
        if (var53 != null && var53 != 0) {
            // jump to target [offset 87]
        }
        long var57 = "Dropping non-safelisted event. appId, event name, origin".X.q.getLong(var20.Y);
        if ("Dropping non-safelisted event. appId, event name, origin".X.q == null || "Dropping non-safelisted event. appId, event name, origin".X.q == 0) {
            // jump to target [offset 75]
        }
        b9.T(this.Y);
        boolean var62 = this.Y.x(p1.q, "_f");
        if (var62 != null && var62 != 0) {
            // jump to target [offset 50]
        }
        b9.T(this.Y);
        boolean var67 = this.Y.x(p1.q, "_v");
        if (var67 == null || var67 == 0) {
            // jump to target [offset 3]
        }
        b9.T(this.Y);
        c var72 = this.g();
        Class var73 = var72.getClass();
        long var74 = System.currentTimeMillis();
        Long var75 = Long.valueOf(var74, 0);
        Bundle var76 = this.k("Dropping non-safelisted event. appId, event name, origin", p1.q);
        this.Y.C(p1.q, var75, var20.Y, var76);
        b9.T(this.Y);
        Bundle var79 = this.k("Dropping non-safelisted event. appId, event name, origin", p1.q);
        this.Y.C(p1.q, var76, var20.Y, var79);
        b9.T(this.Y);
        k.d(p1.q);
        this.Y.i();
        this.Y.j();
        if (var20.Y >= 0) {
            // jump to target [offset 29]
        }
        d3.m(this.Y.q.o0);
        v1 var89 = w1.m(p1.q);
        Long var90 = Long.valueOf(p0.Z, r10);
        this.Y.q.o0.r0.c("Invalid time querying timed out conditional properties", var89, var90);
        String var92 = String.valueOf(p0.Z, r10);
        List var93 = Collections.EMPTY_LIST.l0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", var92);
        Iterator var94 = var93.iterator();
        boolean var95 = var94.hasNext();
        if (var95 == null || var95 == 0) {
            // jump to target [offset 64]
        }
        Object var99 = var94.next();
        if (var99 == null || var99 == 0) {
            // jump to target [offset -14]
        }
        w1 var103 = this.b();
        String var104 = this.u0.s0.c(var99.Y.X);
        Object var105 = var99.Y.k();
        var103.w0.d("User property timed out", var99.q, var104, var105);
        if (var99.p0 == null || var99.p0 == 0) {
            // jump to target [offset 10]
        }
        new h0(var99.p0, p0.Z, r10);
        this.l(new h0(var99.p0, p0.Z, r10), var43.v0);
        b9.T(this.Y);
        this.Y.j0(p1.q, var99.Y.X);
        b9.T(this.Y);
        k.d(p1.q);
        this.Y.i();
        this.Y.j();
        if (var20.Y >= 0) {
            // jump to target [offset 29]
        }
        // ... (198 additional opcodes)
    }

    public final e9 j0() {
        b9.T(this.p0);
        return this.p0;
    }

    public final Bundle k(h0 p0, String p1) {
        new Bundle();
        long var2 = p0.X.q.getLong("_sid");
        new Bundle().putLong("_sid", var2, r3);
        b9.T(this.Y);
        h9 var5 = this.Y.e0(p1, "_sno");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 17]
        }
        if ((var5.e instanceof Long) == null || (var5.e instanceof Long) == 0) {
            // jump to target [offset 11]
        }
        long var12 = var5.e.longValue();
        new Bundle().putLong("_sno", var12, (var5.e instanceof Long));
        return new Bundle();
    }

    public final j9 k0() {
        k.g(this.u0);
        d3.k(this.u0.r0);
        return this.u0.r0;
    }

    public final void l(h0 p0, l9 p1) {
        k.g(p1);
        k.d(p1.q);
        long var3 = System.nanoTime();
        z2 var4 = this.c();
        var4.i();
        this.l0();
        e9 var7 = this.j0();
        boolean var8 = TextUtils.isEmpty(p1.X);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        if (p1.q0 != null && p1.q0 != 0) {
            // jump to target [offset 6]
        }
        d2 var15 = this.b0(p1);
        return;
        u2 var17 = this.f0();
        boolean var18 = var17.x(p1.q, p0.q);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 168]
        }
        w1 var22 = this.b();
        v1 var23 = w1.m(p1.q);
        String var24 = this.u0.s0.a(p0.q);
        var22.r0.c("Dropping blocked event. appId", var23, var24);
        u2 var26 = this.f0();
        String var27 = var26.e(p1.q, "measurement.upload.blacklist_internal");
        boolean var28 = "1".equals(var27);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 18]
        }
        u2 var32 = this.f0();
        String var33 = var32.e(p1.q, "measurement.upload.blacklist_public");
        boolean var34 = "1".equals(var33);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 4]
        }
        boolean var38 = "_err".equals(p1.q);
        if (var38 != null && var38 != 0) {
            // jump to target [offset 104]
        }
        j9 var42 = this.k0();
        j9.y(this.S0, p1.q, 11, "_ev", p1.q, 0);
        return;
        v var45 = this.g0();
        d2 var46 = var45.m0(p1.q);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 77]
        }
        d3.m(var46.a.p0);
        var46.a.p0.i();
        d3.m(var46.a.p0);
        var46.a.p0.i();
        long var54 = Math.max(var46.S, "events", var46.R, var46.a.p0);
        c var55 = this.g();
        Class var56 = var55.getClass();
        long var57 = System.currentTimeMillis();
        long var58 = Math.abs(var57, "events");
        l var59 = this.e0();
        Object var60 = a1.O.a(0);
        long var61 = var60.longValue();
        if ("events" <= 0) {
            // jump to target [offset 16]
        }
        w1 var65 = this.b();
        var65.v0.a("Fetching config for blocked app");
        this.y(var46);
        return;
        x1 var69 = x1.a(p0);
        j9 var70 = this.k0();
        l var71 = this.e0();
        Class var72 = var71.getClass();
        int var73 = var71.q(p1.q, a1.Y);
        int var74 = Math.min(var73, 100);
        int var75 = Math.max(var74, 25);
        var70.r(var69, var75);
        l var77 = this.e0();
        int var78 = var77.q(p1.q, a1.h0);
        int var79 = Math.min(var78, 35);
        int var80 = Math.max(var79, 10);
        Set var81 = var69.d.keySet();
        new TreeSet(var81);
        Iterator var83 = new TreeSet(var81).iterator();
        boolean var84 = var83.hasNext();
        if (var84 == null || var84 == 0) {
            // jump to target [offset 32]
        }
        Object var88 = var83.next();
        boolean var89 = "items".equals(var88);
        if (var89 == null || var89 == 0) {
            // jump to target [offset 13]
        }
        j9 var93 = this.k0();
        Parcelable[] var94 = var69.d.getParcelableArray(var88);
        var93.s(var94, var80);
        h0 var96 = var69.b();
        w1 var97 = this.b();
        String var98 = var97.o();
        boolean var99 = Log.isLoggable(var98, 2);
        if (var99 == null || var99 == 0) {
            // jump to target [offset 22]
        }
        w1 var103 = this.b();
        String var104 = "Fetching config for blocked app".s0.d(var96);
        var103.w0.b(var104, "Logging event");
        v var106 = this.g0();
        var106.W();
        d2 var108 = this.b0(var65.v0);
        boolean var109 = "ecommerce_purchase".equals(var96.q);
        if (var109 != null && var109 != 0) {
            // jump to target [offset 16]
        }
        boolean var113 = "purchase".equals(var96.q);
        if (var113 != null && var113 != 0) {
            // jump to target [offset 8]
        }
        boolean var117 = "refund".equals(var96.q);
        if (var117 == null || var117 == 0) {
            // jump to target [offset 4]
        }
        // ... (1349 additional opcodes)
    }

    public final void l0() {
        boolean var1 = this.v0.get();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        d.u("UploadController is not initialized");
        return;
    }

    public final void m(d2 p0, t5 p1) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        String var4 = p1.X.C0();
        new EnumMap(k4.class);
        int var6 = var4.length();
        k4[] var7 = k4.values();
        if (var6 < var7) {
            // jump to target [offset 63]
        }
        char var11 = var4.charAt(0);
        if (var11 == 49) {
            // jump to target [offset 3]
        }
        k4[] var15 = k4.values();
        if (0 >= 49) {
            // jump to target [offset 38]
        }
        char var19 = var4.charAt(1);
        m[] var20 = m.values();
        if (0 >= r14) {
            // jump to target [offset 13]
        }
        if (var20[idx].q != var19) {
            // jump to target [offset 3]
        }
        Object var27 = new EnumMap(k4.class).put(var15[idx], m.X);
        new n(new EnumMap(k4.class));
        new n(0);
        String var30 = p0.D();
        z2 var31 = this.c();
        var31.i();
        this.l0();
        l4 var34 = this.a(var30);
        Object var35 = var34.a.get(k4.X);
        if (var35 != null && var35 != 0) {
            // jump to target [offset 3]
        }
        int var39 = i4.X.ordinal();
        if (var39 == 1) {
            // jump to target [offset 14]
        }
        if (var39 == 2) {
            // jump to target [offset 8]
        }
        if (var39 == 3) {
            // jump to target [offset 6]
        }
        new n(0).e(k4.X, m.s0);
        new n(0).d(k4.X, var34.b);
        new n(0).e(k4.X, m.r0);
        Object var52 = var34.a.get(k4.Y);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 3]
        }
        int var56 = var52.ordinal();
        if (var56 == 1) {
            // jump to target [offset 14]
        }
        if (var56 == 2) {
            // jump to target [offset 8]
        }
        if (var56 == 3) {
            // jump to target [offset 6]
        }
        new n(0).e(k4.Y, m.s0);
        new n(0).d(k4.Y, var34.b);
        new n(0).e(k4.Y, m.r0);
        String var69 = p0.D();
        z2 var70 = this.c();
        var70.i();
        this.l0();
        z var73 = this.o0(var69);
        l4 var74 = this.a(var69);
        z var75 = this.q0(var69, var73, var74, new n(0));
        k.g(var75.c);
        boolean var77 = var75.c.booleanValue();
        p1.g();
        p1.X.g1(var77);
        boolean var80 = TextUtils.isEmpty(var75.d);
        if (var80 != null && var80 != 0) {
            // jump to target [offset 12]
        }
        p1.g();
        p1.X.h1(var75.d);
        z2 var86 = this.c();
        var86.i();
        this.l0();
        m9 var89 = p1.X.V1();
        List var90 = DesugarCollections.unmodifiableList(var89);
        Iterator var91 = var90.iterator();
        boolean var92 = var91.hasNext();
        if (var92 == null || var92 == 0) {
            // jump to target [offset 19]
        }
        Object var96 = var91.next();
        String var97 = var96.s();
        boolean var98 = "_npa".equals(var97);
        if (var98 == null || var98 == 0) {
            // jump to target [offset -22]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 122]
        }
        Object var105 = new n(0).X.get(k4.n0);
        if (var105 != null && var105 != 0) {
            // jump to target [offset 3]
        }
        if (m.X == m.X) {
            // jump to target [offset 4]
        }
        b9.T(this.Y);
        String var113 = p0.D();
        h9 var114 = this.Y.e0(var113, "_npa");
        if (var114 == null || var114 == 0) {
            // jump to target [offset 37]
        }
        boolean var118 = "tcf".equals(var114.b);
        if (var118 == null || var118 == 0) {
            // jump to target [offset 9]
        }
        // ... (190 additional opcodes)
    }

    public final void m0(l9 p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        k.d(p0.q);
        l4 var5 = l4.c(p0.G0, p0.B0);
        l4 var6 = this.a(p0.q);
        w1 var7 = this.b();
        var7.w0.c("Setting storage consent for package", p0.q, var5);
        z2 var9 = this.c();
        var9.i();
        this.l0();
        Object var12 = this.K0.put(p0.q, var5);
        b9.T(this.Y);
        this.Y.P(p0.q, var5);
        return;
    }

    public final void n(d2 p0, t5 p1) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        q4 var4 = u4.P();
        d3.m(p0.a.p0);
        p0.a.p0.i();
        if (p0.H == null || p0.H == 0) {
            // jump to target [offset 29]
        }
        c9 var10 = e9.Q(var4, p0.H);
        w1 var11 = this.b();
        String var12 = p0.D();
        v1 var13 = w1.m(var12);
        var11.r0.b(var13, "Failed to parse locally stored ad campaign info. appId");
        List var15 = p1.Z();
        Iterator var16 = var15.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 489]
        }
        Object var21 = var16.next();
        String var22 = var21.t();
        boolean var23 = var22.equals("_cmp");
        if (var23 == null || var23 == 0) {
            // jump to target [offset -23]
        }
        n5 var27 = e9.q(var21, "gclid");
        if (var27 != null && var27 != 0) {
            // jump to target [offset 4]
        }
        Serializable var31 = e9.x(0);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 3]
        }
        n5 var35 = e9.q(var21, "gbraid");
        if (var35 != null && var35 != 0) {
            // jump to target [offset 4]
        }
        Serializable var39 = e9.x(0);
        if (var39 != null && var39 != 0) {
            // jump to target [offset 3]
        }
        n5 var43 = e9.q(var21, "gad_source");
        if (var43 != null && var43 != 0) {
            // jump to target [offset 4]
        }
        Serializable var47 = e9.x(0);
        if (var47 != null && var47 != 0) {
            // jump to target [offset 3]
        }
        Object var51 = a1.i1.a(0);
        String[] var52 = var51.split(",");
        e9 var53 = this.j0();
        new HashMap();
        List var55 = var21.q();
        Iterator var56 = var55.iterator();
        boolean var57 = var56.hasNext();
        if (var57 == null || var57 == 0) {
            // jump to target [offset 36]
        }
        Object var61 = var56.next();
        List var62 = Arrays.asList(var52);
        String var63 = var61.r();
        boolean var64 = var62.contains(var63);
        if (var64 == null || var64 == 0) {
            // jump to target [offset -24]
        }
        Serializable var68 = e9.x(var61);
        if (var68 == null || var68 == 0) {
            // jump to target [offset -30]
        }
        String var72 = var61.r();
        Object var73 = new HashMap().put(var72, var68);
        boolean var74 = new HashMap().isEmpty();
        if (var74 != null && var74 != 0) {
            // jump to target [offset -159]
        }
        Long var78 = Long.valueOf(0L, new HashMap());
        n5 var79 = e9.q(var21, "click_timestamp");
        if (var79 != null && var79 != 0) {
            // jump to target [offset 4]
        }
        Serializable var83 = e9.x(0);
        if (var83 != null && var83 != 0) {
            // jump to target [offset 3]
        }
        long var87 = var83.longValue();
        if (var68 > 0) {
            // jump to target [offset 6]
        }
        long var91 = var21.v();
        n5 var92 = e9.q(var21, "_cis");
        if (var92 != null && var92 != 0) {
            // jump to target [offset 3]
        }
        Serializable var96 = e9.x(var92);
        boolean var97 = "referrer API v2".equals(var96);
        if (var97 == null || var97 == 0) {
            // jump to target [offset 139]
        }
        long var101 = var10.X.O();
        if (var10.X <= 0) {
            // jump to target [offset -230]
        }
        boolean var105 = "".isEmpty();
        if (var105 == null || var105 == 0) {
            // jump to target [offset 13]
        }
        var10.g();
        var10.X.r();
        var10.g();
        var10.X.q("");
        boolean var113 = "".isEmpty();
        if (var113 == null || var113 == 0) {
            // jump to target [offset 13]
        }
        var10.g();
        var10.X.t();
        var10.g();
        var10.X.s("");
        // ... (145 additional opcodes)
    }

    public final void n0(l9 p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        k.d(p0.q);
        z var5 = z.b(p0.H0);
        w1 var6 = this.b();
        var6.w0.c("Setting DMA consent for package", p0.q, var5);
        z2 var8 = this.c();
        var8.i();
        this.l0();
        Bundle var11 = this.p0(p0.q);
        z var12 = z.c(100, var11);
        i4 var13 = var12.a();
        Object var14 = this.L0.put(p0.q, var5);
        b9.T(this.Y);
        k.g(p0.q);
        k.g(var5);
        this.Y.i();
        this.Y.j();
        l4 var20 = this.Y.D(p0.q);
        if (var20 != l4.c) {
            // jump to target [offset 5]
        }
        this.Y.P(p0.q, l4.c);
        new ContentValues();
        new ContentValues().put("app_id", p0.q);
        new ContentValues().put("dma_consent_settings", var5.b);
        this.Y.H(new ContentValues());
        Bundle var29 = this.p0(p0.q);
        z var30 = z.c(100, var29);
        i4 var31 = var30.a();
        z2 var32 = this.c();
        var32.i();
        this.l0();
        if (var13 != i4.Z) {
            // jump to target [offset 6]
        }
        if (var31 != i4.n0) {
            // jump to target [offset 4]
        }
        if (var13 != i4.n0) {
            // jump to target [offset 5]
        }
        if (var31 != i4.Z) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        return;
        w1 var54 = this.b();
        var54.w0.b(p0.q, "Generated _dcu event for");
        new Bundle();
        b9.T(this.Y);
        long var58 = this.e();
        r var59 = this.Y.o0(var58, 0, p0.q, 0, 0, 0, 0);
        l var60 = this.e0();
        int var61 = var60.q(p0.q, a1.n0);
        if (0 >= 0) {
            // jump to target [offset 43]
        }
        new Bundle().putLong("_r", 1L, var61);
        b9.T(this.Y);
        long var67 = this.e();
        r var68 = this.Y.o0(var67, a1.n0, p0.q, 0, 0, 1, 0);
        w1 var69 = this.b();
        Long var70 = Long.valueOf(var68.f, a1.n0);
        var69.w0.c("_dcu realtime event count", p0.q, var70);
        this.S0.k(p0.q, "_dcu", new Bundle());
        return;
    }

    public final String o(l4 p0) {
        boolean var1 = p0.i(k4.Y);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 37]
        }
        j9 var5 = this.k0();
        SecureRandom var6 = var5.h0();
        var6.nextBytes(new byte[16]);
        new BigInteger(1, new byte[16]);
        array[idx] = new BigInteger(1, new byte[16]);
        String var10 = String.format(Locale.US, "%032x", new Object[1]);
        return var10;
        return 0;
    }

    public final z o0(String p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        Object var4 = this.L0.get(p0);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 33]
        }
        b9.T(this.Y);
        k.g(p0);
        this.Y.i();
        this.Y.j();
        String var12 = this.Y.G("select dma_consent_settings from consent_settings where app_id=? limit 1;", void);
        z var13 = z.b(var12);
        Object var14 = this.L0.put(p0, var13);
        return var13;
    }

    public final void p(ArrayList p0) {
        boolean var1 = p0.isEmpty();
        k.a(var1);
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 14]
        }
        w1 var6 = this.b();
        var6.o0.a("Set uploading progress before finishing the previous upload");
        return;
        new ArrayList(var6.o0);
        this.H0 = new ArrayList(var6.o0);
        return;
    }

    public final Bundle p0(String p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        b9.T(this.q);
        z3 var5 = this.q.D(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        new Bundle();
        l4 var11 = this.a(p0);
        new Bundle();
        Set var13 = var11.a.entrySet();
        Iterator var14 = var13.iterator();
        boolean var15 = var14.hasNext();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 39]
        }
        Object var19 = var14.next();
        Object var20 = var19.getValue();
        int var21 = var20.ordinal();
        if (var21 == 2) {
            // jump to target [offset 7]
        }
        if (var21 == 3) {
            // jump to target [offset 4]
        }
        if ("granted" == null || "granted" == 0) {
            // jump to target [offset -35]
        }
        Object var31 = var19.getKey();
        new Bundle().putString(var31.q, "granted");
        new Bundle().putAll(new Bundle());
        z var34 = this.o0(p0);
        new n(0);
        z var36 = this.q0(p0, var34, var11, new n(0));
        new Bundle();
        Set var38 = var36.e.entrySet();
        Iterator var39 = var38.iterator();
        boolean var40 = var39.hasNext();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 41]
        }
        Object var44 = var39.next();
        Object var45 = var44.getValue();
        int var46 = var45.ordinal();
        if (var46 == 2) {
            // jump to target [offset 8]
        }
        if (var46 == 3) {
            // jump to target [offset 4]
        }
        if ("granted" == null || "granted" == 0) {
            // jump to target [offset -31]
        }
        Object var56 = var44.getKey();
        new Bundle().putString(var56.q, "granted");
        if (var36.c == null || var36.c == 0) {
            // jump to target [offset 11]
        }
        String var61 = var36.c.toString();
        new Bundle().putString("is_dma_region", var61);
        if (var36.d == null || var36.d == 0) {
            // jump to target [offset 7]
        }
        new Bundle().putString("cps_display_str", var36.d);
        new Bundle().putAll(new Bundle());
        b9.T(this.Y);
        h9 var69 = this.Y.e0(p0, "_npa");
        if (var69 == null || var69 == 0) {
            // jump to target [offset 15]
        }
        Long var73 = Long.valueOf(1L, "_npa");
        boolean var74 = var69.e.equals(var73);
        new n(0);
        int var76 = this.D(var74, new n(0));
        if (1 == var76) {
            // jump to target [offset 3]
        }
        new Bundle().putString("ad_personalization", "granted");
        return new Bundle();
    }

    public final void q() {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        this.E0 = 1;
        Class var5 = this.u0.getClass();
        k7 var6 = this.u0.o();
        if (var6.n0 != null && var6.n0 != 0) {
            // jump to target [offset 18]
        }
        w1 var10 = this.b();
        var10.r0.a("Upload data called on the client side before use of service was decided");
        boolean var12 = var10.r0.booleanValue();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 15]
        }
        w1 var16 = this.b();
        var16.o0.a("Upload called in the client side when service should be used");
        if (r5 <= 0) {
            // jump to target [offset 7]
        }
        this.L();
        z2 var22 = this.c();
        var22.i();
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 15]
        }
        w1 var27 = this.b();
        var27.w0.a("Uploading requested multiple times");
        b9.T(this.X);
        boolean var30 = this.X.m();
        if (var30 != null && var30 != 0) {
            // jump to target [offset 18]
        }
        w1 var34 = this.b();
        var34.w0.a("Network not connected, ignoring upload request");
        this.L();
        c var37 = this.g();
        Class var38 = var37.getClass();
        long var39 = System.currentTimeMillis();
        l var40 = this.e0();
        int var41 = var40.q(0, a1.j0);
        l var42 = this.e0();
        Object var43 = a1.e.a(0);
        long var44 = var43.longValue();
        if (0 >= var41) {
            // jump to target [offset 11]
        }
        boolean var48 = this.G(var44, r9, 0);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 5]
        }
        fd.a();
        z2 var53 = this.c();
        var53.i();
        this.F();
        long var56 = this.r0.q0.a();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 23]
        }
        w1 var60 = this.b();
        long var61 = Math.abs(var56, 0);
        Long var62 = Long.valueOf(var61, 0);
        var60.v0.b(var62, "Uploading events. Elapsed time since last upload attempt (ms)");
        b9.T(this.Y);
        String var65 = this.Y.q();
        boolean var66 = TextUtils.isEmpty(var65);
        if (var66 != null && var66 != 0) {
            // jump to target [offset 74]
        }
        if (var66 != null && var66 != 0) {
            // jump to target [offset 63]
        }
        b9.T(this.Y);
        SQLiteDatabase var74 = this.Y.Z();
        Cursor var75 = var74.rawQuery("select rowid from raw_events order by rowid desc limit 1;", 0);
        boolean var76 = var75.moveToFirst();
        if (var76 != null && var76 != 0) {
            // jump to target [offset 6]
        }
        var75.close();
        long var81 = var75.getLong(0);
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b(var76, "Error querying raw events");
        if (var75 == null || var75 == 0) {
            // jump to target [offset 3]
        }
        this.J0 = var81;
        if (var75 == null || var75 == 0) {
            // jump to target [offset 5]
        }
        var75.close();
        throw var39;
        this.r(var39, "Network not connected, ignoring upload request", var65);
        this.J0 = var81;
        b9.T(this.Y);
        l var96 = this.e0();
        Object var97 = a1.e.a(var75);
        long var98 = var97.longValue();
        this.Y.i();
        this.Y.j();
        SQLiteDatabase var101 = this.Y.Z();
        String var102 = String.valueOf(var39, "Network not connected, ignoring upload request");
        Cursor var103 = var101.rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", var102);
        boolean var104 = var103.moveToFirst();
        if (var104 != null && var104 != 0) {
            // jump to target [offset 26]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.w0.a("No expired configs for apps with pending events");
        var103.close();
        String var111 = var103.getString(0);
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b(var103, "Error selecting expired configs");
        if (var103 == null || var103 == 0) {
            // jump to target [offset 3]
        }
        boolean var117 = TextUtils.isEmpty(var103);
        if (var117 != null && var117 != 0) {
            // jump to target [offset 16]
        }
        // ... (15 additional opcodes)
    }

    public final z q0(String p0, z p1, l4 p2, n p3) {
        b9.T(this.q);
        z3 var2 = this.q.D(p0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 29]
        }
        i4 var6 = p1.a();
        if (var6 != i4.Z) {
            // jump to target [offset 8]
        }
        p3.d(k4.Z, p1.a);
        p3.e(k4.Z, m.s0);
        new z(Boolean.FALSE, p1.a, Boolean.TRUE, "-");
        return new z(Boolean.FALSE, p1.a, Boolean.TRUE, "-");
        i4 var14 = Boolean.FALSE.a();
        if (var14 == i4.n0) {
            // jump to target [offset 126]
        }
        if (var14 != i4.Z) {
            // jump to target [offset 4]
        }
        if (var14 != i4.Y) {
            // jump to target [offset 16]
        }
        i4 var24 = this.q.m(new z(Boolean.FALSE, p1.a, Boolean.TRUE, "-"), k4.Z);
        if (var24 == i4.X) {
            // jump to target [offset 10]
        }
        p3.e(k4.Z, m.r0);
        this.q.i();
        this.q.o(new z(Boolean.FALSE, p1.a, Boolean.TRUE, "-"));
        z3 var31 = this.q.D(new z(Boolean.FALSE, p1.a, Boolean.TRUE, "-"));
        if (var31 != null && var31 != 0) {
            // jump to target [offset 3]
        }
        List var35 = var31.r();
        Iterator var36 = var35.iterator();
        boolean var37 = var36.hasNext();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 27]
        }
        Object var41 = var36.next();
        int var42 = var41.q();
        k4 var43 = u2.t(var42);
        if (k4.Z != var43) {
            // jump to target [offset -20]
        }
        int var47 = var41.r();
        k4 var48 = u2.t(var47);
        Object var49 = m.r0.a.get(k4.X);
        if (var49 != null && var49 != 0) {
            // jump to target [offset 3]
        }
        if (var49 == i4.n0) {
            // jump to target [offset 4]
        }
        if (var49 != i4.Z) {
            // jump to target [offset 4]
        }
        if (0 != k4.X) {
            // jump to target [offset 11]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        p3.e(k4.Z, m.Z);
        p3.e(k4.Z, m.Y);
        boolean var67 = this.q.C(new z(Boolean.FALSE, p1.a, Boolean.TRUE, "-"), k4.Z);
        if (1 == var67) {
            // jump to target [offset 4]
        }
        p3.d(k4.Z, var67.a);
        this.q.i();
        this.q.o(new z(Boolean.FALSE, p1.a, Boolean.TRUE, "-"));
        z3 var74 = this.q.D(new z(Boolean.FALSE, p1.a, Boolean.TRUE, "-"));
        if (var74 != null && var74 != 0) {
            // jump to target [offset 3]
        }
        boolean var78 = var74.t();
        if (var78 == null || var78 == 0) {
            // jump to target [offset 8]
        }
        boolean var82 = var74.u();
        if (var82 == null || var82 == 0) {
            // jump to target [offset 3]
        }
        b9.T(this.q);
        this.q.i();
        this.q.o(new z(Boolean.FALSE, p1.a, Boolean.TRUE, "-"));
        new TreeSet();
        z3 var90 = this.q.D(new z(Boolean.FALSE, p1.a, Boolean.TRUE, "-"));
        if (var90 != null && var90 != 0) {
            // jump to target [offset 3]
        }
        List var94 = var90.s();
        Iterator var95 = var94.iterator();
        boolean var96 = var95.hasNext();
        if (var96 == null || var96 == 0) {
            // jump to target [offset 16]
        }
        Object var100 = var95.next();
        String var101 = var100.q();
        boolean var102 = new TreeSet().add(var101);
        if (i4.n0 == i4.Z) {
            // jump to target [offset 29]
        }
        boolean var106 = new TreeSet().isEmpty();
        if (var106 == null || var106 == 0) {
            // jump to target [offset 3]
        }
        Boolean var110 = Boolean.valueOf(1);
        if (1 == null || 1 == 0) {
            // jump to target [offset 6]
        }
        String var114 = TextUtils.join("", new TreeSet());
        new z(Boolean.TRUE, var67.a, var110, var114);
        return new z(Boolean.TRUE, var67.a, var110, var114);
        Boolean var117 = Boolean.valueOf(1);
        new z(Boolean.FALSE, var67.a, var117, "-");
        return new z(Boolean.FALSE, var67.a, var117, "-");
    }

    public final void r(long p0, String p1) {
        l var1 = this.e0();
        int var2 = var1.q(p1, a1.h);
        l var3 = this.e0();
        int var4 = var3.q(p1, a1.i);
        int var5 = Math.max(0, var4);
        v var6 = this.g0();
        var6.i();
        var6.j();
        if (var2 <= 0) {
            // jump to target [offset 4]
        }
        k.a(0);
        if (var5 <= 0) {
            // jump to target [offset 4]
        }
        k.a(0);
        k.d(p1);
        SQLiteDatabase var18 = var6.Z();
        String var19 = String.valueOf(var2);
        Cursor var20 = var18.query("queue", var18, "app_id=?", var18, 0, 0, "rowid", var19);
        boolean var21 = var20.moveToFirst();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 18]
        }
        var20.close();
        new ArrayList();
        long var27 = var20.getLong(0);
        byte[] var28 = var20.getBlob(1);
        e9 var29 = var6.X.j0();
        new ByteArrayInputStream(var28);
        new GZIPInputStream(new ByteArrayInputStream(var28));
        new ByteArrayOutputStream();
        int var33 = new GZIPInputStream(new ByteArrayInputStream(var28)).read(new byte[1024]);
        if (var33 > 0) {
            // jump to target [offset 258]
        }
        new GZIPInputStream(new ByteArrayInputStream(var28)).close();
        new ByteArrayInputStream(var28).close();
        byte[] var39 = new ByteArrayOutputStream().toByteArray();
        boolean var40 = new ArrayList().isEmpty();
        if (var40 != null && var40 != 0) {
            // jump to target [offset 8]
        }
        if (var40 <= var5) {
            // jump to target [offset 4]
        }
        t5 var47 = u5.V();
        c9 var48 = e9.Q(var47, var39);
        boolean var49 = new ArrayList().isEmpty();
        if (var49 != null && var49 != 0) {
            // jump to target [offset 156]
        }
        Object var53 = new ArrayList().get(0);
        g9 var54 = var48.i();
        String var55 = var53.first.v0();
        String var56 = var54.v0();
        boolean var57 = var55.equals(var56);
        if (var57 == null || var57 == 0) {
            // jump to target [offset 262]
        }
        String var61 = var53.first.C0();
        String var62 = var54.C0();
        boolean var63 = var61.equals(var62);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 248]
        }
        boolean var67 = var53.first.E0();
        boolean var68 = var54.E0();
        if (var67 != var68) {
            // jump to target [offset 238]
        }
        String var72 = var53.first.G0();
        String var73 = var54.G0();
        boolean var74 = var72.equals(var73);
        if (var74 == null || var74 == 0) {
            // jump to target [offset 224]
        }
        m9 var78 = var53.first.V1();
        Iterator var79 = var78.iterator();
        boolean var80 = var79.hasNext();
        if (var80 == null || var80 == 0) {
            // jump to target [offset 28]
        }
        Object var84 = var79.next();
        String var85 = var84.s();
        boolean var86 = "_npa".equals(var85);
        if (var86 == null || var86 == 0) {
            // jump to target [offset 7]
        }
        long var90 = var84.w();
        m9 var91 = var54.V1();
        Iterator var92 = var91.iterator();
        boolean var93 = var92.hasNext();
        if (var93 == null || var93 == 0) {
            // jump to target [offset 23]
        }
        Object var97 = var92.next();
        String var98 = var97.s();
        boolean var99 = "_npa".equals(var98);
        if (var99 == null || var99 == 0) {
            // jump to target [offset -20]
        }
        long var103 = var97.w();
        if (var92 != null && var92 != 0) {
            // jump to target [offset 139]
        }
        boolean var107 = var20.isNull(2);
        if (var107 != null && var107 != 0) {
            // jump to target [offset 16]
        }
        int var111 = var20.getInt(2);
        var48.g();
        var48.X.U0(var111);
        g9 var114 = var48.i();
        Long var115 = Long.valueOf(var27, var18);
        Pair var116 = Pair.create(var114, var115);
        boolean var117 = new ArrayList().add(var116);
        w1 var118 = var6.q.b();
        v1 var119 = w1.m(p1);
        var118.o0.c("Failed to merge queued bundle. appId", var119, var116);
        // ... (1159 additional opcodes)
    }

    public final boolean s(String p0, String p1) {
        b9.T(this.Y);
        d2 var2 = this.Y.m0(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 21]
        }
        j9 var6 = this.k0();
        String var7 = var2.C();
        boolean var8 = var6.K(p0, var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        Object var12 = this.N0.remove(p1);
        return 1;
        Object var14 = this.N0.get(p1);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        c var18 = var14.a.g();
        Class var19 = var18.getClass();
        long var20 = System.currentTimeMillis();
        if (var6 < 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final void t(String p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        this.E0 = 1;
        Class var5 = this.u0.getClass();
        k7 var6 = this.u0.o();
        if (var6.n0 != null && var6.n0 != 0) {
            // jump to target [offset 18]
        }
        w1 var10 = this.b();
        var10.r0.a("Upload data called on the client side before use of service was decided");
        boolean var12 = var6.n0.booleanValue();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 15]
        }
        w1 var16 = this.b();
        var16.o0.a("Upload called in the client side when service should be used");
        if (r6 <= 0) {
            // jump to target [offset 7]
        }
        this.L();
        b9.T(this.X);
        boolean var23 = this.X.m();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 18]
        }
        w1 var27 = this.b();
        var27.w0.a("Network not connected, ignoring upload request");
        this.L();
        b9.T(this.Y);
        boolean var31 = this.Y.o(var27.w0);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 15]
        }
        w1 var35 = this.b();
        var35.w0.b(var27.w0, "[sgtm] Upload queue has no batches for appId");
        b9.T(this.Y);
        k.d(var27.w0);
        this.Y.i();
        this.Y.j();
        array[idx] = i6.Y;
        j8 var42 = j8.k(new i6[var35.w0]);
        List var43 = this.Y.n(var27.w0, var42, var35.w0);
        boolean var44 = var43.isEmpty();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 4]
        }
        Object var48 = 0.get(0);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 89]
        }
        w1 var52 = this.b();
        var52.w0.d("[sgtm] Uploading data from upload queue. appId, type, url", var27.w0, var48.e, var48.c);
        byte[] var54 = var48.b.e();
        w1 var55 = this.b();
        String var56 = var55.o();
        boolean var57 = Log.isLoggable(var56, 2);
        if (var57 == null || var57 == 0) {
            // jump to target [offset 27]
        }
        b9.T(this.p0);
        String var62 = this.p0.G(var48.b);
        w1 var63 = this.b();
        Integer var64 = Integer.valueOf(var54);
        var63.w0.d("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", var27.w0, var64, var62);
        new o8(var48.c, var48.d, var48.e, 0);
        this.D0 = var35.w0;
        b9.T(this.X);
        new s8(this, var27.w0, var48);
        this.X.n(var27.w0, new o8(var48.c, var48.d, var48.e, 0), var48.b, new s8(this, var27.w0, var48));
        this.E0 = 0;
        this.M();
        return;
        this.E0 = 0;
        this.M();
        throw var27.w0;
    }

    public final void u(String p0, boolean p1, Long p2, Long p3) {
        b9.T(this.Y);
        d2 var2 = this.Y.m0(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 86]
        }
        d3.m(var2.a.p0);
        var2.a.p0.i();
        if (var2.y == p1) {
            // jump to target [offset 4]
        }
        var2.Q = var2.Q;
        var2.y = p1;
        d3.m(var2.a.p0);
        var2.a.p0.i();
        boolean var15 = Objects.equals(var2.z, p2);
        var2.Q = var2.Q;
        var2.z = p2;
        d3.m(var2.a.p0);
        var2.a.p0.i();
        boolean var20 = Objects.equals(var2.A, p3);
        var2.Q = var2.Q;
        var2.A = p3;
        boolean var23 = var2.o();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 10]
        }
        b9.T(this.Y);
        this.Y.n0(var2, 0);
        return;
    }

    public final void v(t5 p0, String p1) {
        b9.T(this.q);
        this.q.i();
        this.q.o(p1);
        Object var4 = this.q.n0.get(p1);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        p0.g();
        p0.X.b1(var4);
        b9.T(this.q);
        this.q.i();
        this.q.o(p1);
        Object var13 = this.q.n0.get(p1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 41]
        }
        Object var17 = this.q.n0.get(p1);
        boolean var18 = var17.contains("device_model");
        if (var18 != null && var18 != 0) {
            // jump to target [offset 17]
        }
        Object var22 = this.q.n0.get(p1);
        boolean var23 = var22.contains("device_info");
        if (var23 != null && var23 != 0) {
            // jump to target [offset 3]
        }
        p0.g();
        p0.X.r1();
        b9.T(this.q);
        boolean var30 = this.q.A(p1);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 39]
        }
        String var34 = p0.X.j2();
        boolean var35 = TextUtils.isEmpty(var34);
        if (var35 != null && var35 != 0) {
            // jump to target [offset 25]
        }
        int var39 = var34.indexOf(".");
        if (var39 == -1) {
            // jump to target [offset 17]
        }
        String var43 = var34.substring(0, var39);
        p0.g();
        p0.X.p0(var43);
        b9.T(this.q);
        this.q.i();
        this.q.o(p1);
        Object var49 = this.q.n0.get(p1);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 34]
        }
        Object var53 = this.q.n0.get(p1);
        boolean var54 = var53.contains("user_id");
        if (var54 == null || var54 == 0) {
            // jump to target [offset 20]
        }
        int var58 = e9.R(p0, "_id");
        if (var58 == -1) {
            // jump to target [offset 12]
        }
        p0.g();
        p0.X.f0(var58);
        b9.T(this.q);
        this.q.i();
        this.q.o(p1);
        Object var67 = this.q.n0.get(p1);
        if (var67 == null || var67 == 0) {
            // jump to target [offset 26]
        }
        Object var71 = this.q.n0.get(p1);
        boolean var72 = var71.contains("google_signals");
        if (var72 == null || var72 == 0) {
            // jump to target [offset 12]
        }
        p0.g();
        p0.X.T0();
        b9.T(this.q);
        boolean var79 = this.q.B(p1);
        if (var79 == null || var79 == 0) {
            // jump to target [offset 90]
        }
        p0.g();
        p0.X.E1();
        l4 var85 = this.a(p1);
        boolean var86 = var85.i(k4.Y);
        if (var86 == null || var86 == 0) {
            // jump to target [offset 68]
        }
        Object var90 = this.M0.get(p1);
        if (var90 == null || var90 == 0) {
            // jump to target [offset 30]
        }
        l var94 = this.e0();
        long var95 = var94.p(p1, a1.l0);
        c var96 = this.g();
        Class var97 = var96.getClass();
        long var98 = SystemClock.elapsedRealtime();
        if (r8 >= 0) {
            // jump to target [offset 18]
        }
        j9 var102 = this.k0();
        String var103 = var102.c0();
        new z8(this, var103);
        Object var105 = this.M0.put(p1, new z8(this, var103));
        p0.g();
        p0.X.c1(new z8(this, var103).a);
        b9.T(this.q);
        this.q.i();
        this.q.o(p1);
        Object var111 = this.q.n0.get(p1);
        if (var111 == null || var111 == 0) {
            // jump to target [offset 26]
        }
        Object var115 = this.q.n0.get(p1);
        boolean var116 = var115.contains("enhanced_user_id");
        if (var116 == null || var116 == 0) {
            // jump to target [offset 12]
        }
        p0.g();
        // ... (4 additional opcodes)
    }

    public final void w(String p0, m5 p1, Bundle p2, String p3) {
        List var1 = Arrays.asList(tmp);
        List var2 = DesugarCollections.unmodifiableList(var1);
        String var3 = p1.X.r();
        boolean var4 = j9.I(var3);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 32]
        }
        boolean var8 = j9.I(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        l var12 = this.e0();
        Class var13 = var12.getClass();
        int var14 = var12.q(p3, a1.i0);
        int var15 = Math.min(var14, 500);
        int var16 = Math.max(var15, 100);
        l var17 = this.e0();
        Class var18 = var17.getClass();
        int var19 = var17.q(p3, a1.i0);
        int var20 = Math.min(var19, 500);
        int var21 = Math.max(var20, 100);
        int var22 = Math.max(var21, 256);
        String var23 = p1.X.t();
        String var24 = p1.X.t();
        int var25 = var24.length();
        int var26 = var23.codePointCount(0, var25);
        j9 var27 = this.k0();
        String var28 = p1.X.r();
        l var29 = this.e0();
        String var30 = j9.n(var28, 40, 1);
        if (40 <= 0) {
            // jump to target [offset 131]
        }
        String var34 = p1.X.r();
        boolean var35 = var2.contains(var34);
        if (var35 != null && var35 != 0) {
            // jump to target [offset 117]
        }
        String var39 = p1.X.r();
        boolean var40 = "_ev".equals(var39);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 44]
        }
        j9 var44 = this.k0();
        String var45 = p1.X.t();
        l var46 = this.e0();
        Class var47 = var46.getClass();
        int var48 = var46.q(p3, a1.i0);
        int var49 = Math.min(var48, 500);
        int var50 = Math.max(var49, 100);
        int var51 = Math.max(var50, 256);
        String var52 = j9.n(var45, var51, 1);
        p2.putString("_ev", var52);
        return;
        w1 var55 = this.b();
        Long var56 = Long.valueOf(var25, 0);
        var55.t0.c("Param value is too long; discarded. Name, value length", var52, var56);
        long var58 = p2.getLong("_err");
        if (500 != null && 500 != 0) {
            // jump to target [offset 21]
        }
        p2.putLong("_err", 4L, "Param value is too long; discarded. Name, value length");
        String var63 = p2.getString("_ev");
        if (var63 != null && var63 != 0) {
            // jump to target [offset 10]
        }
        p2.putString("_ev", var52);
        p2.putLong("_el", var25, 0);
        String var69 = var51.X.r();
        p2.remove(var69);
        return;
    }

    public final void x(boolean p0, int p1, Throwable p2, byte[] p3, String p4, List p5) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        if (p3 != null && p3 != 0) {
            // jump to target [offset 8]
        }
        k.g(this.H0);
        this.H0 = 0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 107]
        }
        if (p1 == 200) {
            // jump to target [offset 8]
        }
        if (p1 != 204) {
            // jump to target [offset 6]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 95]
        }
        new String(p3, StandardCharsets.UTF_8);
        int var22 = new String(p3, StandardCharsets.UTF_8).length();
        int var23 = Math.min(32, var22);
        String var24 = new String(p3, StandardCharsets.UTF_8).substring(0, var23);
        w1 var25 = this.b();
        Integer var26 = Integer.valueOf(204);
        var25.t0.d("Network upload failed. Will retry later. code, error", var26, p2, var24);
        c var28 = this.g();
        Class var29 = var28.getClass();
        long var30 = System.currentTimeMillis();
        this.r0.r0.b(var30, var25.t0);
        if (204 == 503) {
            // jump to target [offset 6]
        }
        if (204 != 429) {
            // jump to target [offset 20]
        }
        c var38 = this.g();
        Class var39 = var38.getClass();
        long var40 = System.currentTimeMillis();
        this.r0.p0.b(var40, var30);
        b9.T(this.Y);
        this.Y.t(this.H0);
        this.L();
        w1 var45 = this.b();
        Integer var46 = Integer.valueOf(this.Y);
        Boolean var47 = Boolean.valueOf(p0);
        var45.w0.c("Network upload successful with code, uploadAttempted", var46, var47);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 24]
        }
        c var52 = this.g();
        Class var53 = var52.getClass();
        long var54 = System.currentTimeMillis();
        this.r0.q0.b(var54, var47);
        this.r0.r0.b(0L, r14);
        this.L();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 19]
        }
        w1 var61 = this.b();
        Integer var62 = Integer.valueOf(var30);
        var61.w0.c("Successful upload. Got network response. code, size", var46, var62);
        w1 var64 = this.b();
        var64.w0.a("Purged empty bundles");
        b9.T(this.Y);
        this.Y.W();
        new HashMap();
        Iterator var69 = p5.iterator();
        boolean var70 = var69.hasNext();
        if (var70 == null || var70 == 0) {
            // jump to target [offset 86]
        }
        Object var74 = var69.next();
        if (var74.second.c == i6.n0) {
            // jump to target [offset -28]
        }
        b9.T(this.Y);
        if (var74.second.b != null && var74.second.b != 0) {
            // jump to target [offset 4]
        }
        long var82 = this.Y.m(p4, var74.first, var74.second.a, Collections.EMPTY_MAP, var74.second.c, 0);
        if (var74.second.c != i6.o0) {
            // jump to target [offset 27]
        }
        if (i6.o0 == null || i6.o0 == 0) {
            // jump to target [offset 23]
        }
        String var89 = var74.first.u();
        boolean var90 = var89.isEmpty();
        if (var90 != null && var90 != 0) {
            // jump to target [offset 13]
        }
        String var94 = var74.first.u();
        Long var95 = Long.valueOf(var82, Collections.EMPTY_MAP);
        Object var96 = new HashMap().put(var94, var95);
        Iterator var97 = p5.iterator();
        boolean var98 = var97.hasNext();
        if (var98 == null || var98 == 0) {
            // jump to target [offset 64]
        }
        Object var102 = var97.next();
        if (var102.second.c != var82) {
            // jump to target [offset 42]
        }
        String var106 = var102.first.u();
        Object var107 = new HashMap().get(var106);
        b9.T(this.Y);
        if (var102.second.b != null && var102.second.b != 0) {
            // jump to target [offset 4]
        }
        long var112 = this.Y.m(p4, var102.first, var102.second.a, Collections.EMPTY_MAP, var102.second.c, var107);
        b9.T(this.Y);
        array[idx] = var82;
        j8 var115 = j8.k(new i6[1]);
        List var116 = this.Y.n(p4, var115, 1);
        boolean var117 = var116.isEmpty();
        if (var117 != null && var117 != 0) {
            // jump to target [offset 53]
        }
        // ... (110 additional opcodes)
    }

    public final void y(d2 p0) {
        z2 var1 = this.c();
        var1.i();
        String var3 = p0.G();
        boolean var4 = TextUtils.isEmpty(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 19]
        }
        String var8 = p0.D();
        k.g(var8);
        this.z(var8, 204, 0, 0, 0);
        return;
        String var12 = p0.D();
        k.g(var12);
        w1 var14 = this.b();
        var14.w0.b(var12, "Fetching remote configuration");
        b9.T(this.q);
        f4 var17 = this.q.u(var12);
        b9.T(this.q);
        this.q.i();
        Object var20 = this.q.v0.get(var12);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 55]
        }
        boolean var24 = TextUtils.isEmpty(var20);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 13]
        }
        new a();
        Object var29 = new a().put("If-Modified-Since", var20);
        b9.T(this.q);
        this.q.i();
        Object var32 = this.q.w0.get(var12);
        boolean var33 = TextUtils.isEmpty(var32);
        if (var33 != null && var33 != 0) {
            // jump to target [offset 15]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        new a();
        Object var41 = new a().put("If-None-Match", var32);
        this.C0 = 1;
        b9.T(this.X);
        new p2(this);
        this.X.i();
        this.X.j();
        new Uri$Builder();
        String var48 = p0.G();
        Object var49 = a1.f.a(0);
        Uri$Builder var50 = new Uri$Builder().scheme(var49);
        Object var51 = a1.g.a(0);
        Uri$Builder var52 = var50.encodedAuthority(var51);
        String var53 = String.valueOf(var48);
        String var54 = "config/app/".concat(var53);
        Uri$Builder var55 = var52.path(var54);
        Uri$Builder var56 = var55.appendQueryParameter("platform", "android");
        this.X.X.s0.q.Z.n();
        String var58 = String.valueOf(130000L, "android");
        Uri$Builder var59 = var56.appendQueryParameter("gmp_version", var58);
        Uri$Builder var60 = var59.appendQueryParameter("runtime_version", "0");
        Uri var61 = new Uri$Builder().build();
        String var62 = var61.toString();
        new URI(var62);
        URL var64 = new URI(var62).toURL();
        d3.m(this.X.q.p0);
        String var66 = p0.D();
        new a2(this.X, var66, var64, 0, 0, new p2(this));
        this.X.q.p0.u(new a2(this.X, var66, var64, 0, 0, new p2(this)));
        return;
        d3.m(this.X.q.o0);
        String var71 = p0.D();
        v1 var72 = w1.m(var71);
        this.X.q.o0.o0.c("Failed to parse config URL. Not fetching. appId", var72, var62);
        return;
    }

    public final void z(String p0, int p1, Throwable p2, byte[] p3, Map p4) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        k.d(p0);
        if (p3 != null && p3 != 0) {
            // jump to target [offset 8]
        }
        w1 var8 = this.b();
        Integer var9 = Integer.valueOf(r4);
        var8.w0.b(var9, "onConfigFetched. Response size");
        b9.T(this.Y);
        this.Y.W();
        b9.T(this.Y);
        d2 var14 = this.Y.m0(p0);
        if (p1 == 200) {
            // jump to target [offset 13]
        }
        if (p1 == 204) {
            // jump to target [offset 9]
        }
        if (p1 != 304) {
            // jump to target [offset 5]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset -2]
        }
        if (var14 != null && var14 != 0) {
            // jump to target [offset 22]
        }
        w1 var30 = this.b();
        v1 var31 = w1.m(p0);
        var30.r0.b(var31, "App does not exist in onConfigFetched. appId");
        if (1 != null && 1 != 0) {
            // jump to target [offset 102]
        }
        if (var30.r0 != 404) {
            // jump to target [offset 3]
        }
        c var39 = this.g();
        Class var40 = var39.getClass();
        long var41 = System.currentTimeMillis();
        var14.g(var41, p4);
        b9.T(this.Y);
        this.Y.n0(var14, 0);
        w1 var45 = this.b();
        Integer var46 = Integer.valueOf(var30.r0);
        var45.w0.c("Fetching config failed. code, error", var46, "App does not exist in onConfigFetched. appId");
        b9.T(this.q);
        this.q.i();
        Object var50 = this.q.v0.put(var31, 0);
        c var51 = this.g();
        Class var52 = var51.getClass();
        long var53 = System.currentTimeMillis();
        this.r0.r0.b(var53, var45.w0);
        if (var30.r0 == 503) {
            // jump to target [offset 6]
        }
        if (var30.r0 != 429) {
            // jump to target [offset 20]
        }
        c var61 = this.g();
        Class var62 = var61.getClass();
        long var63 = System.currentTimeMillis();
        this.r0.p0.b(var63, var53);
        this.L();
        String var66 = b9.K("Last-Modified", "Fetching config failed. code, error");
        String var67 = b9.K("ETag", "Fetching config failed. code, error");
        if (var63 == 404) {
            // jump to target [offset 12]
        }
        if (var63 != 304) {
            // jump to target [offset 3]
        }
        b9.T(this.q);
        this.q.w(this.r0.p0, var66, var67, var45.w0);
        b9.T(this.q);
        f4 var77 = this.q.u(this.r0.p0);
        if (var77 != null && var77 != 0) {
            // jump to target [offset 8]
        }
        b9.T(this.q);
        this.q.w(this.r0.p0, 0, 0, 0);
        c var83 = this.g();
        Class var84 = var83.getClass();
        long var85 = System.currentTimeMillis();
        var14.f(var85, var45.w0);
        b9.T(this.Y);
        this.Y.n0(var14, 0);
        if (var63 != 404) {
            // jump to target [offset 14]
        }
        w1 var92 = this.b();
        var92.t0.b(this.r0.p0, "Config not found. Using empty config. appId");
        w1 var94 = this.b();
        Integer var95 = Integer.valueOf(var92.t0);
        var94.w0.c("Successfully fetched config. Got network response. code, size", var95, var9);
        b9.T(var46);
        boolean var98 = var46.m();
        if (var98 == null || var98 == 0) {
            // jump to target [offset 12]
        }
        boolean var102 = this.J();
        if (var102 == null || var102 == 0) {
            // jump to target [offset 6]
        }
        this.q();
        b9.T(var46);
        boolean var108 = var46.m();
        if (var108 == null || var108 == 0) {
            // jump to target [offset 25]
        }
        b9.T(this.Y);
        String var113 = var14.D();
        boolean var114 = this.Y.o(var113);
        if (var114 == null || var114 == 0) {
            // jump to target [offset 10]
        }
        String var118 = var14.D();
        this.t(var118);
        this.L();
        // ... (16 additional opcodes)
    }
}
