// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.jm.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.jm;

import java.util.Set;

public class b {

    static Set k;
    String a;
    String b;
    Object c;
    Object d;
    Throwable e;
    int f;
    boolean g;
    boolean h;
    boolean i;
    boolean j;

    static {
        new HashSet();
        b.k = new HashSet();
        return;
    }

    public b(a p0) {
        new Object();
        new Object().a = "DEBUG";
        new Object().b = "UNNAMED";
        new Object().c = "";
        new Object().d = 0;
        new Object().e = 0;
        new Object().f = 0;
        new Object().g = 0;
        new Object().h = 1;
        new Object().i = 0;
        new Object().j = 1;
        b var12 = new Object().k();
        return;
    }

    private b k() {
        return this;
    }

    public b a(String p0) {
        this.c = p0;
        return this;
    }

    public b b(String p0) {
        b var1 = this.e(p0);
        b var2 = var1.m("CRITICAL");
        return var2;
        var2.printStackTrace();
        return this;
    }

    public b c(String p0) {
        b var1 = this.e(p0);
        b var2 = var1.m("DEBUG");
        return var2;
        return this;
    }

    public b d(String p0) {
        b var1 = this.e(p0);
        b var2 = var1.m("ERROR");
        return var2;
        var2.printStackTrace();
        return this;
    }

    public b e(String p0) {
        this.b = p0;
        return this;
    }

    public b f() {
        this.g = 1;
        return this;
    }

    public b g(Object p0) {
        this.d = p0;
        return this;
    }

    public void h() {
        return;
    }

    public void i(boolean p0) {
        this.j = p0;
        return;
    }

    public b j() {
        new Throwable("STACKTRACE");
        this.e = new Throwable("STACKTRACE");
        this.f = 1;
        return this;
    }

    public b l(Throwable p0) {
        this.e = p0;
        this.f = 0;
        return this;
    }

    public b m(String p0) {
        this.a = p0;
        return this;
    }

    public b n(String p0) {
        b var1 = this.e(p0);
        b var2 = var1.m("WARNING");
        return var2;
        var2.printStackTrace();
        return this;
    }
}
