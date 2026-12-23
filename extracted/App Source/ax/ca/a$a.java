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
        super();
        if (p0 != null) {
            boolean var1 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", p0);
            if (var1) {
                this.a = p0;
                this.b = s2.c;
                this.c = false;
                this.d = null;
                this.e = false;
                this.f = null;
                this.g = false;
                return;
            }
            g.l("String 'path' does not match pattern");
            throw 0;
        }
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public a a() {
        a var1 = new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        return var1;
    }

    public a$a b(Boolean p0) {
        if (p0 != null) {
            boolean var1 = p0.booleanValue();
            this.c = var1;
            return this;
        }
        this.c = false;
        return this;
    }

    public a$a c(Date p0) {
        Date var1 = d.b(p0);
        this.d = var1;
        return this;
    }

    public a$a d(s2 p0) {
        if (p0 != null) {
            this.b = p0;
            return this;
        }
        this.b = s2.c;
        return this;
    }
}
