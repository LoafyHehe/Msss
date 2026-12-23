// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.h3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class h3 implements Runnable {

    public final String X;
    public final String Y;
    public final long Z;
    public final e4 n0;
    public final String q;

    public h3(e4 p0, String p1, String p2, String p3, long p4) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p4;
        new Object().n0 = p0;
        return;
    }

    public final void run() {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 26]
        }
        z2 var4 = this.n0.e.c();
        var4.i();
        if (this.n0.e.P0 == null || this.n0.e.P0 == 0) {
            // jump to target [offset 9]
        }
        boolean var9 = this.n0.e.P0.equals(this.X);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.n0.e.P0 = this.X;
        this.n0.e.O0 = 0;
        return;
        new j6(this.Z, r5, this.Y, var9);
        z2 var18 = this.n0.e.c();
        var18.i();
        if (this.n0.e.P0 == null || this.n0.e.P0 == 0) {
            // jump to target [offset 5]
        }
        boolean var23 = this.n0.e.P0.equals(0);
        this.n0.e.P0 = 0;
        this.n0.e.O0 = new j6(this.Z, r5, this.Y, var9);
        return;
    }
}
