// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.n1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.os.Bundle;
import ax.j2.k0;
import ax.nf.x;

public final class n1 {

    public static final n1 d;
    private static final String e;
    public final int a;
    private final x b;
    private int c;

    static {
        n1 var1 = new n1(new k0[0]);
        n1.d = var1;
        String var2 = l0.G0(0);
        n1.e = var2;
        return;
    }

    public n1(k0[] p0) {
        super();
        x var1 = x.u(p0);
        this.b = var1;
        this.a = p0.length;
        this.h();
        return;
    }

    public static Integer a(k0 p0) {
        Integer var1 = n1.f(p0);
        return var1;
    }

    public static n1 b(Bundle p0) {
        ArrayList var1 = p0.getParcelableArrayList(n1.e);
        if (var1 == null) {
            n1 var2 = new n1(new k0[0]);
            return var2;
        }
        Object var3 = new Object();
        x var4 = e.b(var3, var1);
        Object[] var5 = var4.toArray(new k0[0]);
        n1 var6 = new n1(var5);
        return var6;
    }

    private static Integer f(k0 p0) {
        Integer var1 = Integer.valueOf(p0.c);
        return var1;
    }

    private void h() {
        int var1 = this.b.size();
        if (0 < var1) {
            int var2 = this.b.size();
            if ((var1 + 0) < var2) {
                Object var3 = this.b.get(0);
                Object var4 = this.b.get((var1 + 0));
                boolean var5 = var3.equals(var4);
                if (var5) {
                    IllegalArgumentException var6 = new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray.");
                    s.d("TrackGroupArray", "", var6);
                }
                continue;
            }
            continue;
        }
        return;
    }

    public k0 c(int p0) {
        Object var1 = this.b.get(p0);
        return var1;
    }

    public x d() {
        Object var1 = new Object();
        List var2 = d0.i(this.b, var1);
        x var3 = x.t(var2);
        return var3;
    }

    public int e(k0 p0) {
        int var1 = this.b.indexOf(p0);
        if (var1 >= 0) {
            return var1;
        }
        return -1;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 != null) {
            Class var1 = p0.getClass();
            if (n1.class != var1) {
            } else {
                if (this.a == p0.a) {
                    boolean var2 = this.b.equals(p0.b);
                    if (var2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public Bundle g() {
        Bundle var1 = new Bundle();
        k1 var2 = new k1(0);
        ArrayList var3 = e.d(this.b, var2);
        var1.putParcelableArrayList(n1.e, var3);
        return var1;
    }

    public int hashCode() {
        if (this.c == 0) {
            int var1 = this.b.hashCode();
            this.c = var1;
        }
        return var1;
    }

    public String toString() {
        String var1 = this.b.toString();
        return var1;
    }
}
