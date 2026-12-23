// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import ax.x5.m;
import ax.x5.u;

public final class e implements Runnable {

    public static final String Y;
    public final m X;
    public final u q;

    static {
        String var1 = g.g("EnqueueRunnable");
        e.Y = var1;
        return;
    }

    public e(u p0) {
        new m();
        new Object();
        new Object().q = p0;
        new Object().X = new m();
        return;
    }

    public static boolean a(u p0) {
        HashSet var1 = u.a(p0);
        Object[] var2 = var1.toArray(new String[0]);
        long var3 = System.currentTimeMillis();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        if (r10 <= 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 78]
        }
        if (0 >= r14) {
            // jump to target [offset 74]
        }
        a0 var16 = p0.a.c.t();
        z var17 = var16.p(var2[idx]);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 34]
        }
        g var21 = g.e();
        new StringBuilder("Prerequisite ");
        StringBuilder var23 = new StringBuilder("Prerequisite ").append(var2[idx]);
        StringBuilder var24 = new StringBuilder("Prerequisite ").append(" doesn't exist; not enqueuing");
        String var25 = new StringBuilder("Prerequisite ").toString();
        var21.c(e.Y, var25);
        if (var17.b != l.Y) {
            // jump to target [offset 4]
        }
        if (var17.b != l.Z) {
            // jump to target [offset 5]
        }
        if (var17.b != l.o0) {
            // jump to target [offset 4]
        }
        boolean var36 = TextUtils.isEmpty(0);
        if (var36 != null && var36 != 0) {
            // jump to target [offset 226]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 224]
        }
        a0 var43 = p0.a.c.t();
        ArrayList var44 = var43.g();
        boolean var45 = var44.isEmpty();
        if (var45 != null && var45 != 0) {
            // jump to target [offset 210]
        }
        if (p0.b == d.X) {
            // jump to target [offset 73]
        }
        if (p0.b != d.Y) {
            // jump to target [offset 3]
        }
        if (p0.b != d.q) {
            // jump to target [offset 26]
        }
        int var58 = var44.size();
        if (0 >= var58) {
            // jump to target [offset 19]
        }
        Object var62 = var44.get(0);
        if (var62.b == l.q) {
            // jump to target [offset -91]
        }
        if (var62.b != l.X) {
            // jump to target [offset -16]
        }
        new c(var25);
        new c(var25).run();
        a0 var71 = p0.a.c.t();
        int var72 = var44.size();
        if (0 >= var72) {
            // jump to target [offset 16]
        }
        Object var76 = var44.get(0);
        var71.delete(var76.a);
        b var78 = p0.a.c.o();
        new ArrayList();
        int var80 = var44.size();
        if (0 >= var80) {
            // jump to target [offset 54]
        }
        Object var84 = var44.get(0);
        boolean var85 = var78.d(var84.a);
        if (var85 != null && var85 != 0) {
            // jump to target [offset 27]
        }
        if (var84.b != var76.a) {
            // jump to target [offset 5]
        }
        if (var84.b != l.Z) {
            // jump to target [offset 5]
        }
        if (var84.b != l.o0) {
            // jump to target [offset 4]
        }
        boolean var98 = new ArrayList().add(var84.a);
        if (0 != 1) {
            // jump to target [offset 41]
        }
        if (1 != null && 1 != 0) {
            // jump to target [offset 4]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 37]
        }
        a0 var108 = p0.a.c.t();
        ArrayList var109 = var108.g();
        int var110 = var109.size();
        if (0 >= var110) {
            // jump to target [offset 16]
        }
        Object var114 = var109.get(0);
        var108.delete(var114.a);
        Object[] var116 = Collections.EMPTY_LIST.toArray(1);
        if (var108 <= 0) {
            // jump to target [offset 4]
        }
        Iterator var120 = 0.iterator();
        // ... (100 additional opcodes)
    }

    public final void run() {
        new HashSet();
        boolean var2 = new HashSet().addAll(this.q.d);
        HashSet var3 = u.a(this.q);
        Iterator var4 = new HashSet().iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 16]
        }
        Object var9 = var4.next();
        boolean var10 = var3.contains(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset -17]
        }
        boolean var14 = 1.removeAll(this.q.d);
        if (0 != null && 0 != 0) {
            // jump to target [offset 49]
        }
        this.q.a.c.c();
        boolean var19 = e.a(this.q);
        this.q.a.c.m();
        this.q.a.c.j();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 21]
        }
        l.a(this.q.a.a, RescheduleReceiver.class, 1);
        r.a(this.q.a.b, this.q.a.c, this.q.a.e);
        this.X.a(j.a);
        return;
        this.q.a.c.j();
        throw j.a;
        new StringBuilder(this.q.a.c);
        StringBuilder var32 = new StringBuilder(this.q.a.c).append(j.a);
        StringBuilder var33 = new StringBuilder(this.q.a.c).append(")");
        String var34 = new StringBuilder(this.q.a.c).toString();
        new IllegalStateException(var34);
        throw new IllegalStateException(var34);
        new j$a$a(var34);
        this.X.a(new j$a$a(var34));
        return;
    }
}
