// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.s0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import android.view.View;
import ax.np.d;
import ax.np.f;
import ax.w5.a;
import ax.w5.k;
import ax.w5.l;
import java.util.LinkedHashSet;

public final class s0 implements l0 {

    public static final s0 X;
    public static final s0 Y;
    public static final s0 Z;
    public static final s0 n0;
    public static final s0 o0;
    public static final s0 p0;
    public static final s0 q0;
    public static s0 r0;
    public static Boolean s0;
    public static Boolean t0;
    public static Boolean u0;
    public static Boolean v0;
    public final byte q;

    static {
        s0 var1 = new s0(0);
        s0.X = var1;
        s0 var2 = new s0(1);
        s0.Y = var2;
        s0 var3 = new s0(2);
        s0.Z = var3;
        s0 var4 = new s0(3);
        s0.n0 = var4;
        s0 var5 = new s0(4);
        s0.o0 = var5;
        s0 var6 = new s0(5);
        s0.p0 = var6;
        s0 var7 = new s0(6);
        s0.q0 = var7;
        return;
    }

    public s0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static final LinkedHashSet b(byte[] p0) {
        Class var1 = p0.getClass();
        LinkedHashSet var2 = new LinkedHashSet();
        if (p0.length == 0) {
            return var2;
        }
        ByteArrayInputStream var3 = new ByteArrayInputStream(p0);
        ObjectInputStream var4 = new ObjectInputStream(var3);
        int var5 = var4.readInt();
        if (0 < var5) {
            String var6 = var4.readUTF();
            Uri var7 = Uri.parse(var6);
            boolean var8 = var4.readBoolean();
            Class var9 = var7.getClass();
            c$a var10 = new c$a(var7, var8);
            boolean var11 = var2.add(var10);
            continue;
        } else {
            var4.close();
        }
        throw var12;
        c.f(var4, var12);
        throw var15;
        var14.printStackTrace();
        var3.close();
        return var2;
        throw var13;
        c.f(var3, var13);
        throw var16;
    }

    public static final void c(View p0) {
        Class var1 = p0.getClass();
        r0 var2 = new r0(p0, null);
        g var3 = new g();
        d var4 = var2.j(var3, var3);
        var3.Z = var4;
        boolean var5 = var3.hasNext();
        if (var5) {
            Object var6 = var3.next();
            Object var7 = var6.getTag(2131362763);
            if (var7 == null) {
                b var8 = new b();
                var6.setTag(2131362763, var8);
            }
            Class var9 = var8.a.getClass();
            int var10 = var8.a.size();
            if (-1 >= (var10 + var10)) { continue; }
            Object var11 = var8.a.get((var10 + var10));
            var11.a();
            continue;
        }
        return;
    }

    public static final ax.gq.h d(d p0) {
        if (!(p0 instanceof i)) {
            ax.gq.h var1 = new ax.gq.h(1, p0);
            return var1;
        }
        ax.gq.h var2 = p0.o();
        if (var2 != null) {
            boolean var3 = var2.F();
            if (var3) {
            } else {
            }
            if (0 == 0) {
            } else {
                return null;
            }
        }
        ax.gq.h var4 = new ax.gq.h(2, p0);
        return var4;
    }

    public static final void e(f p0, Throwable p1) {
        Iterator var1 = g.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.O(p1);
            continue;
            if (p1 == var4) {
            } else {
                RuntimeException var5 = new RuntimeException("Exception while trying to handle coroutine exception", var4);
                q0.b(var5, p1);
            }
            Thread var6 = Thread.currentThread();
            Thread$UncaughtExceptionHandler var7 = var6.getUncaughtExceptionHandler();
            var7.uncaughtException(var6, var5);
            continue;
        }
        ax.lq.h var8 = new ax.lq.h(p0);
        q0.b(p1, var8);
        Thread var9 = Thread.currentThread();
        Thread$UncaughtExceptionHandler var10 = var9.getUncaughtExceptionHandler();
        var10.uncaughtException(var9, p1);
        return;
    }

    public static final a f(int p0) {
        if (p0 != 0) {
            if (p0 == 1) {
                return a.X;
            }
            String var1 = u.j("Could not convert ", p0, " to BackoffPolicy");
            g.l(var1);
            return null;
        }
        return a.q;
    }

    public static final ax.w5.h g(int p0) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                    if (p0 != 3) {
                        if (p0 != 4) {
                            if (Build$VERSION.SDK_INT >= 30) {
                                if (p0 != 5) { break; }
                                return ax.w5.h.o0;
                            }
                            String var1 = u.j("Could not convert ", p0, " to NetworkType");
                            g.l(var1);
                            return null;
                        }
                        return ax.w5.h.n0;
                    }
                    return ax.w5.h.Z;
                }
                return ax.w5.h.Y;
            }
            return ax.w5.h.X;
        }
        return ax.w5.h.q;
    }

    public static final k h(int p0) {
        if (p0 != 0) {
            if (p0 == 1) {
                return k.X;
            }
            String var1 = u.j("Could not convert ", p0, " to OutOfQuotaPolicy");
            g.l(var1);
            return null;
        }
        return k.q;
    }

    public static final l i(int p0) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                    if (p0 != 3) {
                        if (p0 != 4) {
                            if (p0 == 5) {
                                return l.o0;
                            }
                            String var1 = u.j("Could not convert ", p0, " to State");
                            g.l(var1);
                            return null;
                        }
                        return l.n0;
                    }
                    return l.Z;
                }
                return l.Y;
            }
            return l.X;
        }
        return l.q;
    }

    public static boolean j(Context p0) {
        PackageManager var1 = p0.getPackageManager();
        if (s0.s0 == null) {
            boolean var2 = var1.hasSystemFeature("android.hardware.type.watch");
            Boolean var3 = Boolean.valueOf(var2);
            s0.s0 = var3;
        }
        boolean var4 = var3.booleanValue();
        if (var4) {
            if (Build$VERSION.SDK_INT < 24) { break; }
        }
        if (s0.t0 == null) {
            PackageManager var5 = p0.getPackageManager();
            boolean var6 = var5.hasSystemFeature("cn.google");
            Boolean var7 = Boolean.valueOf(var6);
            s0.t0 = var7;
        }
        boolean var8 = var7.booleanValue();
        if (var8) {
            boolean var9 = e.a();
            if (var9) {
                if (Build$VERSION.SDK_INT < 30) { break; }
            }
            return true;
        }
        return false;
    }

    public static final int k(l p0) {
        Class var1 = p0.getClass();
        int var2 = p0.ordinal();
        if (var2 != 0) {
            if (var2 != 1) {
                if (var2 != 2) {
                    if (var2 != 3) {
                        if (var2 != 4) {
                            if (var2 == 5) {
                                return 5;
                            }
                            RuntimeException var3 = new RuntimeException();
                            throw var3;
                        }
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        Object var1 = sc.X.q.get();
        boolean var2 = var1.a();
        Boolean var3 = new Boolean(var2);
        return var3;
        Object var4 = od.X.q.get();
        boolean var5 = var4.b();
        Boolean var6 = Boolean.valueOf(var5);
        return var6;
        rb var7 = qb.X.a();
        long var8 = var7.z();
        Integer var9 = Integer.valueOf(var3);
        return var9;
        rb var10 = qb.X.a();
        long var11 = var10.d0();
        Long var12 = Long.valueOf(var11, var3);
        return var12;
        rb var13 = qb.X.a();
        long var14 = var13.p();
        Long var15 = Long.valueOf(var14, var3);
        return var15;
        rb var16 = qb.X.a();
        long var17 = var16.o0();
        Long var18 = Long.valueOf(var17, var3);
        return var18;
        rb var19 = qb.X.a();
        long var20 = var19.x();
        Integer var21 = Integer.valueOf(var3);
        return var21;
    }
}
