// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.v4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.jq.r;
import ax.pg.a;
import ax.wc.e;

public final class v4 implements ax.rf.b, ax.jq.b, a {

    public Object X;
    public final Object q;

    public v4(z5 p0, c8 p1) {
        super();
        this.q = p1;
        this.X = p0;
        return;
    }

    public v4(r p0, o$c p1) {
        super();
        this.q = p0;
        this.X = p1;
        return;
    }

    public v4(e p0) {
        super();
        this.q = p0;
        return;
    }

    public v4(a[] p0) {
        super();
        this.q = p0;
        p0 var1 = new p0(6);
        this.X = var1;
        return;
    }

    public void a(Throwable p0) {
        this.X.i();
        this.X.r0 = false;
        boolean var1 = this.X.q.Z.s(null, a1.U0);
        if (var1) {
            String var2 = p0.getMessage();
            this.X.w0 = false;
            if (var2 == null) {
            } else {
                if (!(p0 instanceof IllegalStateException)) {
                    boolean var3 = var2.contains("garbage collected");
                    if (!var3) {
                        Class var4 = p0.getClass();
                        String var5 = var4.getSimpleName();
                        boolean var6 = var5.equals("ServiceUnavailableException");
                        if (var6) {
                        } else {
                            if (!(p0 instanceof SecurityException)) { break; }
                            boolean var7 = var2.endsWith("READ_DEVICE_CONFIG");
                            if (var7) {
                            } else {
                                boolean var8 = var2.contains("Background");
                                if (var8) { break; }
                                this.X.w0 = true;
                                continue;
                            }
                        }
                    }
                }
            }
        }
        if ((2 + 2) != 0) {
            if ((2 + 2) != 1) {
                d3.m(this.X.q.o0);
                l1 var9 = this.X.q.q();
                String var10 = var9.o();
                v1 var11 = w1.m(var10);
                this.X.q.o0.o0.c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", var11, p0);
                this.f();
                this.X.s0 = 1;
                this.X.G();
                return;
            }
            PriorityQueue var12 = this.X.F();
            boolean var13 = var12.add(this.q);
            Object var14 = a1.x0.a(null);
            int var15 = var14.intValue();
            if (this.X.s0 > var15) {
                this.X.s0 = 1;
                d3.m(this.X.q.o0);
                l1 var16 = this.X.q.q();
                String var17 = var16.o();
                v1 var18 = w1.m(var17);
                String var19 = p0.toString();
                v1 var20 = w1.m(var19);
                this.X.q.o0.r0.c("registerTriggerAsync failed. May try later. App ID, throwable", var18, var20);
                return;
            }
            d3.m(this.X.q.o0);
            l1 var21 = this.X.q.q();
            String var22 = var21.o();
            v1 var23 = w1.m(var22);
            String var24 = String.valueOf(this.X.s0);
            v1 var25 = w1.m(var24);
            String var26 = p0.toString();
            v1 var27 = w1.m(var26);
            this.X.q.o0.r0.d("registerTriggerAsync failed. App ID, delay in seconds, throwable", var23, var25, var27);
            if (this.X.t0 == null) {
                w4 var28 = new w4(this.X, this.X.q);
                this.X.t0 = var28;
            }
            var28.b((var23 * 1000L), this.X.q);
            this.X.s0 = (this.X.s0 + this.X.s0);
            return;
        }
        d3.m(this.X.q.o0);
        l1 var29 = this.X.q.q();
        String var30 = var29.o();
        v1 var31 = w1.m(var30);
        String var32 = p0.toString();
        v1 var33 = w1.m(var32);
        this.X.q.o0.r0.c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", var31, var33);
        this.X.s0 = 1;
        PriorityQueue var34 = this.X.F();
        boolean var35 = var34.add(this.q);
        return;
    }

    public void b(Object p0) {
        this.X.i();
        this.f();
        this.X.r0 = false;
        this.X.s0 = 1;
        d3.m(this.X.q.o0);
        this.X.q.o0.v0.b(this.q.q, "Successfully registered trigger URI");
        this.X.G();
        return;
    }

    public StackTraceElement[] d(StackTraceElement[] p0) {
        if (p0.length <= 1024) {
            return p0;
        }
        if (0 < 1) {
            if (p0.length <= 1024) {
            } else {
                StackTraceElement[] var1 = this.q[0].d(p0);
                continue;
            }
        }
        if (p0.length > 1024) {
            StackTraceElement[] var2 = this.X.d(p0);
            return var2;
        }
        return p0;
    }

    public Object e(ax.jq.c p0, ax.pp.c p1) {
        n var1 = new n();
        p var2 = new p(var1, p0, this.X);
        Object var3 = this.q.e(var2, p1);
        if (var3 == a.q) {
            return var3;
        }
        return m.a;
    }

    public void f() {
        d3.k(this.X.q.n0);
        SparseArray var1 = this.X.q.n0.o();
        Long var2 = Long.valueOf(this.q.X, r5);
        var1.put(this.q.Y, var2);
        d3.k(this.X.q.n0);
        int var3 = var1.size();
        int var4 = var1.size();
        int var5 = var1.size();
        if (0 < var5) {
            int var6 = var1.keyAt(0);
            new int[var3][0] = var6;
            Object var7 = var1.valueAt(0);
            long var8 = var7.longValue();
            new long[var4][0] = var8;
            continue;
        }
        Bundle var9 = new Bundle();
        var9.putIntArray("uriSources", new int[var3]);
        var9.putLongArray("uriTimestamps", new long[var4]);
        this.X.q.n0.w0.b(var9);
        return;
    }
}
