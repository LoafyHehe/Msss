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
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        this.X.t();
        return;
        b.d(this.X);
        return;
        this.X.c(false);
        return;
        long var1 = SystemClock.uptimeMillis();
        long var2 = SystemClock.uptimeMillis();
        int var3 = this.X.c.a.b.size();
        if (0 < var3) {
            Object var4 = this.X.c.a.b.get(0);
            if (var4 == null) {
            } else {
                Object var5 = this.X.c.a.a.get(var4);
                if (var5 == null) {
                } else {
                    long var6 = var5.longValue();
                    if (r13 >= 0) { break; }
                    Object var7 = this.X.c.a.a.remove(var4);
                }
                boolean var8 = var4.a(var1, r4);
            }
            continue;
        }
        if (this.X.c.a.f) {
            int var9 = this.X.c.a.b.size();
            if ((var9 - 1) >= 0) {
                Object var10 = this.X.c.a.b.get((var9 - 1));
                if (var10 == null) {
                    Object var11 = this.X.c.a.b.remove((var9 - 1));
                }
                continue;
            }
            int var12 = this.X.c.a.b.size();
            if (var12 == 0) {
                if (Build$VERSION.SDK_INT >= 33) {
                    boolean var13 = this.X.c.a.h.a();
                }
            }
            this.X.c.a.f = false;
        }
        int var14 = this.X.c.a.b.size();
        if (var14 > 0) {
            c var15 = new c(this.X.c.a.d);
            this.X.c.a.e.a.postFrameCallback(var15);
        }
        return;
        33.c1();
        return;
        k.a(33);
        return;
        Context var16 = 33.getContext();
        Object var17 = b.d(var16, InputMethodManager.class);
        boolean var18 = var17.showSoftInput(33, this.X.c.a.e.a);
        return;
    }
}
