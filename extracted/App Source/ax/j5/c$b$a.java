// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j5.c$b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j5;

public final class c$b$a extends RuntimeException {

    public final Throwable X;
    public final c$b$b q;

    public c$b$a(c$b$b p0, Throwable p1) {
        new RuntimeException(p1);
        new RuntimeException(p1).q = p0;
        new RuntimeException(p1).X = p1;
        return;
    }

    public final Throwable getCause() {
        return this.X;
    }
}
