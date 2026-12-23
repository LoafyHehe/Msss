// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import ax.x5.m;
import ax.x5.y;

public abstract class d implements Runnable {

    public final m q;

    public d() {
        new Object();
        new m();
        new Object().q = new m();
        return;
    }

    public static void a(y p0, String p1) {
        a0 var1 = p0.c.t();
        b var2 = p0.c.o();
        new LinkedList();
        boolean var4 = new LinkedList().add(p1);
        boolean var5 = new LinkedList().isEmpty();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 33]
        }
        Object var9 = new LinkedList().remove();
        l var10 = var1.o(var9);
        if (var10 == l.Y) {
            // jump to target [offset 11]
        }
        if (var10 == l.Z) {
            // jump to target [offset 7]
        }
        int var17 = var1.l(l.o0, var9);
        ArrayList var18 = var2.a(var9);
        boolean var19 = new LinkedList().addAll(var18);
        g var20 = g.e();
        new StringBuilder("Processor cancelling ");
        StringBuilder var22 = new StringBuilder("Processor cancelling ").append(p1);
        String var23 = new StringBuilder("Processor cancelling ").toString();
        var20.a(o.v0, var23);
        boolean var25 = p0.f.s0.add(p1);
        Object var26 = p0.f.o0.remove(p1);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 4]
        }
        if (var26 != null && var26 != 0) {
            // jump to target [offset 13]
        }
        Object var33 = p0.f.p0.remove(p1);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 7]
        }
        Object var37 = p0.f.q0.remove(p1);
        boolean var38 = o.d(var33, p1);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        p0.f.l();
        Iterator var43 = p0.e.iterator();
        boolean var44 = var43.hasNext();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 12]
        }
        Object var48 = var43.next();
        var48.d(p1);
        return;
        throw var43;
    }

    public abstract void b();

    public final void run() {
        this.b();
        this.q.a(j.a);
        return;
        new j$a$a(j.a);
        this.q.a(new j$a$a(j.a));
        return;
    }
}
