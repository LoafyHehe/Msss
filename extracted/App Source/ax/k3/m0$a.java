// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.m0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

public final class m0$a {

    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;

    public m0$a(int p0, byte[] p1, int p2, int p3) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 42]
        }
        Class var8 = p0.getClass();
        if (m0$a.class == var8) {
            // jump to target [offset 3]
        }
        if (this.a != p0.a) {
            // jump to target [offset 25]
        }
        if (this.c != p0.c) {
            // jump to target [offset 19]
        }
        if (this.d != p0.d) {
            // jump to target [offset 13]
        }
        boolean var21 = Arrays.equals(this.b, p0.b);
        if (var21 == null || var21 == 0) {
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
