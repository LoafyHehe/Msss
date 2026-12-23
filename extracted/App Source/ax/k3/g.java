// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

public final class g implements h0 {

    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    private final long f;

    public g(int[] p0, long[] p1, long[] p2, long[] p3) {
        new Object();
        new Object().b = p0;
        new Object().c = p1;
        new Object().d = p2;
        new Object().e = p3;
        new Object().a = p0;
        if (p0 <= 0) {
            // jump to target [offset 14]
        }
        new Object().f = p2[idx];
        return;
        new Object().f = 0L;
        return;
    }

    public int a(long p0) {
        int var1 = l0.h(this.e, p0, r4, 1, 1);
        return var1;
    }

    public boolean h() {
        return 1;
    }

    public h0$a l(long p0) {
        int var1 = this.a(p0, r9);
        new i0(this.e[idx], r4, this.c[idx], r6);
        if (r4 >= 0) {
            // jump to target [offset 30]
        }
        if (var1 != this.a) {
            // jump to target [offset 3]
        }
        new i0(this.e[idx], this.e[idx], this.c[idx], this.c[idx]);
        new h0$a(new i0(this.e[idx], r4, this.c[idx], r6), new i0(this.e[idx], this.e[idx], this.c[idx], this.c[idx]));
        return new h0$a(new i0(this.e[idx], r4, this.c[idx], r6), new i0(this.e[idx], this.e[idx], this.c[idx], this.c[idx]));
        new h0$a(new i0(this.e[idx], r4, this.c[idx], r6));
        return new h0$a(new i0(this.e[idx], r4, this.c[idx], r6));
    }

    public long n() {
        return this.f;
    }

    public String toString() {
        new StringBuilder("ChunkIndex(length=");
        StringBuilder var2 = new StringBuilder("ChunkIndex(length=").append(this.a);
        StringBuilder var3 = new StringBuilder("ChunkIndex(length=").append(", sizes=");
        String var4 = Arrays.toString(this.b);
        StringBuilder var5 = new StringBuilder("ChunkIndex(length=").append(var4);
        StringBuilder var6 = new StringBuilder("ChunkIndex(length=").append(", offsets=");
        String var7 = Arrays.toString(this.c);
        StringBuilder var8 = new StringBuilder("ChunkIndex(length=").append(var7);
        StringBuilder var9 = new StringBuilder("ChunkIndex(length=").append(", timeUs=");
        String var10 = Arrays.toString(this.e);
        StringBuilder var11 = new StringBuilder("ChunkIndex(length=").append(var10);
        StringBuilder var12 = new StringBuilder("ChunkIndex(length=").append(", durationsUs=");
        String var13 = Arrays.toString(this.d);
        StringBuilder var14 = new StringBuilder("ChunkIndex(length=").append(var13);
        StringBuilder var15 = new StringBuilder("ChunkIndex(length=").append(")");
        String var16 = new StringBuilder("ChunkIndex(length=").toString();
        return var16;
    }
}
