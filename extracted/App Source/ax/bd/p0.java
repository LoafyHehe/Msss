// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import ax.c0.d;
import ax.gq.i0;
import ax.pg.a;
import ax.sc.j0;

public final class p0 implements l0, a {

    public static final p0 X;
    public static final p0 Y;
    public static final p0 Z;
    public static final p0 n0;
    public static final p0 o0;
    public static final p0 p0;
    public final byte q;

    static {
        p0 var1 = new p0(0);
        p0.X = var1;
        p0 var3 = new p0(1);
        p0.Y = var3;
        p0 var5 = new p0(2);
        p0.Z = var5;
        p0 var7 = new p0(3);
        p0.n0 = var7;
        p0 var9 = new p0(4);
        p0.o0 = var9;
        p0 var11 = new p0(5);
        p0.p0 = var11;
        return;
    }

    public p0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static d b(i0 p0) {
        b var1 = new b();
        d var2 = new d(var1);
        var1.b = var2;
        var1.a = e.class;
        a var5 = new a(var1, p0);
        n0 var6 = p0.r(var5);
        var1.a = "Deferred.asListenableFuture";
        return var2;
        boolean var9 = var2.X.p(p0);
        return var2;
    }

    public static final void c(Context p0) {
        Class var1 = p0.getClass();
        File var2 = p0.getDatabasePath("androidx.work.workdb");
        Class var3 = var2.getClass();
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 287]
        }
        boolean var7 = var2.exists();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 281]
        }
        g var11 = g.e();
        var11.a(v.a, "Migrating WorkDatabase to the no-backup directory");
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 133]
        }
        File var16 = p0.getDatabasePath("androidx.work.workdb");
        Class var17 = var16.getClass();
        if (Build$VERSION.SDK_INT >= 23) {
            // jump to target [offset 10]
        }
        File var21 = p0.getDatabasePath("androidx.work.workdb");
        Class var22 = var21.getClass();
        File var23 = a.a.a(var21);
        File var24 = new File(var23, "androidx.work.workdb");
        int var25 = w.f(var24);
        if (var25 >= 16) {
            // jump to target [offset 4]
        }
        LinkedHashMap var29 = new LinkedHashMap(16);
        if (0 >= 16) {
            // jump to target [offset 58]
        }
        StringBuilder var33 = new StringBuilder();
        String var34 = var16.getPath();
        StringBuilder var35 = var33.append(var34);
        StringBuilder var36 = var33.append(v.b[0]);
        String var37 = var33.toString();
        File var38 = new File(var37);
        StringBuilder var39 = new StringBuilder();
        String var40 = var24.getPath();
        StringBuilder var41 = var39.append(var40);
        StringBuilder var42 = var39.append(v.b[0]);
        String var43 = var39.toString();
        File var44 = new File(var43);
        Object var45 = var29.put(var38, var44);
        boolean var46 = var29.isEmpty();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 10]
        }
        Map var50 = Collections.singletonMap(var16, var24);
        Class var51 = var50.getClass();
        LinkedHashMap var52 = new LinkedHashMap(var29);
        Object var53 = var52.put(var16, var50);
        Set var54 = s.q.entrySet();
        Iterator var55 = var54.iterator();
        boolean var56 = var55.hasNext();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 121]
        }
        Object var60 = var55.next();
        Object var61 = var60.getKey();
        Object var62 = var60.getValue();
        boolean var63 = var61.exists();
        if (var63 == null || var63 == 0) {
            // jump to target [offset -28]
        }
        boolean var67 = var62.exists();
        if (var67 == null || var67 == 0) {
            // jump to target [offset 25]
        }
        g var71 = g.e();
        StringBuilder var72 = new StringBuilder("Over-writing contents of ");
        StringBuilder var73 = var72.append(var62);
        String var74 = var72.toString();
        var71.h(v.a, var74);
        boolean var76 = var61.renameTo(var62);
        if (var76 == null || var76 == 0) {
            // jump to target [offset 25]
        }
        StringBuilder var80 = new StringBuilder("Migrated ");
        StringBuilder var81 = var80.append(var61);
        StringBuilder var82 = var80.append("to ");
        StringBuilder var83 = var80.append(var62);
        String var84 = var80.toString();
        StringBuilder var85 = new StringBuilder("Renaming ");
        StringBuilder var86 = var85.append("to ");
        StringBuilder var87 = var85.append(" to ");
        StringBuilder var88 = var85.append(var84);
        StringBuilder var89 = var85.append(" failed");
        String var90 = var85.toString();
        g var91 = g.e();
        var91.a(v.a, var90);
        return;
    }

    public static j0 e(j0 p0) {
        if ((p0 instanceof m0) != null && (p0 instanceof m0) != 0) {
            // jump to target [offset 25]
        }
        if ((p0 instanceof k0) == null || (p0 instanceof k0) == 0) {
            // jump to target [offset 3]
        }
        return p0;
        if ((p0 instanceof Serializable) == null || (p0 instanceof Serializable) == 0) {
            // jump to target [offset 8]
        }
        k0 var11 = new k0(p0);
        return var11;
        Object var13 = new Object();
        var13.q = p0;
        return var13;
        return p0;
    }

    public static boolean f(byte p0) {
        if (p0 <= -65) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public Object a() {
        gd var1 = fd.X.b();
        boolean var2 = var1.c();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        Object var5 = de.X.q.get();
        boolean var6 = var5.a();
        Boolean var7 = Boolean.valueOf(var6);
        return var7;
        rb var9 = qb.X.a();
        String var10 = var9.n();
        return var10;
        dd var12 = cd.X.a();
        double var13 = var12.d();
        Double var14 = Double.valueOf(var13, r1);
        return var14;
        rb var16 = qb.X.a();
        long var17 = var16.b0();
        Integer var18 = Integer.valueOf(r1);
        return var18;
        rb var20 = qb.X.a();
        String var21 = var20.c();
        return var21;
    }

    public StackTraceElement[] d(StackTraceElement[] p0) {
        if (r0 > 1024) {
            // jump to target [offset 3]
        }
        return p0;
        System.arraycopy(p0, 0, new StackTraceElement[1024], 0, 512);
        System.arraycopy(p0, 0, new StackTraceElement[1024], 512, 512);
        return new StackTraceElement[1024];
    }
}
