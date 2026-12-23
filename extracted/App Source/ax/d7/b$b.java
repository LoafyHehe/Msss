// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

public final class b$b {

    public static final b$b d;
    public final String a;
    public final String b;
    public final boolean c;

    static {
        b$b var1 = new b$b(null, null, false);
        b$b.d = var1;
        return;
    }

    public b$b(String p0, String p1) {
        this(p0, p1, true);
        return;
    }

    private b$b(String p0, String p1, boolean p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        return;
    }

    public b$b(String p0, String p1, boolean p2, b$a p3) {
        this(p0, p1, p2);
        return;
    }

    public boolean a() {
        if (this.a == null) {
            if (this.b == null) {
                if (!this.c) {
                    return true;
                }
            }
        }
        return false;
    }
}
