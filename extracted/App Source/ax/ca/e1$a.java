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
        this.a = 0;
        this.b = 100L;
        this.c = 0;
        this.d = w.q;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        return;
    }

    public e1 a() {
        e1 var1 = new e1(this.a, this.b, r3, this.c, this.d, this.e, this.f, this.g, this.h);
        return var1;
    }

    public e1$a b(Boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        boolean var4 = p0.booleanValue();
        this.e = var4;
        return this;
        this.e = 0;
        return this;
    }

    public e1$a c(Long p0) {
        long var1 = p0.longValue();
        if (r5 < 0) {
            // jump to target [offset 25]
        }
        long var5 = p0.longValue();
        if (r5 > 0) {
            // jump to target [offset 9]
        }
        long var9 = p0.longValue();
        this.b = var9;
        return this;
        g.l("Number 'maxResults' is larger than 1000L");
        return 0;
        g.l("Number 'maxResults' is smaller than 1L");
        return 0;
    }

    public e1$a d(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 18]
        }
        boolean var4 = Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        g.l("String 'path' does not match pattern");
        return 0;
        this.a = 0;
        return this;
    }
}
