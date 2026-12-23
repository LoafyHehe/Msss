// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;

public abstract class o {

    public o() {
        new Object();
        return;
    }

    private static boolean c(o$a p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        Object var4 = p0.b();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public abstract o$a a(MotionEvent p0);

    public final int b(MotionEvent p0) {
        o$a var1 = this.a(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        int var5 = var1.a();
        return var5;
        return -1;
    }

    public final boolean d(MotionEvent p0) {
        boolean var1 = this.e(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        o$a var5 = this.a(p0);
        boolean var6 = var5.d(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final boolean e(MotionEvent p0) {
        int var1 = this.b(p0);
        if (var1 == -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean f(MotionEvent p0) {
        boolean var1 = this.e(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        o$a var5 = this.a(p0);
        boolean var6 = o.c(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
