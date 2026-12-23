// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.o$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;

public abstract class o$a {

    public o$a() {
        super();
        return;
    }

    private boolean f(o$a p0) {
        Object var1 = this.b();
        if (var1 == null) {
            Object var2 = p0.b();
            if (var2 == null) {
            } else {
                Object var3 = p0.b();
                boolean var4 = var1.equals(var3);
            }
        }
        if (var4) {
            int var5 = this.a();
            int var6 = p0.a();
            if (var5 == var6) {
                return true;
            }
        }
        return false;
    }

    public abstract int a();

    public abstract Object b();

    public boolean c() {
        Object var1 = this.b();
        if (var1 != null) {
            return true;
        }
        return false;
    }

    public boolean d(MotionEvent p0) {
        return false;
    }

    public boolean e(MotionEvent p0) {
        return false;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof o$a)) {
            boolean var1 = this.f(p0);
            if (var1) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int var1 = this.a();
        return (var1 >>> var1);
    }
}
