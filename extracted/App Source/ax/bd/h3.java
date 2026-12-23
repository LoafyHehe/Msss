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
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p0;
        return;
    }

    public final void run() {
        if (this.q == null) {
            z2 var1 = this.n0.e.c();
            var1.i();
            if (this.n0.e.P0 != null) {
                boolean var2 = this.n0.e.P0.equals(this.X);
                if (!var2) {
                    return;
                }
            }
            this.n0.e.P0 = this.X;
            this.n0.e.O0 = null;
            return;
        }
        j6 var3 = new j6(this.Z, r5, this.Y, this.q);
        z2 var4 = this.n0.e.c();
        var4.i();
        if (this.n0.e.P0 != null) {
            boolean var5 = this.n0.e.P0.equals(this.X);
        }
        this.n0.e.P0 = this.X;
        this.n0.e.O0 = var3;
        return;
    }
}
