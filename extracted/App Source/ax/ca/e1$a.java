// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.e1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.List;

public class e1$a {

    protected String a;
    protected long b;
    protected f1 c;
    protected w d;
    protected boolean e;
    protected List f;
    protected List g;
    protected String h;

    public e1$a() {
        super();
        this.a = null;
        this.b = 100L;
        this.c = null;
        this.d = w.q;
        this.e = false;
        this.f = null;
        this.g = null;
        this.h = null;
        return;
    }

    public e1 a() {
        e1 var1 = new e1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        return var1;
    }

    public e1$a b(Boolean p0) {
        if (p0 != null) {
            boolean var1 = p0.booleanValue();
            this.e = var1;
            return this;
        }
        this.e = false;
        return this;
    }

    public e1$a c(Long p0) {
        long var1 = p0.longValue();
        if (Long.compare(var1, 1L) >= 0) {
            long var2 = p0.longValue();
            if (Long.compare(var2, 1000L) <= 0) {
                long var3 = p0.longValue();
                this.b = var3;
                return this;
            }
            g.l("Number 'maxResults' is larger than 1000L");
            return null;
        }
        g.l("Number 'maxResults' is smaller than 1L");
        return null;
    }

    public e1$a d(String p0) {
        if (p0 != null) {
            boolean var1 = Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", p0);
            if (!(var1)) {
                g.l("String 'path' does not match pattern");
                return null;
            }
        }
        this.a = p0;
        return this;
    }
}
