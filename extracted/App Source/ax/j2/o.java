// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.util.SparseBooleanArray;

public final class o {

    private final SparseBooleanArray a;

    private o(SparseBooleanArray p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public o(SparseBooleanArray p0, o$a p1) {
        new o(p0);
        return;
    }

    public boolean a(int p0) {
        boolean var1 = this.a.get(p0);
        return var1;
    }

    public boolean b(int[] p0) {
        if (0 >= r0) {
            // jump to target [offset 15]
        }
        boolean var4 = this.a(p0[idx]);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int c(int p0) {
        int var1 = this.d();
        int var2 = a.c(p0, 0, var1);
        int var3 = this.a.keyAt(p0);
        return var3;
    }

    public int d() {
        int var1 = this.a.size();
        return var1;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof o) != null && (p0 instanceof o) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (Build$VERSION.SDK_INT >= 24) {
            // jump to target [offset 35]
        }
        int var12 = this.d();
        int var13 = p0.d();
        if (var12 == var13) {
            // jump to target [offset 3]
        }
        return 0;
        int var18 = this.d();
        if (0 >= var18) {
            // jump to target [offset 16]
        }
        int var22 = this.c(0);
        int var23 = p0.c(0);
        if (var22 == var23) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        boolean var29 = this.a.equals(p0.a);
        return var29;
    }

    public int hashCode() {
        if (Build$VERSION.SDK_INT >= 24) {
            // jump to target [offset 24]
        }
        int var4 = this.d();
        int var5 = this.d();
        if (0 >= var5) {
            // jump to target [offset 12]
        }
        int var9 = this.c(0);
        return var4;
        int var11 = this.a.hashCode();
        return var11;
    }
}
