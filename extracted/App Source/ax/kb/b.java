// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.kb.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.kb;

public final class b {

    private final String a;

    private b(String p0) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        new Object().a = p0;
        return;
        g.i("name is null");
        throw 0;
    }

    public static b b(String p0) {
        new b(p0);
        return new b(p0);
    }

    public String a() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 4]
        }
        return 1;
        if ((1 instanceof b) != null && (1 instanceof b) != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var9 = this.a.equals(0.a);
        return var9;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        return var1;
    }

    public String toString() {
        new StringBuilder("Encoding{name=\"");
        String var2 = d.e(new StringBuilder("Encoding{name=\""), this.a, "\"}");
        return var2;
    }
}
