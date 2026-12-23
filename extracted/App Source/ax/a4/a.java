// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a4.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a4;

import ax.m2.a0;

public final class a extends b {

    public final long a;
    public final long b;
    public final byte[] c;

    private a(long p0, byte[] p1, long p2) {
        super();
        this.a = p2;
        this.b = p0;
        this.c = p1;
        return;
    }

    public static a d(a0 p0, int p1, long p2) {
        long var1 = p0.O();
        p0.q(new byte[p1], 0, p1);
        a var3 = new a(var1, r2, new byte[p1], p2, r5);
        return var3;
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
        StringBuilder var2 = var1.append(this.a, r2);
        StringBuilder var3 = var1.append(", identifier= ");
        String var4 = a0.b(var1, this.b, r2, " }");
        return var4;
    }
}
