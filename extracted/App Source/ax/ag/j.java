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
        new Object();
        return;
    }

    public final void run() {
        k$a.f(this.X, this.Y);
        return;
        y0.z0(this.X, this.Y);
        return;
        f0$a.d(this.X, this.Y);
        return;
        Class var7 = this.X.g.getClass();
        boolean var8 = this.X.g.d.d.a("build", this.Y);
        if (this.X.g.a == null || this.X.g.a == 0) {
            // jump to target [offset 14]
        }
        ApplicationInfo var12 = this.X.g.a.getApplicationInfo();
        if (var12.flags != null && var12.flags != 0) {
            // jump to target [offset 3]
        }
        throw "build";
        int var17 = Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", 0);
        return;
        if (this.X.b != null && this.X.b != 0) {
            // jump to target [offset 10]
        }
        boolean var22 = this.X.a.add(this.Y);
        Object var23 = this.Y.get();
        boolean var24 = this.X.b.add(var23);
        return;
        throw var23;
    }
}
