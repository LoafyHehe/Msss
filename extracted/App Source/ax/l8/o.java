// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.a;
import ax.i8.h;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.List;

public final class o extends Exception {

    private static final StackTraceElement[] n0;
    private h X;
    private a Y;
    private Class Z;
    private final List q;

    static {
        o.n0 = new StackTraceElement[0];
        return;
    }

    public o(String p0) {
        new o(p0, Collections.EMPTY_LIST);
        return;
    }

    public o(String p0, Exception p1) {
        List var1 = Collections.singletonList(p1);
        new o(p0, var1);
        return;
    }

    public o(String p0, List p1) {
        new Exception(p0);
        new Exception(p0).setStackTrace(o.n0);
        new Exception(p0).q = p1;
        return;
    }

    private void a(Exception p0, List p1) {
        if ((p0 instanceof o) == null || (p0 instanceof o) == 0) {
            // jump to target [offset 29]
        }
        List var4 = p0.e();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 12]
        }
        Object var10 = var5.next();
        this.a(var10, p1);
        return;
        boolean var13 = p1.add(var5);
        return;
    }

    private static void b(List p0, Appendable p1) {
        o.c(p0, p1);
        return;
        g.j(p0);
        return;
    }

    private static void c(List p0, Appendable p1) {
        int var1 = p0.size();
        if (0 >= var1) {
            // jump to target [offset 58]
        }
        Appendable var5 = p1.append("Cause (");
        String var6 = String.valueOf(r3);
        Appendable var7 = var5.append(var6);
        Appendable var8 = var7.append(" of ");
        String var9 = String.valueOf(var1);
        Appendable var10 = var8.append(var9);
        Appendable var11 = var10.append("): ");
        Object var12 = p0.get(0);
        if ((var12 instanceof o) == null || (var12 instanceof o) == 0) {
            // jump to target [offset 8]
        }
        var12.h(p1);
        o.d(var12, p1);
        return;
    }

    private static void d(Exception p0, Appendable p1) {
        Class var1 = p0.getClass();
        String var2 = var1.toString();
        Appendable var3 = p1.append(var2);
        Appendable var4 = var3.append(": ");
        String var5 = p0.getMessage();
        Appendable var6 = var4.append(var5);
        Appendable var7 = var6.append(10);
        return;
        g.j(p0);
        return;
    }

    private void h(Appendable p0) {
        o.d(this, p0);
        List var2 = this.e();
        new o$a(p0);
        o.b(var2, new o$a(p0));
        return;
    }

    public List e() {
        return this.q;
    }

    public List f() {
        new ArrayList();
        this.a(this, new ArrayList());
        return new ArrayList();
    }

    public Throwable fillInStackTrace() {
        return this;
    }

    public void g(String p0) {
        List var1 = this.f();
        int var2 = var1.size();
        if (0 >= var2) {
            // jump to target [offset 42]
        }
        new StringBuilder("Root cause (");
        StringBuilder var7 = new StringBuilder("Root cause (").append("Root cause (");
        StringBuilder var8 = new StringBuilder("Root cause (").append(" of ");
        StringBuilder var9 = new StringBuilder("Root cause (").append(var2);
        StringBuilder var10 = new StringBuilder("Root cause (").append(")");
        String var11 = new StringBuilder("Root cause (").toString();
        Object var12 = var1.get(0);
        int var13 = Log.i(p0, var11, var12);
        return;
    }

    public String getMessage() {
        new StringBuilder();
        String var2 = super.getMessage();
        StringBuilder var3 = new StringBuilder().append(var2);
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 17]
        }
        new StringBuilder(", ");
        StringBuilder var8 = new StringBuilder(", ").append(this.Z);
        String var9 = new StringBuilder(", ").toString();
        StringBuilder var10 = new StringBuilder().append("");
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 17]
        }
        new StringBuilder(", ");
        StringBuilder var15 = new StringBuilder(", ").append(this.Y);
        String var16 = new StringBuilder(", ").toString();
        StringBuilder var17 = new StringBuilder().append("");
        if (this.X == null || this.X == 0) {
            // jump to target [offset 16]
        }
        new StringBuilder(", ");
        StringBuilder var22 = new StringBuilder(", ").append(this.X);
        String var23 = new StringBuilder(", ").toString();
        StringBuilder var24 = new StringBuilder().append(var23);
        String var25 = new StringBuilder().toString();
        return var25;
    }

    public void i(h p0, a p1) {
        this.j(p0, p1, 0);
        return;
    }

    public void j(h p0, a p1, Class p2) {
        this.X = p0;
        this.Y = p1;
        this.Z = p2;
        return;
    }

    public void printStackTrace() {
        this.printStackTrace(System.err);
        return;
    }

    public void printStackTrace(PrintStream p0) {
        this.h(p0);
        return;
    }

    public void printStackTrace(PrintWriter p0) {
        this.h(p0);
        return;
    }
}
