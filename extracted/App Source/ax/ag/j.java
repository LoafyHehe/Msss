// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ag.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ag;

public final class j implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public j(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        k$a.f(this.X, this.Y);
        return;
        y0.z0(this.X, this.Y);
        return;
        f0$a.d(this.X, this.Y);
        return;
        Class var1 = this.X.g.getClass();
        boolean var2 = this.X.g.d.d.a("build", this.Y);
        if (this.X.g.a != null) {
            ApplicationInfo var4 = this.X.g.a.getApplicationInfo();
            if ((var4.flags & var4.flags) == 0) {
            } else {
                throw var3;
            }
        }
        int var5 = Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
        return;
        if (this.X.b == null) {
            boolean var6 = this.X.a.add(this.Y);
        } else {
            Object var8 = this.Y.get();
            boolean var9 = this.X.b.add(var8);
            return;
        }
        throw var7;
    }
}
