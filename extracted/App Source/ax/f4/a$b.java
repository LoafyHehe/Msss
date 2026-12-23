// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f4.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f4;

import ax.k3.h0;

final class a$b implements h0 {

    final a a;

    private a$b(a p0) {
        this.a = p0;
        new Object();
        return;
    }

    public a$b(a p0, a$a p1) {
        new a$b(p0);
        return;
    }

    public boolean h() {
        return 1;
    }

    public h0$a l(long p0) {
        i var1 = a.d(this.a);
        long var2 = var1.c(p0, r12);
        long var3 = a.e(this.a);
        BigInteger var4 = BigInteger.valueOf(var2, r1);
        long var5 = a.g(this.a);
        long var6 = a.e(this.a);
        BigInteger var7 = BigInteger.valueOf(var5, r5);
        BigInteger var8 = var4.multiply(var7);
        long var9 = a.f(this.a);
        BigInteger var10 = BigInteger.valueOf(var9, r5);
        BigInteger var11 = var8.divide(var10);
        long var12 = var11.longValue();
        long var13 = a.e(this.a);
        long var14 = a.g(this.a);
        long var15 = l0.q(var9, r5, var13, r7, r8, r9);
        new i0(p0, r12, var15, var10);
        new h0$a(new i0(p0, r12, var15, var10));
        return new h0$a(new i0(p0, r12, var15, var10));
    }

    public long n() {
        i var1 = a.d(this.a);
        long var2 = a.f(this.a);
        long var3 = var1.b(var2, r2);
        return var3;
    }
}
