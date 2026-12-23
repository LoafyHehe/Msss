// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

public final class q implements Runnable {

    public final Object X;
    public final byte q;

    public q(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final void run() {
        g.Y4(this.X);
        return;
        this.X.a.b();
        return;
        if ((this.X.q0.q instanceof a$b) == null || (this.X.q0.q instanceof a$b) == 0) {
            // jump to target [offset 4]
        }
        Object var8 = this.X.X.b.a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if ((var8 instanceof String) == null || (var8 instanceof String) == 0) {
            // jump to target [offset 5]
        }
        g var12 = g.e();
        Class var13 = var12.getClass();
        if (0 == null || 0 == 0) {
            // jump to target [offset 266]
        }
        int var17 = 0.length();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 4]
        }
        c var21 = this.X.X.d.a(this.X.q, 0, this.X.n0);
        this.X.r0 = var21;
        if (var21 != null && var21 != 0) {
            // jump to target [offset 24]
        }
        var12.a(b.a, "No worker to delegate to.");
        Class var27 = this.X.q0.getClass();
        new c$a$a();
        boolean var29 = this.X.q0.i(new c$a$a());
        y var30 = y.c(this.X.q0.q);
        Class var31 = var30.getClass();
        a0 var32 = var30.c.t();
        String var33 = this.X.q0.X.a.toString();
        Class var34 = var33.getClass();
        z var35 = var32.p(var33);
        if (var35 != null && var35 != 0) {
            // jump to target [offset 19]
        }
        Class var39 = this.X.q0.q0.getClass();
        new c$a$a();
        boolean var41 = this.X.q0.q0.i(new c$a$a());
        Class var42 = var30.j.getClass();
        new d(var30.j, this.X.q0.q0);
        List var44 = c.j(var35);
        new d(var30.j, this.X.q0.q0).d(var44);
        String var46 = this.X.q0.q0.X.a.toString();
        Class var47 = var46.getClass();
        boolean var48 = new d(var30.j, this.X.q0.q0).c(var46);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 99]
        }
        String var52 = "Constraints met for delegate ".concat(new c$a$a());
        var12.a(b.a, var52);
        Class var54 = this.X.q0.q0.r0.getClass();
        c var55 = this.X.q0.q0.r0.c();
        Class var56 = var55.getClass();
        new a(this.X.q0.q0, var55, 0);
        var55.c(new a(this.X.q0.q0, var55, 0), this.X.q0.q0.X.c);
        String var59 = e.b("Delegated worker ", new c$a$a(), " threw exception in startWork.");
        var12.b(b.a, var59, var55);
        if (this.X.q0.q0.p0 == null || this.X.q0.q0.p0 == 0) {
            // jump to target [offset 23]
        }
        var12.a(b.a, "Constraints were unmet, Retrying.");
        Class var65 = this.X.q0.q0.q0.getClass();
        new c$a$b();
        boolean var67 = this.X.q0.q0.q0.i(new c$a$b());
        Class var68 = this.X.q0.q0.q0.q0.getClass();
        new c$a$a();
        boolean var70 = this.X.q0.q0.q0.q0.i(new c$a$a());
        throw this.X.q0.q0.q0.q0;
        new StringBuilder("Constraints not met for delegate ");
        StringBuilder var73 = new StringBuilder("Constraints not met for delegate ").append(this.X.q0.q0.o0);
        StringBuilder var74 = new StringBuilder("Constraints not met for delegate ").append(". Requesting retry.");
        String var75 = new StringBuilder("Constraints not met for delegate ").toString();
        new c$a$a().a(b.a, var75);
        Class var77 = this.X.q0.q0.q0.q0.q0.getClass();
        new c$a$b();
        boolean var79 = this.X.q0.q0.q0.q0.q0.i(new c$a$b());
        new c$a$a().c(b.a, "No worker to delegate to.");
        Class var81 = this.X.q0.q0.q0.q0.q0.q0.getClass();
        new c$a$a();
        boolean var83 = this.X.q0.q0.q0.q0.q0.q0.i(new c$a$a());
        return;
        this.X.d();
        return;
    }
}
