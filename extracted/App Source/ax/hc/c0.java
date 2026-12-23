// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import ax.fd.d;
import ax.fd.i;
import ax.ic.b;
import ax.ic.d;

public final class c0 implements d {

    public final short X;
    public final a Y;
    public final long Z;
    public final long n0;
    public final d q;

    public c0(d p0, int p1, a p2, long p3, long p4) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        new Object().n0 = p4;
        return;
    }

    public static d a(v p0, b p1, int p2) {
        if (p1.v != null && p1.v != 0) {
            // jump to target [offset 4]
        }
        if (0.Z == null || 0.Z == 0) {
            // jump to target [offset 44]
        }
        if (0.Z.X == null || 0.Z.X == 0) {
            // jump to target [offset 40]
        }
        if (0.Z.Z != null && 0.Z.Z != 0) {
            // jump to target [offset 18]
        }
        if (0.Z.o0 != null && 0.Z.o0 != 0) {
            // jump to target [offset 3]
        }
        if (0 >= r3) {
            // jump to target [offset 17]
        }
        if (0.Z.o0[idx] != p2) {
            // jump to target [offset 3]
        }
        if (0 >= 0.Z.o0[idx]) {
            // jump to target [offset 16]
        }
        if (0.Z.o0[idx] != p2) {
            // jump to target [offset 9]
        }
        if (p0.p >= 0.Z.n0) {
            // jump to target [offset 6]
        }
        return 0.Z;
        return 0;
    }

    public final void d(i p0) {
        boolean var1 = this.q.a();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        l var5 = l.a();
        if (var5.a == null || var5.a == 0) {
            // jump to target [offset 6]
        }
        if (var5.a.X == null || var5.a.X == 0) {
            // jump to target [offset 203]
        }
        Object var12 = this.q.s0.get(this.Y);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 191]
        }
        if ((var12.f instanceof b) == null || (var12.f instanceof b) == 0) {
            // jump to target [offset 185]
        }
        if (r11 <= 0) {
            // jump to target [offset 4]
        }
        if (var5.a == null || var5.a == 0) {
            // jump to target [offset 48]
        }
        if (var12.f.v == null || var12.f.v == 0) {
            // jump to target [offset 32]
        }
        boolean var28 = var12.f.f();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 26]
        }
        d var32 = c0.a(var12, var12.f, this.X);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 140]
        }
        if (var32.Y == null || var32.Y == 0) {
            // jump to target [offset 6]
        }
        if (r11 <= 0) {
            // jump to target [offset 4]
        }
        boolean var42 = p0.l();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 6]
        }
        boolean var46 = p0.j();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 7]
        }
        Exception var50 = p0.h();
        if ((var50 instanceof b) == null || (var50 instanceof b) == 0) {
            // jump to target [offset 20]
        }
        if (var50.q.Z != null && var50.q.Z != 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 22]
        }
        long var60 = System.currentTimeMillis();
        long var61 = SystemClock.elapsedRealtime();
        new i(this.X, 101, var50.q.Z.X, 0L, r18, 0L, r20, 0, 0, var12.f.q, -1);
        new d0(new i(), 0, this.n0, (var50 instanceof b), 100);
        Message var64 = this.q.v0.obtainMessage(18, new d0(new i(), 0, this.n0, (var50 instanceof b), 100));
        boolean var65 = this.q.v0.sendMessage(var64);
        return;
    }
}
