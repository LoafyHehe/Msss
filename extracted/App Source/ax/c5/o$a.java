// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.o$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;

public abstract class o$a {

    public o$a() {
        new Object();
        return;
    }

    private boolean f(o$a p0) {
        Object var1 = this.b();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        Object var5 = p0.b();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        Object var9 = p0.b();
        boolean var10 = 0.equals(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 13]
        }
        int var14 = this.a();
        int var15 = p0.a();
        if (var14 != var15) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public abstract int a();

    public abstract Object b();

    public boolean c() {
        Object var1 = this.b();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean d(MotionEvent p0) {
        return 0;
    }

    public boolean e(MotionEvent p0) {
        return 0;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof o$a) == null || (p0 instanceof o$a) == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = this.f(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.a();
        return var1;
    }
}
