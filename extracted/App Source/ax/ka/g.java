// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ka.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ka;

import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;

public abstract class g implements Serializable {

    public static final g X;
    public static final g Y;
    public static final g q;

    static {
        new b("true");
        g.q = new b("true");
        new b("false");
        g.X = new b("false");
        new b("null");
        g.Y = new b("null");
        return;
    }

    public g() {
        new Object();
        return;
    }

    private static String k(String p0) {
        boolean var1 = p0.endsWith(".0");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        String var5 = d.p(2, 0, p0);
        return var5;
    }

    public static g q(Reader p0) {
        new e(p0);
        g var2 = new e(p0).h();
        return var2;
    }

    public static g s(String p0) {
        new e(p0);
        g var2 = new e(p0).h();
        return var2;
        g.j(var2);
        return 0;
    }

    public static g t(float p0) {
        boolean var1 = Float.isInfinite(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 22]
        }
        boolean var5 = Float.isNaN(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 16]
        }
        String var9 = Float.toString(p0);
        String var10 = g.k(var9);
        new c(var10);
        return new c(var10);
        g.l("Infinite and NaN values not permitted in JSON");
        return 0;
    }

    public static g u(int p0) {
        String var1 = Integer.toString(p0, 10);
        new c(var1);
        return new c(var1);
    }

    public static g w(long p0) {
        String var1 = Long.toString(p0, r3, 10);
        new c(var1);
        return new c(var1);
    }

    public static g y(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        return g.Y;
        new f(g.Y);
        return new f(g.Y);
    }

    public void A(Writer p0) {
        new h(p0);
        this.z(new h(p0));
        return;
    }

    public a e() {
        new StringBuilder("Not an array: ");
        String var2 = this.toString();
        StringBuilder var3 = new StringBuilder("Not an array: ").append(var2);
        String var4 = new StringBuilder("Not an array: ").toString();
        new UnsupportedOperationException(var4);
        throw new UnsupportedOperationException(var4);
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    public boolean g() {
        new StringBuilder("Not a boolean: ");
        String var2 = this.toString();
        StringBuilder var3 = new StringBuilder("Not a boolean: ").append(var2);
        String var4 = new StringBuilder("Not a boolean: ").toString();
        new UnsupportedOperationException(var4);
        throw new UnsupportedOperationException(var4);
    }

    public double h() {
        new StringBuilder("Not a number: ");
        String var2 = this.toString();
        StringBuilder var3 = new StringBuilder("Not a number: ").append(var2);
        String var4 = new StringBuilder("Not a number: ").toString();
        new UnsupportedOperationException(var4);
        throw new UnsupportedOperationException(var4);
    }

    public int hashCode() {
        int var1 = super.hashCode();
        return var1;
    }

    public d i() {
        new StringBuilder("Not an object: ");
        String var2 = this.toString();
        StringBuilder var3 = new StringBuilder("Not an object: ").append(var2);
        String var4 = new StringBuilder("Not an object: ").toString();
        new UnsupportedOperationException(var4);
        throw new UnsupportedOperationException(var4);
    }

    public String j() {
        new StringBuilder("Not a string: ");
        String var2 = this.toString();
        StringBuilder var3 = new StringBuilder("Not a string: ").append(var2);
        String var4 = new StringBuilder("Not a string: ").toString();
        new UnsupportedOperationException(var4);
        throw new UnsupportedOperationException(var4);
    }

    public boolean l() {
        return 0;
    }

    public boolean m() {
        return 0;
    }

    public boolean o() {
        return 0;
    }

    public boolean p() {
        return 0;
    }

    public String toString() {
        new StringWriter();
        new h(new StringWriter());
        this.z(new h(new StringWriter()));
        String var4 = new StringWriter().toString();
        return var4;
        g.j(var4);
        return 0;
    }

    public abstract void z(h p0);
}
