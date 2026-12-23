// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.h;

class n implements s {

    private n$a X;
    private h Y;
    private int Z;
    private boolean n0;
    private final s o0;
    private final boolean q;

    public n(s p0, boolean p1) {
        new Object();
        Object var2 = h.d(p0);
        new Object().o0 = var2;
        new Object().q = p1;
        return;
    }

    public void a() {
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 31]
        }
        Looper var4 = Looper.getMainLooper();
        Looper var5 = Looper.myLooper();
        boolean var6 = var4.equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 9]
        }
        this.Z = this.Z;
        return;
        new IllegalThreadStateException("Must call acquire on the main thread");
        throw new IllegalThreadStateException("Must call acquire on the main thread");
        d.u("Cannot acquire a recycled resource");
        return;
    }

    public Class b() {
        Class var1 = this.o0.b();
        return var1;
    }

    public boolean c() {
        return this.q;
    }

    public void d() {
        if (this.Z <= 0) {
            // jump to target [offset 40]
        }
        Looper var4 = Looper.getMainLooper();
        Looper var5 = Looper.myLooper();
        boolean var6 = var4.equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 18]
        }
        this.Z = this.Z;
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 9]
        }
        this.X.c(this.Y, this);
        return;
        new IllegalThreadStateException("Must call release on the main thread");
        throw new IllegalThreadStateException("Must call release on the main thread");
        d.u("Cannot release a recycled or not yet acquired resource");
        return;
    }

    public void e(h p0, n$a p1) {
        this.Y = p0;
        this.X = p1;
        return;
    }

    public Object get() {
        Object var1 = this.o0.get();
        return var1;
    }

    public int getSize() {
        int var1 = this.o0.getSize();
        return var1;
    }

    public void recycle() {
        if (this.Z > 0) {
            // jump to target [offset 21]
        }
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 11]
        }
        this.n0 = 1;
        this.o0.recycle();
        return;
        d.u("Cannot recycle a resource that has already been recycled");
        return;
        d.u("Cannot recycle a resource while it is still acquired");
        return;
    }

    public String toString() {
        new StringBuilder("EngineResource{isCacheable=");
        StringBuilder var2 = new StringBuilder("EngineResource{isCacheable=").append(this.q);
        StringBuilder var3 = new StringBuilder("EngineResource{isCacheable=").append(", listener=");
        StringBuilder var4 = new StringBuilder("EngineResource{isCacheable=").append(this.X);
        StringBuilder var5 = new StringBuilder("EngineResource{isCacheable=").append(", key=");
        StringBuilder var6 = new StringBuilder("EngineResource{isCacheable=").append(this.Y);
        StringBuilder var7 = new StringBuilder("EngineResource{isCacheable=").append(", acquired=");
        StringBuilder var8 = new StringBuilder("EngineResource{isCacheable=").append(this.Z);
        StringBuilder var9 = new StringBuilder("EngineResource{isCacheable=").append(", isRecycled=");
        StringBuilder var10 = new StringBuilder("EngineResource{isCacheable=").append(this.n0);
        StringBuilder var11 = new StringBuilder("EngineResource{isCacheable=").append(", resource=");
        StringBuilder var12 = new StringBuilder("EngineResource{isCacheable=").append(this.o0);
        StringBuilder var13 = new StringBuilder("EngineResource{isCacheable=").append(125);
        String var14 = new StringBuilder("EngineResource{isCacheable=").toString();
        return var14;
    }
}
