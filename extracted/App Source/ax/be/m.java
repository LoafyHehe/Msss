// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.be.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.be;

public final class m implements Runnable {

    public final Object X;
    public final byte q;

    public m(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final void run() {
        this.X.t();
        return;
        b.d(this.X);
        return;
        this.X.c(0);
        return;
        long var7 = SystemClock.uptimeMillis();
        long var8 = SystemClock.uptimeMillis();
        int var9 = this.X.c.a.b.size();
        if (0 >= var9) {
            // jump to target [offset 39]
        }
        Object var13 = this.X.c.a.b.get(0);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        Object var17 = this.X.c.a.a.get(var13);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        long var21 = var17.longValue();
        if (r13 >= 0) {
            // jump to target [offset 8]
        }
        Object var25 = this.X.c.a.a.remove(var13);
        boolean var26 = var13.a(var7, r4);
        if (this.X.c.a.f == null || this.X.c.a.f == 0) {
            // jump to target [offset 40]
        }
        int var30 = this.X.c.a.b.size();
        if (var30 < 0) {
            // jump to target [offset 14]
        }
        Object var34 = this.X.c.a.b.get(var30);
        if (var34 != null && var34 != 0) {
            // jump to target [offset 5]
        }
        Object var38 = this.X.c.a.b.remove(var30);
        int var39 = this.X.c.a.b.size();
        if (var39 != null && var39 != 0) {
            // jump to target [offset 13]
        }
        if (Build$VERSION.SDK_INT < 33) {
            // jump to target [offset 7]
        }
        boolean var46 = this.X.c.a.h.a();
        this.X.c.a.f = 0;
        int var48 = this.X.c.a.b.size();
        if (var48 <= 0) {
            // jump to target [offset 16]
        }
        new c(this.X.c.a.d);
        this.X.c.a.e.a.postFrameCallback(new c(this.X.c.a.d));
        return;
        33.c1();
        return;
        k.a(33);
        return;
        Context var59 = 33.getContext();
        Object var60 = b.d(var59, InputMethodManager.class);
        boolean var61 = var60.showSoftInput(33, this.X.c.a.e.a);
        return;
    }
}
