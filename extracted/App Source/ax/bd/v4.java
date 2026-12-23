// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.v4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.jq.b;
import ax.jq.c;
import ax.jq.r;
import ax.pg.a;
import ax.pp.c;
import ax.rf.b;
import ax.wc.e;

public final class v4 implements b, b, a {

    public Object X;
    public final Object q;

    public v4(z5 p0, c8 p1) {
        new Object();
        new Object().q = p1;
        new Object().X = p0;
        return;
    }

    public v4(r p0, o$c p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public v4(e p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public v4(a[] p0) {
        new Object();
        new Object().q = p0;
        new p0(6);
        new Object().X = new p0(6);
        return;
    }

    public void a(Throwable p0) {
        this.X.i();
        this.X.r0 = 0;
        boolean var3 = this.X.q.Z.s(0, a1.U0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 68]
        }
        String var7 = p0.getMessage();
        this.X.w0 = 0;
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        if ((p0 instanceof IllegalStateException) != null && (p0 instanceof IllegalStateException) != 0) {
            // jump to target [offset 42]
        }
        boolean var15 = var7.contains("garbage collected");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 34]
        }
        Class var19 = p0.getClass();
        String var20 = var19.getSimpleName();
        boolean var21 = var20.equals("ServiceUnavailableException");
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        if ((p0 instanceof SecurityException) == null || (p0 instanceof SecurityException) == 0) {
            // jump to target [offset 26]
        }
        boolean var28 = var7.endsWith("READ_DEVICE_CONFIG");
        if (var28 == null || var28 == 0) {
            // jump to target [offset 3]
        }
        boolean var32 = var7.contains("Background");
        if (var32 != null && var32 != 0) {
            // jump to target [offset 4]
        }
        this.X.w0 = 1;
        if (1 == null || 1 == 0) {
            // jump to target [offset 158]
        }
        if (1 == 1) {
            // jump to target [offset 33]
        }
        d3.m(this.X.q.o0);
        l1 var44 = this.X.q.q();
        String var45 = var44.o();
        v1 var46 = w1.m(var45);
        this.X.q.o0.o0.c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", var46, p0);
        this.f();
        this.X.s0 = 1;
        this.X.G();
        return;
        PriorityQueue var52 = this.X.F();
        boolean var53 = var52.add(this.X.q.o0.o0);
        Object var54 = a1.x0.a(0);
        int var55 = var54.intValue();
        if (this.X.s0 <= var55) {
            // jump to target [offset 35]
        }
        this.X.s0 = 1;
        d3.m(this.X.q.o0);
        l1 var61 = "registerTriggerAsync failed. Dropping URI. App ID, Throwable".q();
        String var62 = var61.o();
        v1 var63 = w1.m(var62);
        String var64 = p0.toString();
        v1 var65 = w1.m(var64);
        this.X.q.o0.r0.c("registerTriggerAsync failed. May try later. App ID, throwable", var63, var65);
        return;
        d3.m(this.X.q.o0);
        l1 var69 = "registerTriggerAsync failed. Dropping URI. App ID, Throwable".q();
        String var70 = var69.o();
        v1 var71 = w1.m(var70);
        String var72 = String.valueOf(var63.s0);
        v1 var73 = w1.m(var72);
        String var74 = var65.toString();
        v1 var75 = w1.m(var74);
        this.X.q.o0.r0.d("registerTriggerAsync failed. App ID, delay in seconds, throwable", var71, var73, var75);
        if (var63.t0 != null && var63.t0 != 0) {
            // jump to target [offset 9]
        }
        new w4(var63, "registerTriggerAsync failed. Dropping URI. App ID, Throwable");
        var63.t0 = new w4(var63, "registerTriggerAsync failed. Dropping URI. App ID, Throwable");
        new w4(var63, "registerTriggerAsync failed. Dropping URI. App ID, Throwable").b(var71, "registerTriggerAsync failed. Dropping URI. App ID, Throwable");
        var63.s0 = var63.s0;
        return;
        d3.m("registerTriggerAsync failed. App ID, delay in seconds, throwable");
        l1 var86 = "registerTriggerAsync failed. Dropping URI. App ID, Throwable".q();
        String var87 = var86.o();
        v1 var88 = w1.m(var87);
        String var89 = var63.s0.toString();
        v1 var90 = w1.m(var89);
        "registerTriggerAsync failed. App ID, delay in seconds, throwable".r0.c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", var88, var90);
        var63.s0 = 1;
        PriorityQueue var93 = var63.F();
        boolean var94 = var93.add(new w4(var63, "registerTriggerAsync failed. Dropping URI. App ID, Throwable"));
        return;
    }

    public void b(Object p0) {
        this.X.i();
        this.f();
        this.X.r0 = 0;
        this.X.s0 = 1;
        d3.m(this.X.q.o0);
        this.X.q.o0.v0.b(this.q.q, "Successfully registered trigger URI");
        this.X.G();
        return;
    }

    public StackTraceElement[] d(StackTraceElement[] p0) {
        if (r0 > 1024) {
            // jump to target [offset 3]
        }
        return p0;
        if (0 >= 1) {
            // jump to target [offset 15]
        }
        if (r5 > 1024) {
            // jump to target [offset 3]
        }
        StackTraceElement[] var11 = this.q[idx].d(p0);
        if (p0 <= 1024) {
            // jump to target [offset 11]
        }
        StackTraceElement[] var15 = this.X.d(var11);
        return var15;
        return var11;
    }

    public Object e(c p0, c p1) {
        new n();
        new p(new n(), p0, this.X);
        Object var3 = this.q.e(new p(new n(), p0, this.X), p1);
        if (var3 != a.q) {
            // jump to target [offset 3]
        }
        return var3;
        return m.a;
    }

    public void f() {
        d3.k(this.X.q.n0);
        SparseArray var2 = this.X.q.n0.o();
        Long var3 = Long.valueOf(this.q.X, r5);
        var2.put(this.q.Y, var3);
        d3.k(this.X.q.n0);
        int var6 = var2.size();
        int var7 = var2.size();
        int var8 = var2.size();
        if (0 >= var8) {
            // jump to target [offset 23]
        }
        int var12 = var2.keyAt(0);
        array[idx] = var12;
        Object var14 = var2.valueAt(0);
        long var15 = var14.longValue();
        array[idx] = var15;
        new Bundle();
        new Bundle().putIntArray("uriSources", new int[var6]);
        new Bundle().putLongArray("uriTimestamps", new long[var7]);
        this.X.q.n0.w0.b(new Bundle());
        return;
    }
}
