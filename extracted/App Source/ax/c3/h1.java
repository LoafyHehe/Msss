// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.h1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.util.SparseArray;
import ax.m2.j;

final class h1 {

    private int a;
    private final SparseArray b;
    private final j c;

    public h1(j p0) {
        new Object();
        new SparseArray();
        new Object().b = new SparseArray();
        new Object().c = p0;
        new Object().a = -1;
        return;
    }

    public void a(int p0, Object p1) {
        if (this.a != -1) {
            // jump to target [offset 18]
        }
        int var4 = this.b.size();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        this.a = 0;
        int var10 = this.b.size();
        if (var10 <= 0) {
            // jump to target [offset 37]
        }
        int var14 = this.b.size();
        int var15 = this.b.keyAt(var14);
        if (p0 < var15) {
            // jump to target [offset 3]
        }
        a.a(1);
        if (var15 != p0) {
            // jump to target [offset 18]
        }
        int var23 = this.b.size();
        Object var24 = this.b.valueAt(var23);
        this.c.accept(var24);
        this.b.append(p0, p1);
        return;
    }

    public void b() {
        int var1 = this.b.size();
        if (0 >= var1) {
            // jump to target [offset 16]
        }
        Object var5 = this.b.valueAt(0);
        this.c.accept(var5);
        this.a = -1;
        this.b.clear();
        return;
    }

    public void c(int p0) {
        int var1 = this.b.size();
        if (var1 < 0) {
            // jump to target [offset 29]
        }
        int var5 = this.b.keyAt(var1);
        if (p0 >= var5) {
            // jump to target [offset 21]
        }
        Object var9 = this.b.valueAt(var1);
        this.c.accept(var9);
        this.b.removeAt(var1);
        int var12 = this.b.size();
        if (var12 <= 0) {
            // jump to target [offset 17]
        }
        int var16 = this.b.size();
        int var17 = Math.min(this.a, var16);
        this.a = -1;
        return;
    }

    public void d(int p0) {
        int var1 = this.b.size();
        if (0 >= var1) {
            // jump to target [offset 38]
        }
        int var5 = this.b.keyAt(r2);
        if (p0 < var5) {
            // jump to target [offset 28]
        }
        Object var9 = this.b.valueAt(0);
        this.c.accept(var9);
        this.b.removeAt(0);
        if (this.a <= 0) {
            // jump to target [offset 6]
        }
        this.a = this.a;
        return;
    }

    public Object e(int p0) {
        if (this.a != -1) {
            // jump to target [offset 5]
        }
        this.a = 0;
        if (this.a <= 0) {
            // jump to target [offset 17]
        }
        int var8 = this.b.keyAt(this.a);
        if (p0 >= var8) {
            // jump to target [offset 9]
        }
        this.a = this.a;
        int var13 = this.b.size();
        if (this.a >= var13) {
            // jump to target [offset 21]
        }
        int var17 = this.b.keyAt(this.a);
        if (p0 < var17) {
            // jump to target [offset 9]
        }
        this.a = this.a;
        Object var22 = this.b.valueAt(this.a);
        return var22;
    }

    public Object f() {
        int var1 = this.b.size();
        Object var2 = this.b.valueAt(var1);
        return var2;
    }

    public boolean g() {
        int var1 = this.b.size();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
