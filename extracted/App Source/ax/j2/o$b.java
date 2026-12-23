// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.o$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.util.SparseBooleanArray;

public final class o$b {

    private final SparseBooleanArray a;
    private boolean b;

    public o$b() {
        new Object();
        new SparseBooleanArray();
        new Object().a = new SparseBooleanArray();
        return;
    }

    public o$b a(int p0) {
        a.g(this.b);
        this.a.append(p0, 1);
        return this;
    }

    public o$b b(o p0) {
        int var1 = p0.d();
        if (0 >= var1) {
            // jump to target [offset 12]
        }
        int var5 = p0.c(0);
        o$b var6 = this.a(var5);
        return this;
    }

    public o$b c(int[] p0) {
        if (0 >= r0) {
            // jump to target [offset 10]
        }
        o$b var4 = this.a(p0[idx]);
        return this;
    }

    public o$b d(int p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        o$b var4 = this.a(p0);
        return var4;
        return this;
    }

    public o e() {
        a.g(this.b);
        this.b = 1;
        new o(this.a, 0);
        return new o(this.a, 0);
    }
}
