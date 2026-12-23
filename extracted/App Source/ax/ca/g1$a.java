// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class g1$a {

    protected final String a;
    protected e1 b;
    protected b1 c;
    protected Boolean d;

    public g1$a(String p0) {
        super();
        if (p0 != null) {
            int var1 = p0.length();
            if (var1 <= 1000) {
                this.a = p0;
                this.b = null;
                this.c = null;
                this.d = null;
                return;
            }
            g.l("String 'query' is longer than 1000");
            throw 0;
        }
        g.l("Required value for 'query' is null");
        throw 0;
    }

    public g1 a() {
        g1 var1 = new g1(this.a, this.b, this.c, this.d);
        return var1;
    }

    public g1$a b(e1 p0) {
        this.b = p0;
        return this;
    }
}
