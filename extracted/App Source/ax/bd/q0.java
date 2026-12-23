// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.q0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import android.os.Bundle;
import ax.qp.b;
import com.google.android.gms.measurement.AppMeasurementReceiver;

public final class q0 implements l0 {

    public static final q0 X;
    public static final q0 Y;
    public static final q0 Z;
    public static final q0 n0;
    public static final q0 o0;
    public static final q0 p0;
    public final byte q;

    static {
        q0 var1 = new q0(0);
        q0.X = var1;
        q0 var3 = new q0(1);
        q0.Y = var3;
        q0 var5 = new q0(2);
        q0.Z = var5;
        q0 var7 = new q0(3);
        q0.n0 = var7;
        q0 var9 = new q0(4);
        q0.o0 = var9;
        q0 var11 = new q0(5);
        q0.p0 = var11;
        return;
    }

    public q0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public q0(AppMeasurementReceiver p0) {
        this.q = 6;
        super();
        return;
    }

    public static void b(Throwable p0, Throwable p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        if (p0 == p1) {
            // jump to target [offset 7]
        }
        b.a.a(p0, p1);
        return;
    }

    public static boolean c(Bundle p0, Bundle p1) {
        if (p0 != p1) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 16]
        }
        int var8 = p1.getInt("android.media.browse.extra.PAGE", -1);
        if (var8 != -1) {
            // jump to target [offset 9]
        }
        int var12 = p1.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (var12 != -1) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 16]
        }
        int var21 = var12.getInt("android.media.browse.extra.PAGE", -1);
        if (var21 != -1) {
            // jump to target [offset 9]
        }
        int var25 = var12.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (var25 != -1) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        int var31 = var25.getInt("android.media.browse.extra.PAGE", -1);
        int var32 = var21.getInt("android.media.browse.extra.PAGE", -1);
        if (var31 != var32) {
            // jump to target [offset 13]
        }
        int var36 = var25.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        int var37 = var21.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (var36 != var37) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static int d(Context p0, String p1) {
        int var1 = Process.myPid();
        int var2 = Process.myUid();
        String var3 = p0.getPackageName();
        int var4 = p0.checkPermission(p1, var1, var2);
        if (var4 != -1) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 7]
        }
        String var11 = g.d(p1);
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        if (var3 != null && var3 != 0) {
            // jump to target [offset 20]
        }
        PackageManager var18 = p0.getPackageManager();
        String[] var19 = var18.getPackagesForUid(var2);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 9]
        }
        if (r6 > 0) {
            // jump to target [offset 3]
        }
        return -1;
        int var27 = Process.myUid();
        String var28 = p0.getPackageName();
        if (var27 != var2) {
            // jump to target [offset 49]
        }
        boolean var32 = Objects.equals(var28, var19[0]);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 43]
        }
        if (Build$VERSION.SDK_INT < 29) {
            // jump to target [offset 26]
        }
        AppOpsManager var39 = h.c(p0);
        int var40 = Binder.getCallingUid();
        int var41 = h.a(var39, 0, var40, var19[0]);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 3]
        }
        String var45 = h.b(p0);
        int var46 = h.a(var39, 0, var2, var45);
        if (var39 < 23) {
            // jump to target [offset 25]
        }
        Object var50 = g.a(var45, AppOpsManager.class);
        int var51 = g.c(var50, 0, var46);
        if (var39 < 23) {
            // jump to target [offset 12]
        }
        Object var55 = g.a(var50, AppOpsManager.class);
        int var56 = g.c(var55, 0, var46);
        if (var56 != null && var56 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return -2;
    }

    public static float e(float p0, float p1, float p2, float p3) {
        double var1 = Math.hypot(p0, p1, p2, p3);
        return var1;
    }

    public static final b f(Enum[] p0) {
        Class var1 = p0.getClass();
        b var2 = new b(p0);
        return var2;
    }

    public static final int g(int p0, int p1, int p2) {
        if (p2 <= 0) {
            // jump to target [offset 24]
        }
        if (p0 < p1) {
            // jump to target [offset 3]
        }
        if (r0 < 0) {
            // jump to target [offset 3]
        }
        if (p0 < 0) {
            // jump to target [offset 3]
        }
        if (r0 < 0) {
            // jump to target [offset 3]
        }
        return p1;
        if (p2 >= 0) {
            // jump to target [offset 25]
        }
        if (p0 > p1) {
            // jump to target [offset 3]
        }
        return p1;
        if (p0 < 0) {
            // jump to target [offset 3]
        }
        if (r0 < 0) {
            // jump to target [offset 3]
        }
        if (p0 < 0) {
            // jump to target [offset 3]
        }
        return p0;
        g.l("Step is zero.");
        return 0;
    }

    public static float h(float p0, float p1, float p2) {
        return p2;
    }

    public Object a() {
        rb var1 = qb.X.a();
        long var2 = var1.a();
        Long var3 = Long.valueOf(var2, r1);
        return var3;
        rb var5 = qb.X.a();
        long var6 = var5.s0();
        Long var7 = Long.valueOf(var6, r1);
        return var7;
        rb var9 = qb.X.a();
        long var10 = var9.u();
        Integer var11 = Integer.valueOf(r1);
        return var11;
        rb var13 = qb.X.a();
        long var14 = var13.V();
        Long var15 = Long.valueOf(var14, r1);
        return var15;
        rb var17 = qb.X.a();
        long var18 = var17.Y();
        Long var19 = Long.valueOf(var18, r1);
        return var19;
        rb var21 = qb.X.a();
        long var22 = var21.M();
        Integer var23 = Integer.valueOf(r1);
        return var23;
    }
}
