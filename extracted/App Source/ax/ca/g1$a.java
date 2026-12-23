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
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 25]
        }
        int var5 = p0.length();
        if (var5 > 1000) {
            // jump to target [offset 11]
        }
        new Object().a = p0;
        new Object().b = 0;
        new Object().c = 0;
        new Object().d = 0;
        return;
        g.l("String 'query' is longer than 1000");
        throw 0;
        g.l("Required value for 'query' is null");
        throw 0;
    }

    public g1 a() {
        new g1(this.a, this.b, this.c, this.d);
        return new g1(this.a, this.b, this.c, this.d);
    }

    public g1$a b(e1 p0) {
        this.b = p0;
        return this;
    }
}
