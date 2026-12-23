// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class a0 implements Runnable {

    public final long X;
    public final v0 Y;
    public final String q;

    public a0(v0 p0, String p1, long p2) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p0;
        return;
    }

    public final void run() {
        this.Y.i();
        k.d(this.q);
        Object var3 = this.Y.Y.get(this.q);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 100]
        }
        d3.l(this.Y.q.u0);
        j6 var8 = this.Y.q.u0.o(0);
        int var9 = var3.intValue();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 72]
        }
        Object var13 = this.Y.Y.remove(this.q);
        Object var14 = this.Y.X.get(this.q);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 13]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.a("First ad unit exposure time was never set");
        long var20 = var14.longValue();
        Object var21 = "First ad unit exposure time was never set".remove(this.Y.q.o0.o0);
        this.Y.n(this.Y.q.o0.o0, var20, r10, var8);
        boolean var23 = this.Y.Y.isEmpty();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 27]
        }
        if ("First ad unit exposure time was never set" != null && "First ad unit exposure time was never set" != 0) {
            // jump to target [offset 13]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.a("First ad exposure time was never set");
        return;
        this.Y.q.o0.o0.m(this.X, r8, var8);
        this.Y.q.o0.o0.Z = 0L;
        return;
        Integer var36 = Integer.valueOf("First ad unit exposure time was never set");
        Object var37 = this.Y.Y.put("First ad exposure time was never set", var36);
        return;
        d3.m(this.Y.q.o0.o0);
        this.Y.q.o0.o0.o0.b("First ad exposure time was never set", "Call to endAdUnitExposure for unknown ad unit id");
        return;
    }
}
