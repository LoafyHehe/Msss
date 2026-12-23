// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c0.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c0;

public final class b {

    public Object a;
    public d b;
    public e c;
    public boolean d;

    public b() {
        super();
        a var2 = new a();
        this.c = var2;
        return;
    }

    public final void finalize() {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 34]
        }
        boolean var4 = this.b.X.isDone();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 26]
        }
        StringBuilder var8 = new StringBuilder("The completer object was garbage collected - this future would otherwise never complete. The tag was: ");
        StringBuilder var9 = var8.append(this.a);
        String var10 = var8.toString();
        Throwable var11 = new Throwable(var10);
        boolean var12 = this.b.X.p(var11);
        if (this.d != null && this.d != 0) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 6]
        }
        boolean var19 = this.c.o(0);
        return;
    }
}
