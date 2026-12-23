// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.k0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Bundle;

public final class k0 {

    private static final String f;
    private static final String g;
    public final int a;
    public final String b;
    public final int c;
    private final s[] d;
    private int e;

    static {
        String var1 = l0.G0(0);
        k0.f = var1;
        String var3 = l0.G0(1);
        k0.g = var3;
        return;
    }

    public k0(String p0, s[] p1) {
        new Object();
        if (r0 <= 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        new Object().b = p0;
        new Object().d = p1;
        new Object().a = p0;
        int var9 = z.k(p1[idx].o);
        if (var9 != -1) {
            // jump to target [offset 10]
        }
        int var13 = z.k(p1[idx].n);
        new Object().c = var13;
        new Object().h();
        return;
    }

    public k0(s[] p0) {
        new k0("", p0);
        return;
    }

    public static k0 a(Bundle p0) {
        ArrayList var1 = p0.getParcelableArrayList(k0.f);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        x var5 = x.z();
        new Object();
        x var7 = e.b(new Object(), var5);
        String var8 = p0.getString(k0.g, "");
        Object[] var9 = var7.toArray(new s[0]);
        new k0(var8, var9);
        return new k0(var8, var9);
    }

    private static void d(String p0, String p1, String p2, int p3) {
        StringBuilder var1 = y5.n("Different ", p0, " combined in one TrackGroup: '", p1, "' (track 0) and '");
        StringBuilder var2 = var1.append(p2);
        StringBuilder var3 = var1.append("' (track ");
        StringBuilder var4 = var1.append(p3);
        StringBuilder var5 = var1.append(")");
        String var6 = var1.toString();
        new IllegalStateException(var6);
        s.d("TrackGroup", "", new IllegalStateException(var6));
        return;
    }

    private static String e(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = p0.equals("und");
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return p0;
        return "";
    }

    private static int f(int p0) {
        return p0;
    }

    private void h() {
        String var1 = k0.e(this.d[idx].d);
        int var2 = k0.f(this.d[idx].f);
        if (1 >= r5) {
            // jump to target [offset 71]
        }
        String var6 = k0.e(this.d[idx].d);
        boolean var7 = var1.equals(var6);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 16]
        }
        k0.d("languages", this.d[idx].d, this.d[idx].d, 1);
        return;
        int var13 = k0.f(this.d[idx].f);
        if ("languages" == var13) {
            // jump to target [offset 28]
        }
        String var17 = Integer.toBinaryString(this.d[idx].f);
        String var18 = Integer.toBinaryString(this.d[idx].f);
        k0.d("role flags", var17, var18, 1);
        return;
        return;
    }

    public s b(int p0) {
        return this.d[idx];
    }

    public int c(s p0) {
        if (0 >= r2) {
            // jump to target [offset 10]
        }
        if (p0 != this.d[idx]) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 34]
        }
        Class var8 = p0.getClass();
        if (k0.class == var8) {
            // jump to target [offset 3]
        }
        boolean var12 = this.b.equals(p0.b);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 13]
        }
        boolean var16 = Arrays.equals(this.d, p0.d);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public Bundle g() {
        new Bundle();
        new ArrayList(this.d);
        if (0 >= r3) {
            // jump to target [offset 14]
        }
        Bundle var6 = this.d[idx].l();
        boolean var7 = new ArrayList(this.d).add(var6);
        new Bundle().putParcelableArrayList(k0.f, new ArrayList(this.d));
        new Bundle().putString(k0.g, this.b);
        return new Bundle();
    }

    public int hashCode() {
        if (this.e != null && this.e != 0) {
            // jump to target [offset 22]
        }
        int var4 = l.b(527, 31, this.b);
        int var5 = Arrays.hashCode(this.d);
        this.e = var5;
        return var5;
        return var4;
    }

    public String toString() {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(this.b);
        StringBuilder var3 = new StringBuilder().append(": ");
        String var4 = Arrays.toString(this.d);
        StringBuilder var5 = new StringBuilder().append(var4);
        String var6 = new StringBuilder().toString();
        return var6;
    }
}
