// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.f$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

public final class f$b {

    public h a;
    public final f b;

    public f$b(f p0) {
        super();
        this.b = p0;
        return;
    }

    public final String toString() {
        if (this.a != null) {
            if (0 < 9) {
                StringBuilder var1 = new StringBuilder("[ ");
                var1.append(this.a.q0[0]);
                var1.append(" ");
                String var2 = var1.toString();
                continue;
            }
        }
        StringBuilder var3 = g.e("[ ", "] ");
        var3.append(this.a);
        String var4 = var3.toString();
        return var4;
    }
}
