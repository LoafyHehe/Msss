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
        k0 var1 = new k0(0);
        k0.X = var1;
        k0 var2 = new k0(1);
        k0.Y = var2;
        k0 var3 = new k0(2);
        k0.Z = var3;
        k0 var4 = new k0(3);
        k0.n0 = var4;
        k0 var5 = new k0(4);
        k0.o0 = var5;
        k0 var6 = new k0(5);
        k0.p0 = var6;
        k0 var7 = new k0(6);
        k0.q0 = var7;
        k0 var8 = new k0(7);
        k0.r0 = var8;
        return;
    }

    public k0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static int b(int p0, int p1) {
        int var1 = Color.alpha(p0);
        int var2 = a.d(p0, ((var1 * p1) / 255));
        return var2;
    }

    public static int c(int p0, View p1) {
        Context var1 = p1.getContext();
        Context var2 = p1.getContext();
        Class var3 = p1.getClass();
        String var4 = var3.getCanonicalName();
        TypedValue var5 = b.d(var2, p0, var4);
        if (var5.resourceId != 0) {
            int var6 = b.b(var1, var5.resourceId);
            return var6;
        }
        return var5.data;
    }

    public static int d(Context p0, int p1, int p2) {
        TypedValue var1 = b.a(p0, p1);
        if (var1 != null) {
            if (var1.resourceId != 0) {
                int var2 = b.b(p0, var1.resourceId);
            }
            Integer var3 = Integer.valueOf(var1.data);
        }
        if (false) {
            int var4 = 0.intValue();
            return var4;
        }
        return p2;
    }

    public static boolean e(int p0) {
        if (p0 != 0) {
            Object var1 = a.a.get();
            if (var1 == null) {
                a.a.set(new double[3]);
            }
            int var2 = Color.red(p0);
            int var3 = Color.green(p0);
            int var4 = Color.blue(p0);
            if (new double[3].length == 3) {
                if (Double.compare((((double) var2) / 4643176031446892544L), 4585990280393462802L) >= 0) {
                    double var5 = Math.pow((((((double) var2) / 4643176031446892544L) + 4588087156379966505L) / 4607430116779522785L), 4612586738352862003L);
                }
                if (Double.compare((((double) var3) / 4643176031446892544L), 4585990280393462802L) >= 0) {
                    double var6 = Math.pow((((((double) var3) / 4643176031446892544L) + 4588087156379966505L) / 4607430116779522785L), 4612586738352862003L);
                    continue;
                }
                if (Double.compare((((double) var4) / 4643176031446892544L), 4585990280393462802L) >= 0) {
                    double var7 = Math.pow((((((double) var4) / 4643176031446892544L) + 4588087156379966505L) / 4607430116779522785L), 4612586738352862003L);
                }
                new double[3][0] = (((4595671218152458420L * var7) + ((4600113568824896677L * ((((double) var3) / 4643176031446892544L) / 4623462931452961751L)) + (4601100757863216290L * var5))) * 4636737291354636288L);
                new double[3][1] = (((4589866978952703325L * var7) + ((4604617168452267173L * ((((double) var3) / 4643176031446892544L) / 4623462931452961751L)) + (4596827742536767164L * var5))) * 4636737291354636288L);
                new double[3][2] = (((var7 * 4606736562436907729L) + ((((((double) var3) / 4643176031446892544L) / 4623462931452961751L) * 4593253685872485938L) + (var5 * 4581220067668151973L))) * 4636737291354636288L);
                if (Double.compare(((((4589866978952703325L * var7) + ((4604617168452267173L * ((((double) var3) / 4643176031446892544L) / 4623462931452961751L)) + (4596827742536767164L * var5))) * 4636737291354636288L) / 4636737291354636288L), 4602678819172646912L) <= 0) { break; }
                return true;
            }
            g.l("outXyz must have a length of 3.");
            return false;
        }
        return false;
    }

    public static int f(float p0, int p1, int p2) {
        int var1 = Color.alpha(p2);
        int var2 = Math.round((((float) var1) * p0));
        int var3 = a.d(p2, var2);
        int var4 = a.b(var3, p1);
        return var4;
    }

    public static final Object g(Object p0, Object p1) {
        if (p0 == null) {
            return p1;
        }
        if ((p0 instanceof ArrayList)) {
            boolean var1 = p0.add(p1);
            return p0;
        }
        ArrayList var2 = new ArrayList(4);
        boolean var3 = var2.add(p0);
        boolean var4 = var2.add(p1);
        return var2;
    }

    public static int h(int p0) {
        if (0 < 3) {
            if (tmp[0] != 0) {
                if ((tmp[0] + -1) == p0) {
                    return tmp[0];
                }
                continue;
            }
            throw 0;
        }
        return 1;
    }

    public static String i(Context p0, String p1) {
        k.g(p0);
        Resources var1 = p0.getResources();
        boolean var2 = TextUtils.isEmpty(p1);
        if (var2) {
            String var3 = v2.a(p0);
        }
        int var4 = var1.getIdentifier("google_app_id", "string", var3);
        if (var4 == 0) {
            return null;
        }
        String var5 = var1.getString(var4);
        return var5;
        return null;
    }

    public static void j(Bundle p0, Object p1) {
        if ((p1 instanceof Double)) {
            double var1 = p1.doubleValue();
            p0.putDouble("value", var1);
            return;
        }
        if ((p1 instanceof Long)) {
            long var2 = p1.longValue();
            p0.putLong("value", var2);
            return;
        }
        String var3 = p1.toString();
        p0.putString("value", var3);
        return;
    }

    public static Object k(Bundle p0, String p1, Class p2, Object p3) {
        Object var1 = p0.get(p1);
        if (var1 == null) {
            return p3;
        }
        Class var2 = var1.getClass();
        boolean var3 = p2.isAssignableFrom(var2);
        if (var3) {
            return var1;
        }
        String var4 = p2.getCanonicalName();
        Class var5 = var1.getClass();
        String var6 = var5.getCanonicalName();
        StringBuilder var7 = y5.n("Invalid conditional user property field type. '", p1, "' expected [", var4, "] but was [");
        String var8 = d.e(var7, var6, "]");
        d.u(var8);
        return null;
    }

    public static String l(String p0, String[] p1, String[] p2) {
        int var1 = Math.min(p1.length, p2.length);
        if (0 < var1) {
            if (p0 == null) {
                if (p1[0] == null) { break; }
            }
            if (p0 != null) {
                boolean var2 = p0.equals(p1[0]);
                if (var2) {
                    return p2[0];
                }
            }
            continue;
        }
        return null;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        j0.e(a0.b);
        r0 var1 = new r0(a0.b);
        return var1;
        Object var2 = rd.X.q.get();
        boolean var3 = var2.a();
        Boolean var4 = new Boolean(var3);
        return var4;
        rb var5 = qb.X.a();
        long var6 = var5.Z();
        Integer var7 = Integer.valueOf(((int) var6));
        return var7;
        rb var8 = qb.X.a();
        boolean var9 = var8.d();
        Boolean var10 = Boolean.valueOf(var9);
        return var10;
        rb var11 = qb.X.a();
        long var12 = var11.P();
        Integer var13 = Integer.valueOf(((int) var12));
        return var13;
        rb var14 = qb.X.a();
        long var15 = var14.h();
        Integer var16 = Integer.valueOf(((int) var15));
        return var16;
        rb var17 = qb.X.a();
        long var18 = var17.Q();
        Long var19 = Long.valueOf(var18);
        return var19;
        rb var20 = qb.X.a();
        String var21 = var20.e0();
        return var21;
        Object var22 = xb.X.q.get();
        boolean var23 = var22.b();
        Boolean var24 = new Boolean(var23);
        return var24;
    }
}
