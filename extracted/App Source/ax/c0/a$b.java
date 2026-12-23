// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c0.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c0;

public final class a$b {

    public static final a$b c;
    public static final a$b d;
    public final boolean a;
    public final Throwable b;

    static {
        if (a.Z) {
            a$b.d = null;
            a$b.c = null;
            return;
        }
        a$b var1 = new a$b(false, null);
        a$b.d = var1;
        a$b var2 = new a$b(true, null);
        a$b.c = var2;
        return;
    }

    public a$b(boolean p0, Throwable p1) {
        super();
        this.a = p0;
        this.b = p1;
        return;
    }
}
