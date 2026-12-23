// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.n0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.je.m;
import ax.jq.c0;
import ax.np.d;
import ax.pp.c;
import ax.wc.q0;
import java.util.Set;

public class n0 implements l0, q0 {

    public static final n0 X;
    public static final n0 Y;
    public static final n0 Z;
    public static final n0 n0;
    public static final n0 o0;
    public static final n0 p0;
    public static final n0 q0;
    public final byte q;

    static {
        n0 var1 = new n0(0);
        n0.X = var1;
        n0 var2 = new n0(1);
        n0.Y = var2;
        n0 var3 = new n0(2);
        n0.Z = var3;
        n0 var4 = new n0(3);
        n0.n0 = var4;
        n0 var5 = new n0(4);
        n0.o0 = var5;
        n0 var6 = new n0(5);
        n0.p0 = var6;
        n0 var7 = new n0(6);
        n0.q0 = var7;
        return;
    }

    public n0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static Set c() {
        Class var1 = Class.forName("android.text.EmojiConsistency");
        Method var2 = var1.getMethod("getEmojiConsistencySet", null);
        Object var3 = var2.invoke(null, null);
        if (var3 == null) {
            return Collections.EMPTY_SET;
        }
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5) {
            Object var6 = var4.next();
            if ((var6 instanceof int[])) { continue; }
        }
        return Collections.EMPTY_SET;
        return Collections.EMPTY_SET;
    }

    public static d d(d p0) {
        Class var1 = p0.getClass();
        if ((p0 instanceof c)) {
        } else {
        }
        if (0 != 0) {
            d var2 = 0.p();
            if (var2 == null) {
            } else {
                return var2;
            }
        }
        return p0;
    }

    public static final Object e(c0 p0, o$d p1, Throwable p2, c p3) {
        if ((p3 instanceof e)) {
            if ((p3.o0 & -2147483648) != 0) {
                p3.o0 = (p3.o0 - -2147483648);
            } else {
                c var1 = new c(p3);
            }
        }
        if (var1.o0 != 0) {
            if (var1.o0 == 1) {
                i.b(var1.n0);
            } else {
                d.u("call to 'resume' before 'invoke' with coroutine");
                return null;
                i.b(var1.n0);
                var1.Z = p2;
                var1.o0 = 1;
                Object var3 = p1.b(p0, p2, var1);
                if (var3 == a.q) {
                    return a.q;
                }
                return m.a;
            }
        }
        if (var1.Z != null) {
            if (var1.Z != var2) {
                q0.b(var2, var1.Z);
            }
        }
        throw var2;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        c var1 = new c();
        return var1;
        gd var2 = fd.X.b();
        boolean var3 = var2.g();
        Boolean var4 = Boolean.valueOf(var3);
        return var4;
        rb var5 = qb.X.a();
        long var6 = var5.p0();
        Integer var7 = Integer.valueOf(r1);
        return var7;
        rb var8 = qb.X.a();
        String var9 = var8.j0();
        return var9;
        rb var10 = qb.X.a();
        String var11 = var10.f();
        return var11;
        rb var12 = qb.X.a();
        long var13 = var12.w();
        Long var14 = Long.valueOf(var13, r1);
        return var14;
        rb var15 = qb.X.a();
        long var16 = var15.w0();
        Long var17 = Long.valueOf(var16, r1);
        return var17;
        gd var18 = fd.X.b();
        boolean var19 = var18.e();
        Boolean var20 = Boolean.valueOf(var19);
        return var20;
    }

    public void b(m p0, float p1, float p2) {
        throw 0;
    }
}
