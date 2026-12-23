// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class m1$a {

    protected final String a;
    protected p1 b;
    protected r1 c;
    protected q1 d;

    public m1$a(String p0) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 31]
        }
        boolean var5 = Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 17]
        }
        new Object().a = p0;
        new Object().b = p1.q;
        new Object().c = r1.X;
        new Object().d = q1.q;
        return;
        g.l("String 'path' does not match pattern");
        throw 0;
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public m1 a() {
        new m1(this.a, this.b, this.c, this.d);
        return new m1(this.a, this.b, this.c, this.d);
    }

    public m1$a b(p1 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.b = p0;
        return this;
        this.b = p1.q;
        return this;
    }

    public m1$a c(r1 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.c = p0;
        return this;
        this.c = r1.X;
        return this;
    }
}
