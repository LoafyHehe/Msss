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
        new Object();
        return;
    }

    public final void run() {
        g var1 = a.a(this.X.a);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 28]
        }
        var1.a.e = this.Z;
        new e(this.Y, this.Z);
        var1.a.a(new e(this.Y, this.Z));
        throw var1.a;
        new RuntimeException("EmojiCompat font provider not available on this device.");
        throw new RuntimeException("EmojiCompat font provider not available on this device.");
        this.Y.a(new RuntimeException("EmojiCompat font provider not available on this device."));
        this.Z.shutdown();
        return;
        this.X.accept(this.Y, this.Z);
        return;
        q1.N(this.X, this.Y, this.Z);
        return;
        new i(this.Y, this.Z, 1);
        this.X.q.execute(new i(this.Y, this.Z, 1));
        return;
    }
}
