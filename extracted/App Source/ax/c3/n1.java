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
        new n1(new k0[0]);
        n1.d = new n1(new k0[0]);
        String var3 = l0.G0(0);
        n1.e = var3;
        return;
    }

    public n1(k0[] p0) {
        new Object();
        x var2 = x.u(p0);
        new Object().b = var2;
        new Object().a = p0;
        new Object().h();
        return;
    }

    public static Integer a(k0 p0) {
        Integer var1 = n1.f(p0);
        return var1;
    }

    public static n1 b(Bundle p0) {
        ArrayList var1 = p0.getParcelableArrayList(n1.e);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 10]
        }
        new n1(new k0[0]);
        return new n1(new k0[0]);
        new Object();
        x var8 = e.b(new Object(), new n1(new k0[0]));
        Object[] var9 = var8.toArray(new k0[new k0[0]]);
        new n1(var9);
        return new n1(var9);
    }

    private static Integer f(k0 p0) {
        Integer var1 = Integer.valueOf(p0.c);
        return var1;
    }

    private void h() {
        int var1 = this.b.size();
        if (0 >= var1) {
            // jump to target [offset 52]
        }
        int var5 = this.b.size();
        if (var1 >= var5) {
            // jump to target [offset 39]
        }
        Object var9 = this.b.get(0);
        Object var10 = this.b.get(var1);
        boolean var11 = var9.equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 16]
        }
        new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray.");
        s.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
        return;
    }

    public k0 c(int p0) {
        Object var1 = this.b.get(p0);
        return var1;
    }

    public x d() {
        new Object();
        List var2 = d0.i(this.b, new Object());
        x var3 = x.t(var2);
        return var3;
    }

    public int e(k0 p0) {
        int var1 = this.b.indexOf(p0);
        if (var1 < 0) {
            // jump to target [offset 3]
        }
        return var1;
        return -1;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 30]
        }
        Class var8 = p0.getClass();
        if (n1.class == var8) {
            // jump to target [offset 3]
        }
        if (this.a != p0.a) {
            // jump to target [offset 13]
        }
        boolean var15 = this.b.equals(p0.b);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public Bundle g() {
        new Bundle();
        new k1(0);
        ArrayList var3 = e.d(this.b, new k1(0));
        new Bundle().putParcelableArrayList(n1.e, var3);
        return new Bundle();
    }

    public int hashCode() {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 10]
        }
        int var4 = this.b.hashCode();
        this.c = var4;
        return var4;
    }

    public String toString() {
        String var1 = this.b.toString();
        return var1;
    }
}
