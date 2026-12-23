// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c0.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c0;

public final class d$a extends a {

    public final d q0;

    public d$a(d p0) {
        this.q0 = p0;
        super();
        return;
    }

    public final String m() {
        Object var1 = this.q0.q.get();
        if (var1 == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        StringBuilder var2 = new StringBuilder("tag=[");
        var2.append(var1.a);
        var2.append("]");
        String var3 = var2.toString();
        return var3;
    }
}
