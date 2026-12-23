// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

public final class p1 {

    public static final AtomicReference b;
    public static final AtomicReference c;
    public static final AtomicReference d;
    public final q4 a;

    static {
        new AtomicReference();
        p1.b = new AtomicReference();
        new AtomicReference();
        p1.c = new AtomicReference();
        new AtomicReference();
        p1.d = new AtomicReference();
        return;
    }

    public p1(q4 p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public static final String g(String p0, String[] p1, String[] p2, AtomicReference p3) {
        k.g(p3);
        if (r0 != r1) {
            // jump to target [offset 4]
        }
        k.a(0);
        if (0 >= 0) {
            // jump to target [offset 70]
        }
        boolean var9 = Objects.equals(p0, p1[idx]);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 59]
        }
        Object var13 = p3.get();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 11]
        }
        p3.set(new String[var13]);
        if (new String[var13][idx] != null && new String[var13][idx] != 0) {
            // jump to target [offset 33]
        }
        new StringBuilder();
        StringBuilder var22 = new StringBuilder().append(p2[idx]);
        StringBuilder var23 = new StringBuilder().append("(");
        StringBuilder var24 = new StringBuilder().append(p1[idx]);
        StringBuilder var25 = new StringBuilder().append(")");
        String var26 = new StringBuilder().toString();
        array[idx] = var26;
        return var26;
        throw new String[var13];
        return new String[var13];
    }

    public final String a(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = this.a.e();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var10 = p1.g(0, m4.Z, m4.X, p1.b);
        return var10;
    }

    public final String b(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = this.a.e();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var10 = p1.g(0, n4.Y, n4.X, p1.c);
        return var10;
    }

    public final String c(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = this.a.e();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var10 = 0.startsWith("_exp_");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 11]
        }
        String var14 = e.b("experiment_id(", 0, ")");
        return var14;
        String var16 = p1.g(var14, o4.Y, o4.X, p1.d);
        return var16;
    }

    public final String d(h0 p0) {
        boolean var1 = this.a.e();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        String var5 = p0.toString();
        return var5;
        new StringBuilder("origin=");
        StringBuilder var8 = new StringBuilder("origin=").append(var5.Y);
        StringBuilder var9 = new StringBuilder("origin=").append(",name=");
        String var10 = this.a(var5.q);
        StringBuilder var11 = new StringBuilder("origin=").append(var10);
        StringBuilder var12 = new StringBuilder("origin=").append(",params=");
        if (var5.X != null && var5.X != 0) {
            // jump to target [offset 4]
        }
        boolean var16 = this.a.e();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 9]
        }
        String var20 = 0.q.toString();
        Bundle var21 = var20.u();
        String var22 = this.e(var21);
        StringBuilder var23 = new StringBuilder("origin=").append(var22);
        String var24 = new StringBuilder("origin=").toString();
        return var24;
    }

    public final String e(Bundle p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = this.a.e();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 7]
        }
        String var9 = 0.toString();
        return var9;
        StringBuilder var11 = g.c("Bundle[{");
        Set var12 = var9.keySet();
        Iterator var13 = var12.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 86]
        }
        Object var18 = var13.next();
        int var19 = var11.length();
        if (var19 == 8) {
            // jump to target [offset 7]
        }
        StringBuilder var23 = var11.append(", ");
        String var24 = this.b(var18);
        StringBuilder var25 = var11.append(var24);
        StringBuilder var26 = var11.append("=");
        Object var27 = var9.get(var18);
        if ((var27 instanceof Bundle) == null || (var27 instanceof Bundle) == 0) {
            // jump to target [offset 13]
        }
        array[idx] = var27;
        String var32 = this.f(new Object[1]);
        if ((var32 instanceof Object[]) == null || (var32 instanceof Object[]) == 0) {
            // jump to target [offset 9]
        }
        String var36 = this.f(var32);
        if ((var36 instanceof ArrayList) == null || (var36 instanceof ArrayList) == 0) {
            // jump to target [offset 13]
        }
        Object[] var40 = var36.toArray();
        String var41 = this.f(var40);
        String var42 = String.valueOf(var41);
        StringBuilder var43 = var11.append(var42);
        StringBuilder var44 = var11.append("}]");
        String var45 = var11.toString();
        return var45;
    }

    public final String f(Object[] p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        return "[]";
        StringBuilder var5 = g.c("[");
        if (0 >= r2) {
            // jump to target [offset 39]
        }
        if (("[]"[idx] instanceof Bundle) == null || ("[]"[idx] instanceof Bundle) == 0) {
            // jump to target [offset 9]
        }
        String var12 = this.e("[]"[idx]);
        String var13 = String.valueOf(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 17]
        }
        int var17 = var5.length();
        if (var17 == 1) {
            // jump to target [offset 7]
        }
        StringBuilder var21 = var5.append(", ");
        StringBuilder var22 = var5.append(var13);
        StringBuilder var23 = var5.append("]");
        String var24 = var5.toString();
        return var24;
    }
}
