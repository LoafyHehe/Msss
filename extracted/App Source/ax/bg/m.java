// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bg.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bg;

public final class m implements Runnable {

    public final Object X;
    public final Object Y;
    public final Object Z;
    public final byte q;

    public m(Object p0, Object p1, Object p2, byte p3) {
        this.q = p3;
        this.X = p0;
        this.Y = p1;
        this.Z = p2;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        g var1 = a.a(this.X.a);
        if (var1 != null) {
            var1.a.e = this.Z;
            e var2 = new e(this.Y, this.Z);
            var1.a.a(var2);
            throw var4;
        }
        RuntimeException var5 = new RuntimeException("EmojiCompat font provider not available on this device.");
        throw var5;
        this.Y.a(var3);
        this.Z.shutdown();
        return;
        this.X.accept(this.Y, this.Z);
        return;
        q1.N(this.X, this.Y, this.Z);
        return;
        i var6 = new i(this.Y, this.Z, 1);
        this.X.q.execute(var6);
        return;
    }
}
