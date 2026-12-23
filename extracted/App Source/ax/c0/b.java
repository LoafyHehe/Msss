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
        a var1 = new a();
        this.c = var1;
        return;
    }

    public final void finalize() {
        if (this.b != null) {
            boolean var1 = this.b.X.isDone();
            if (!var1) {
                StringBuilder var2 = new StringBuilder("The completer object was garbage collected - this future would otherwise never complete. The tag was: ");
                var2.append(this.a);
                String var3 = var2.toString();
                Throwable var4 = new Throwable(var3);
                boolean var5 = this.b.X.p(var4);
            }
        }
        if (!this.d) {
            if (this.c != null) {
                boolean var6 = this.c.o(null);
            }
        }
        return;
    }
}
