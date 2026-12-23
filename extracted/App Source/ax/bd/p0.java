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
        new p0(0);
        p0.X = new p0(0);
        new p0(1);
        p0.Y = new p0(1);
        new p0(2);
        p0.Z = new p0(2);
        new p0(3);
        p0.n0 = new p0(3);
        new p0(4);
        p0.o0 = new p0(4);
        new p0(5);
        p0.p0 = new p0(5);
        return;
    }

    public p0(byte p0) {
        this.q = p0;
        new Object();
        return;
    }

    public static d b(i0 p0) {
        new b();
        new d(new b());
        new b().b = new d(new b());
        new b().a = e.class;
        new a(new b(), p0);
        n0 var6 = p0.r(new a(new b(), p0));
        new b().a = "Deferred.asListenableFuture";
        return new d(new b());
        boolean var9 = new d(new b()).X.p(p0);
        return new d(new b());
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
        new File(var23, "androidx.work.workdb");
        int var25 = w.f(new File(var23, "androidx.work.workdb"));
        if (var25 >= 16) {
            // jump to target [offset 4]
        }
        new LinkedHashMap(16);
        if (0 >= 16) {
            // jump to target [offset 58]
        }
        new StringBuilder();
        String var34 = var16.getPath();
        StringBuilder var35 = new StringBuilder().append(var34);
        StringBuilder var36 = new StringBuilder().append(v.b[idx]);
        String var37 = new StringBuilder().toString();
        new File(var37);
        new StringBuilder();
        String var40 = new File(var23, "androidx.work.workdb").getPath();
        StringBuilder var41 = new StringBuilder().append(var40);
        StringBuilder var42 = new StringBuilder().append(v.b[idx]);
        String var43 = new StringBuilder().toString();
        new File(var43);
        Object var45 = new LinkedHashMap(16).put(new File(var37), new File(var43));
        boolean var46 = new LinkedHashMap(16).isEmpty();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 10]
        }
        Map var50 = Collections.singletonMap(var16, new File(var23, "androidx.work.workdb"));
        Class var51 = var50.getClass();
        new LinkedHashMap(new LinkedHashMap(16));
        Object var53 = new LinkedHashMap(new LinkedHashMap(16)).put(var16, var50);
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
        new StringBuilder("Over-writing contents of ");
        StringBuilder var73 = new StringBuilder("Over-writing contents of ").append(var62);
        String var74 = new StringBuilder("Over-writing contents of ").toString();
        var71.h(v.a, var74);
        boolean var76 = var61.renameTo(var62);
        if (var76 == null || var76 == 0) {
            // jump to target [offset 25]
        }
        new StringBuilder("Migrated ");
        StringBuilder var81 = new StringBuilder("Migrated ").append(var61);
        StringBuilder var82 = new StringBuilder("Migrated ").append("to ");
        StringBuilder var83 = new StringBuilder("Migrated ").append(var62);
        String var84 = new StringBuilder("Migrated ").toString();
        new StringBuilder("Renaming ");
        StringBuilder var86 = new StringBuilder("Renaming ").append("to ");
        StringBuilder var87 = new StringBuilder("Renaming ").append(" to ");
        StringBuilder var88 = new StringBuilder("Renaming ").append(var84);
        StringBuilder var89 = new StringBuilder("Renaming ").append(" failed");
        String var90 = new StringBuilder("Renaming ").toString();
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
        new k0(p0);
        return new k0(p0);
        new Object();
        new Object().q = p0;
        return new Object();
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
