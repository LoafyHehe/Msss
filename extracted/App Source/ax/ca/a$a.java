// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.Date;
import java.util.List;

public class a$a {

    protected final String a;
    protected s2 b;
    protected boolean c;
    protected Date d;
    protected boolean e;
    protected List f;
    protected boolean g;

    public a$a(String p0) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 34]
        }
        boolean var5 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 20]
        }
        new Object().a = p0;
        new Object().b = s2.c;
        new Object().c = 0;
        new Object().d = 0;
        new Object().e = 0;
        new Object().f = 0;
        new Object().g = 0;
        return;
        g.l("String 'path' does not match pattern");
        throw 0;
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public a a() {
        new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }

    public a$a b(Boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        boolean var4 = p0.booleanValue();
        this.c = var4;
        return this;
        this.c = 0;
        return this;
    }

    public a$a c(Date p0) {
        Date var1 = d.b(p0);
        this.d = var1;
        return this;
    }

    public a$a d(s2 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.b = p0;
        return this;
        this.b = s2.c;
        return this;
    }
}
