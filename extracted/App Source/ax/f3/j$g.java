// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.j$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import android.os.Bundle;

public final class j$g {

    private static final String e;
    private static final String f;
    private static final String g;
    public final int a;
    public final int[] b;
    public final int c;
    public final int d;

    static {
        String var1 = l0.G0(0);
        j$g.e = var1;
        String var3 = l0.G0(1);
        j$g.f = var3;
        String var5 = l0.G0(2);
        j$g.g = var5;
        return;
    }

    public j$g(int p0, int[] p1, int p2) {
        new Object();
        new Object().a = p0;
        int[] var3 = Arrays.copyOf(p1, p0);
        new Object().b = var3;
        new Object().c = p1;
        new Object().d = p2;
        Arrays.sort(var3);
        return;
    }

    public static j$g a(Bundle p0) {
        int var1 = p0.getInt(j$g.e, -1);
        int[] var2 = p0.getIntArray(j$g.f);
        int var3 = p0.getInt(j$g.g, -1);
        if (var1 < 0) {
            // jump to target [offset 6]
        }
        if (var3 < 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        Object var11 = a.e(var2);
        new j$g(var1, var2, var3);
        return new j$g(var1, var2, var3);
    }

    public Bundle b() {
        new Bundle();
        new Bundle().putInt(j$g.e, this.a);
        new Bundle().putIntArray(j$g.f, this.b);
        new Bundle().putInt(j$g.g, this.d);
        return new Bundle();
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 36]
        }
        Class var8 = p0.getClass();
        if (j$g.class == var8) {
            // jump to target [offset 3]
        }
        if (this.a != p0.a) {
            // jump to target [offset 19]
        }
        boolean var15 = Arrays.equals(this.b, p0.b);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 9]
        }
        if (this.d != p0.d) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = Arrays.hashCode(this.b);
        return var1;
    }
}
