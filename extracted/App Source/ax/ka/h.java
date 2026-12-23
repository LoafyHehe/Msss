// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ka.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ka;

import java.io.Writer;

class h {

    private static final char[] b;
    private static final char[] c;
    private static final char[] d;
    private static final char[] e;
    private static final char[] f;
    private static final char[] g;
    private static final char[] h;
    private static final char[] i;
    protected final Writer a;

    static {
        h.b = new char[2];
        h.c = new char[2];
        h.d = new char[2];
        h.e = new char[2];
        h.f = new char[2];
        h.g = new char[6];
        h.h = new char[6];
        h.i = new char[16];
        return;
    }

    public h(Writer p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    private static char[] a(char p0) {
        if (p0 != 34) {
            // jump to target [offset 5]
        }
        return h.b;
        if (h.b != 92) {
            // jump to target [offset 5]
        }
        return h.c;
        if (h.c != 10) {
            // jump to target [offset 5]
        }
        return h.d;
        if (h.d != 13) {
            // jump to target [offset 5]
        }
        return h.e;
        if (h.e != 9) {
            // jump to target [offset 5]
        }
        return h.f;
        if (h.f != 8232) {
            // jump to target [offset 5]
        }
        return h.g;
        if (h.g != 8233) {
            // jump to target [offset 5]
        }
        return h.h;
        if (h.h < 0) {
            // jump to target [offset 48]
        }
        if (h.h > 31) {
            // jump to target [offset 44]
        }
        array[idx] = 92;
        array[idx] = 117;
        array[idx] = 48;
        array[idx] = 48;
        array[idx] = 48;
        array[idx] = 48;
        array[idx] = h.i[idx];
        array[idx] = h.i[idx];
        return new char[6];
        return 0;
    }

    public void b(String p0) {
        this.a.write(p0);
        return;
    }

    public void c(a p0) {
        this.e();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 18]
        }
        Object var7 = var2.next();
        if (1 != null && 1 != 0) {
            // jump to target [offset 5]
        }
        this.d();
        var7.z(this);
        this.g();
        return;
    }

    public void d() {
        this.a.write(44);
        return;
    }

    public void e() {
        this.a.write(91);
        return;
    }

    public void f() {
        this.a.write(123);
        return;
    }

    public void g() {
        this.a.write(93);
        return;
    }

    public void h() {
        this.a.write(125);
        return;
    }

    public void i() {
        this.a.write(58);
        return;
    }

    public void j(d p0) {
        this.f();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 32]
        }
        Object var7 = var2.next();
        if (1 != null && 1 != 0) {
            // jump to target [offset 5]
        }
        this.k();
        String var12 = var7.a();
        this.l(var12);
        this.i();
        g var15 = var7.b();
        var15.z(this);
        this.h();
        return;
    }

    public void k() {
        this.a.write(44);
        return;
    }

    public void l(String p0) {
        this.a.write(34);
        int var2 = p0.length();
        p0.getChars(0, var2, new char[var2], 0);
        if (0 >= var2) {
            // jump to target [offset 27]
        }
        char[] var7 = h.a(new char[var2][idx]);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 16]
        }
        this.a.write(new char[var2], 0, r6);
        this.a.write(var7);
        this.a.write(new char[var2], this.a, var2);
        this.a.write(34);
        return;
    }
}
