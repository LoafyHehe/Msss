// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.k0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import ax.wc.q0;

public final class k0 implements l0, q0 {

    public static final k0 X;
    public static final k0 Y;
    public static final k0 Z;
    public static final k0 n0;
    public static final k0 o0;
    public static final k0 p0;
    public static final k0 q0;
    public static final k0 r0;
    public final byte q;

    static {
        new k0(0);
        k0.X = new k0(0);
        new k0(1);
        k0.Y = new k0(1);
        new k0(2);
        k0.Z = new k0(2);
        new k0(3);
        k0.n0 = new k0(3);
        new k0(4);
        k0.o0 = new k0(4);
        new k0(5);
        k0.p0 = new k0(5);
        new k0(6);
        k0.q0 = new k0(6);
        new k0(7);
        k0.r0 = new k0(7);
        return;
    }

    public k0(byte p0) {
        this.q = p0;
        new Object();
        return;
    }

    public static int b(int p0, int p1) {
        int var1 = Color.alpha(p0);
        int var2 = a.d(p0, var1);
        return var2;
    }

    public static int c(int p0, View p1) {
        Context var1 = p1.getContext();
        Context var2 = p1.getContext();
        Class var3 = p1.getClass();
        String var4 = var3.getCanonicalName();
        TypedValue var5 = b.d(var2, p0, var4);
        if (var5.resourceId == null || var5.resourceId == 0) {
            // jump to target [offset 7]
        }
        int var9 = b.b(var1, var5.resourceId);
        return var9;
        return var9.data;
    }

    public static int d(Context p0, int p1, int p2) {
        TypedValue var1 = b.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        if (var1.resourceId == null || var1.resourceId == 0) {
            // jump to target [offset 7]
        }
        int var8 = b.b(p0, var1.resourceId);
        Integer var9 = Integer.valueOf(var1.data);
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        int var13 = 0.intValue();
        return var13;
        return p2;
    }

    public static boolean e(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 212]
        }
        Object var4 = a.a.get();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 7]
        }
        a.a.set(new double[3]);
        int var9 = Color.red(p0);
        int var10 = Color.green(p0);
        int var11 = Color.blue(p0);
        if (r6 != 3) {
            // jump to target [offset 173]
        }
        if (var9 >= 0) {
            // jump to target [offset 5]
        }
        double var18 = Math.pow(r6, r7, 4612586738352862003L, r11);
        if (var9 >= 0) {
            // jump to target [offset 7]
        }
        double var22 = Math.pow(3, var10, 4612586738352862003L, r11);
        if (var11 >= 0) {
            // jump to target [offset 5]
        }
        double var26 = Math.pow(r0, var9, 4612586738352862003L, r11);
        array[idx] = 4595671218152458420L;
        array[idx] = 4589866978952703325L;
        array[idx] = var26;
        if (new double[3] <= 0) {
            // jump to target [offset 13]
        }
        return 1;
        g.l("outXyz must have a length of 3.");
        return 0;
        return 0;
    }

    public static int f(float p0, int p1, int p2) {
        int var1 = Color.alpha(p2);
        int var2 = Math.round(var1);
        int var3 = a.d(p2, var2);
        int var4 = a.b(var3, p1);
        return var4;
    }

    public static final Object g(Object p0, Object p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return p1;
        if ((p0 instanceof ArrayList) == null || (p0 instanceof ArrayList) == 0) {
            // jump to target [offset 9]
        }
        boolean var8 = p0.add(p1);
        return p0;
        new ArrayList(4);
        boolean var11 = new ArrayList(4).add(p0);
        boolean var12 = new ArrayList(4).add(p1);
        return new ArrayList(4);
    }

    public static int h(int p0) {
        if (0 >= 3) {
            // jump to target [offset 16]
        }
        if (tmp[idx] == null || tmp[idx] == 0) {
            // jump to target [offset 8]
        }
        if (r5 != p0) {
            // jump to target [offset 3]
        }
        return tmp[idx];
        throw 0;
        return 1;
    }

    public static String i(Context p0, String p1) {
        k.g(p0);
        Resources var2 = p0.getResources();
        boolean var3 = TextUtils.isEmpty(p1);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 6]
        }
        String var7 = v2.a(p0);
        int var8 = var2.getIdentifier("google_app_id", "string", var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var13 = var2.getString(var8);
        return var13;
        return 0;
    }

    public static void j(Bundle p0, Object p1) {
        if ((p1 instanceof Double) == null || (p1 instanceof Double) == 0) {
            // jump to target [offset 12]
        }
        double var4 = p1.doubleValue();
        p0.putDouble("value", var4, r3);
        return;
        if ((p1 instanceof Long) == null || (p1 instanceof Long) == 0) {
            // jump to target [offset 12]
        }
        long var10 = p1.longValue();
        p0.putLong("value", var10, r3);
        return;
        String var13 = p1.toString();
        p0.putString("value", var13);
        return;
    }

    public static Object k(Bundle p0, String p1, Class p2, Object p3) {
        Object var1 = p0.get(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return p3;
        Class var6 = var1.getClass();
        boolean var7 = p2.isAssignableFrom(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        String var12 = p2.getCanonicalName();
        Class var13 = var1.getClass();
        String var14 = var13.getCanonicalName();
        StringBuilder var15 = y5.n("Invalid conditional user property field type. '", p1, "' expected [", var12, "] but was [");
        String var16 = d.e(var15, var14, "]");
        d.u(var16);
        return 0;
    }

    public static String l(String p0, String[] p1, String[] p2) {
        int var1 = Math.min(r0, r1);
        if (0 >= var1) {
            // jump to target [offset 23]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        if (p1[idx] == null || p1[idx] == 0) {
            // jump to target [offset 11]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        boolean var14 = p0.equals(p1[idx]);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        return p2[idx];
        return 0;
    }

    public Object a() {
        j0.e(a0.b);
        new r0(a0.b);
        return new r0(a0.b);
        Object var4 = rd.X.q.get();
        boolean var5 = var4.a();
        new Boolean(var5);
        return new Boolean(var5);
        rb var8 = qb.X.a();
        long var9 = var8.Z();
        Integer var10 = Integer.valueOf(new Boolean(var5));
        return var10;
        rb var12 = qb.X.a();
        boolean var13 = var12.d();
        Boolean var14 = Boolean.valueOf(var13);
        return var14;
        rb var16 = qb.X.a();
        long var17 = var16.P();
        Integer var18 = Integer.valueOf(new Boolean(var5));
        return var18;
        rb var20 = qb.X.a();
        long var21 = var20.h();
        Integer var22 = Integer.valueOf(new Boolean(var5));
        return var22;
        rb var24 = qb.X.a();
        long var25 = var24.Q();
        Long var26 = Long.valueOf(var25, new Boolean(var5));
        return var26;
        rb var28 = qb.X.a();
        String var29 = var28.e0();
        return var29;
        Object var31 = xb.X.q.get();
        boolean var32 = var31.b();
        new Boolean(var32);
        return new Boolean(var32);
    }
}
