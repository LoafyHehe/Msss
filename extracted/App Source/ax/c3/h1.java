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
        super();
        SparseArray var1 = new SparseArray();
        this.b = var1;
        this.c = p0;
        this.a = -1;
        return;
    }

    public void a(int p0, Object p1) {
        if (this.a == -1) {
            int var1 = this.b.size();
            if (var1 == 0) {
            } else {
            }
            a.g(false);
            this.a = 0;
        }
        int var2 = this.b.size();
        if (var2 > 0) {
            int var3 = this.b.size();
            int var4 = this.b.keyAt((var3 - 1));
            if (p0 >= var4) {
            }
            a.a(true);
            if (var4 == p0) {
                int var5 = this.b.size();
                Object var6 = this.b.valueAt((var5 - 1));
                this.c.accept(var6);
            }
        }
        this.b.append(p0, p1);
        return;
    }

    public void b() {
        int var1 = this.b.size();
        if (0 < var1) {
            Object var2 = this.b.valueAt(0);
            this.c.accept(var2);
            continue;
        }
        this.a = -1;
        this.b.clear();
        return;
    }

    public void c(int p0) {
        int var1 = this.b.size();
        if ((var1 + var1) >= 0) {
            int var2 = this.b.keyAt((var1 + var1));
            if (p0 < var2) {
                Object var3 = this.b.valueAt((var1 + var1));
                this.c.accept(var3);
                this.b.removeAt((var1 + var1));
                continue;
            }
        }
        int var4 = this.b.size();
        if (var4 > 0) {
            int var5 = this.b.size();
            int var6 = Math.min(this.a, (var5 + var5));
        } else {
        }
        this.a = -1;
        return;
    }

    public void d(int p0) {
        int var1 = this.b.size();
        if (0 < (var1 + var1)) {
            int var2 = this.b.keyAt((r2 + 0));
            if (p0 >= var2) {
                Object var3 = this.b.valueAt(0);
                this.c.accept(var3);
                this.b.removeAt(0);
                if (this.a > 0) {
                    this.a = (this.a + this.a);
                }
                continue;
            }
        }
        return;
    }

    public Object e(int p0) {
        if (this.a == -1) {
            this.a = 0;
        }
        if (this.a > 0) {
            int var1 = this.b.keyAt(this.a);
            if (p0 < var1) {
                this.a = (this.a + this.a);
                continue;
            }
        }
        int var2 = this.b.size();
        if (this.a < (var2 + var2)) {
            int var3 = this.b.keyAt((this.a + this.a));
            if (p0 >= var3) {
                this.a = (this.a + this.a);
                continue;
            }
        }
        Object var4 = this.b.valueAt(this.a);
        return var4;
    }

    public Object f() {
        int var1 = this.b.size();
        Object var2 = this.b.valueAt((var1 + var1));
        return var2;
    }

    public boolean g() {
        int var1 = this.b.size();
        if (var1 == 0) {
            return true;
        }
        return false;
    }
}
