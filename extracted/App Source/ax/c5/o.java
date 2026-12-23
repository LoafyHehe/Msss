// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;

public abstract class o {

    public o() {
        super();
        return;
    }

    private static boolean c(o$a p0) {
        if (p0 != null) {
            Object var1 = p0.b();
            if (var1 != null) {
                return true;
            }
        }
        return false;
    }

    public abstract o$a a(MotionEvent p0);

    public final int b(MotionEvent p0) {
        o$a var1 = this.a(p0);
        if (var1 != null) {
            int var2 = var1.a();
            return var2;
        }
        return -1;
    }

    public final boolean d(MotionEvent p0) {
        boolean var1 = this.e(p0);
        if (var1) {
            o$a var2 = this.a(p0);
            boolean var3 = var2.d(p0);
            if (var3) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(MotionEvent p0) {
        int var1 = this.b(p0);
        if (var1 != -1) {
            return true;
        }
        return false;
    }

    public boolean f(MotionEvent p0) {
        boolean var1 = this.e(p0);
        if (var1) {
            o$a var2 = this.a(p0);
            boolean var3 = o.c(var2);
            if (var3) {
                return true;
            }
        }
        return false;
    }
}
