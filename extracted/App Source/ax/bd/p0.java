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
        p0 var2 = new p0(1);
        p0.Y = var2;
        p0 var3 = new p0(2);
        p0.Z = var3;
        p0 var4 = new p0(3);
        p0.n0 = var4;
        p0 var5 = new p0(4);
        p0.o0 = var5;
        p0 var6 = new p0(5);
        p0.p0 = var6;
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
        a var3 = new a(var1, p0);
        n0 var4 = p0.r(var3);
        var1.a = "Deferred.asListenableFuture";
        return var2;
        boolean var6 = var2.X.p(var5);
        return var2;
    }

    public static final void c(Context p0) {
        Class var1 = p0.getClass();
        File var2 = p0.getDatabasePath("androidx.work.workdb");
        Class var3 = var2.getClass();
        if (Build$VERSION.SDK_INT >= 23) {
            boolean var4 = var2.exists();
            if (var4) {
                g var5 = g.e();
                var5.a(v.a, "Migrating WorkDatabase to the no-backup directory");
                if (Build$VERSION.SDK_INT >= 23) {
                    File var6 = p0.getDatabasePath("androidx.work.workdb");
                    Class var7 = var6.getClass();
                    if (Build$VERSION.SDK_INT < 23) {
                        File var8 = p0.getDatabasePath("androidx.work.workdb");
                        Class var9 = var8.getClass();
                    } else {
                        File var10 = a.a.a(p0);
                        File var11 = new File(var10, "androidx.work.workdb");
                    }
                    int var12 = w.f(v.b.length);
                    if (var12 < 16) {
                    }
                    LinkedHashMap var13 = new LinkedHashMap(16);
                    if (0 < v.b.length) {
                        StringBuilder var14 = new StringBuilder();
                        String var15 = var6.getPath();
                        var14.append(var15);
                        var14.append(v.b[0]);
                        String var16 = var14.toString();
                        File var17 = new File(var16);
                        StringBuilder var18 = new StringBuilder();
                        String var19 = var11.getPath();
                        var18.append(var19);
                        var18.append(v.b[0]);
                        String var20 = var18.toString();
                        File var21 = new File(var20);
                        Object var22 = var13.put(var17, var21);
                        continue;
                    }
                    boolean var23 = var13.isEmpty();
                    if (var23) {
                        Map var24 = Collections.singletonMap(var6, var11);
                        Class var25 = var24.getClass();
                    } else {
                        LinkedHashMap var26 = new LinkedHashMap(var13);
                        Object var27 = var26.put(var6, var11);
                    }
                }
                Set var28 = s.q.entrySet();
                Iterator var29 = var28.iterator();
                boolean var30 = var29.hasNext();
                if (var30) {
                    Object var31 = var29.next();
                    Object var32 = var31.getKey();
                    Object var33 = var31.getValue();
                    boolean var34 = var32.exists();
                    if (!var34) { continue; }
                    boolean var35 = var33.exists();
                    if (var35) {
                        g var36 = g.e();
                        StringBuilder var37 = new StringBuilder("Over-writing contents of ");
                        var37.append(var33);
                        String var38 = var37.toString();
                        var36.h(v.a, var38);
                    }
                    boolean var39 = var32.renameTo(var33);
                    if (var39) {
                        StringBuilder var40 = new StringBuilder("Migrated ");
                        var40.append(var32);
                        var40.append("to ");
                        var40.append(var33);
                        String var41 = var40.toString();
                    } else {
                        StringBuilder var42 = new StringBuilder("Renaming ");
                        var42.append(var32);
                        var42.append(" to ");
                        var42.append(var33);
                        var42.append(" failed");
                        String var43 = var42.toString();
                    }
                    g var44 = g.e();
                    var44.a(v.a, var43);
                    continue;
                }
            }
        }
        return;
    }

    public static j0 e(j0 p0) {
        if (!(p0 instanceof m0)) {
            if ((p0 instanceof k0)) {
                return p0;
            }
            if ((p0 instanceof Serializable)) {
                k0 var1 = new k0(p0);
                return var1;
            }
            Object var2 = new Object();
            var2.q = p0;
            return var2;
        }
        return p0;
    }

    public static boolean f(byte p0) {
        if (p0 > -65) {
            return true;
        }
        return false;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        gd var1 = fd.X.b();
        boolean var2 = var1.c();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        Object var4 = de.X.q.get();
        boolean var5 = var4.a();
        Boolean var6 = Boolean.valueOf(var5);
        return var6;
        rb var7 = qb.X.a();
        String var8 = var7.n();
        return var8;
        dd var9 = cd.X.a();
        double var10 = var9.d();
        Double var11 = Double.valueOf(var10);
        return var11;
        rb var12 = qb.X.a();
        long var13 = var12.b0();
        Integer var14 = Integer.valueOf(((int) var13));
        return var14;
        rb var15 = qb.X.a();
        String var16 = var15.c();
        return var16;
    }

    public StackTraceElement[] d(StackTraceElement[] p0) {
        if (p0.length <= 1024) {
            return p0;
        }
        System.arraycopy(p0, 0, new StackTraceElement[1024], 0, 512);
        System.arraycopy(p0, (p0.length - 512), new StackTraceElement[1024], 512, 512);
        return new StackTraceElement[1024];
    }
}
