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
        q0 var2 = new q0(1);
        q0.Y = var2;
        q0 var3 = new q0(2);
        q0.Z = var3;
        q0 var4 = new q0(3);
        q0.n0 = var4;
        q0 var5 = new q0(4);
        q0.o0 = var5;
        q0 var6 = new q0(5);
        q0.p0 = var6;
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
        if (p0 != p1) {
            b.a.a(p0, p1);
        }
        return;
    }

    public static boolean c(Bundle p0, Bundle p1) {
        if (p0 == p1) {
            return true;
        }
        if (p0 == null) {
            int var1 = p1.getInt("android.media.browse.extra.PAGE", -1);
            if (var1 == -1) {
                int var2 = p1.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                if (var2 == -1) {
                    return true;
                }
            }
            return false;
        }
        if (p1 == null) {
            int var3 = p0.getInt("android.media.browse.extra.PAGE", -1);
            if (var3 == -1) {
                int var4 = p0.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                if (var4 == -1) {
                    return true;
                }
            }
            return false;
        }
        int var5 = p0.getInt("android.media.browse.extra.PAGE", -1);
        int var6 = p1.getInt("android.media.browse.extra.PAGE", -1);
        if (var5 == var6) {
            int var7 = p0.getInt("android.media.browse.extra.PAGE_SIZE", -1);
            int var8 = p1.getInt("android.media.browse.extra.PAGE_SIZE", -1);
            if (var7 == var8) {
                return true;
            }
        }
        return false;
    }

    public static int d(Context p0, String p1) {
        int var1 = Process.myPid();
        int var2 = Process.myUid();
        String var3 = p0.getPackageName();
        int var4 = p0.checkPermission(p1, var1, var2);
        if (var4 == -1) {
        } else {
            if (Build$VERSION.SDK_INT >= 23) {
                String var5 = g.d(p1);
            } else {
            }
            if (0 == 0) {
            } else {
                if (var3 == null) {
                    PackageManager var6 = p0.getPackageManager();
                    String[] var7 = var6.getPackagesForUid(var2);
                    if (var7 != null) {
                        if (var7.length <= 0) {
                        } else {
                        }
                    }
                    return -1;
                }
                int var8 = Process.myUid();
                String var9 = p0.getPackageName();
                if (var8 == var2) {
                    boolean var10 = Objects.equals(var9, var3);
                    if (var10) {
                        if (Build$VERSION.SDK_INT >= 29) {
                            AppOpsManager var11 = h.c(p0);
                            int var12 = Binder.getCallingUid();
                            int var13 = h.a(var11, null, var12, var3);
                            if (var13 != 0) {
                            } else {
                                String var14 = h.b(p0);
                                int var15 = h.a(var11, null, var2, var14);
                                if (Build$VERSION.SDK_INT < 23) { break; }
                                Object var16 = g.a(p0, AppOpsManager.class);
                                int var17 = g.c(var16, null, var3);
                                if (Build$VERSION.SDK_INT < 23) { break; }
                                Object var18 = g.a(p0, AppOpsManager.class);
                                int var19 = g.c(var18, null, var3);
                            }
                        }
                    }
                }
                if (var19 != 0) { break; }
            }
        }
        return 0;
        return -2;
    }

    public static float e(float p0, float p1, float p2, float p3) {
        double var1 = Math.hypot(p0, p1, (p2 - p0), (p3 - p1));
        return var1;
    }

    public static final b f(Enum[] p0) {
        Class var1 = p0.getClass();
        b var2 = new b(p0);
        return var2;
    }

    public static final int g(int p0, int p1, int p2) {
        if (p2 > 0) {
            if (p0 >= p1) {
            } else {
                if ((p1 % p2) >= 0) {
                } else {
                }
                if ((p0 % p2) >= 0) {
                } else {
                }
                if (((((p1 % p2) + p2) - ((p0 % p2) + p2)) % p2) >= 0) {
                } else {
                }
                return (p1 - (((((p1 % p2) + p2) - ((p0 % p2) + p2)) % p2) + p2));
                if (p2 >= 0) { break; }
                if (p0 > p1) { break; }
            }
        }
        return p1;
        if ((p0 % (-p2)) >= 0) {
        } else {
        }
        if ((p1 % (-p2)) >= 0) {
        } else {
        }
        if (((((p0 % (-p2)) + (-p2)) - ((p1 % (-p2)) + (-p2))) % (-p2)) >= 0) {
        } else {
        }
        return ((((((p0 % (-p2)) + (-p2)) - ((p1 % (-p2)) + (-p2))) % (-p2)) + (-p2)) + p1);
        g.l("Step is zero.");
        return 0;
    }

    public static float h(float p0, float p1, float p2) {
        return ((p2 * p1) + ((1065353216 - p2) * p0));
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        rb var1 = qb.X.a();
        long var2 = var1.a();
        Long var3 = Long.valueOf(var2, r1);
        return var3;
        rb var4 = qb.X.a();
        long var5 = var4.s0();
        Long var6 = Long.valueOf(var5, r1);
        return var6;
        rb var7 = qb.X.a();
        long var8 = var7.u();
        Integer var9 = Integer.valueOf(r1);
        return var9;
        rb var10 = qb.X.a();
        long var11 = var10.V();
        Long var12 = Long.valueOf(var11, r1);
        return var12;
        rb var13 = qb.X.a();
        long var14 = var13.Y();
        Long var15 = Long.valueOf(var14, r1);
        return var15;
        rb var16 = qb.X.a();
        long var17 = var16.M();
        Integer var18 = Integer.valueOf(r1);
        return var18;
    }
}
