// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f4.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f4;

import ax.k3.o;
import ax.m2.a0;

final class f {

    public int a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j;
    private final a0 k;

    public f() {
        new Object();
        new Object().j = new int[255];
        new a0(255);
        new Object().k = new a0(255);
        return;
    }

    public boolean a(o p0, boolean p1) {
        this.b();
        this.k.X(27);
        byte[] var3 = this.k.f();
        boolean var4 = q.c(p0, var3, 0, 27, p1);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 137]
        }
        long var8 = this.k.O();
        if (r5 == null || r5 == 0) {
            // jump to target [offset 4]
        }
        int var12 = this.k.M();
        this.a = var12;
        if (var12 == null || var12 == 0) {
            // jump to target [offset 12]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        a0 var21 = a0.d("unsupported bit stream revision");
        throw var21;
        int var23 = this.k.M();
        this.b = var23;
        long var25 = this.k.A();
        this.c = var25;
        long var27 = this.k.C();
        this.d = var27;
        long var29 = this.k.C();
        this.e = var29;
        long var31 = this.k.C();
        this.f = var31;
        int var33 = this.k.M();
        this.g = var33;
        this.h = 27;
        this.k.X(var33);
        byte[] var37 = this.k.f();
        boolean var38 = q.c(var21, var37, 0, this.g, p1);
        if (var38 != null && var38 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 >= this.g) {
            // jump to target [offset 24]
        }
        int var46 = this.k.M();
        array[idx] = var46;
        this.i = this.i;
        return 1;
        return 0;
    }

    public void b() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        return;
    }

    public boolean c(o p0) {
        boolean var1 = this.d(p0, -1L, r1);
        return var1;
    }

    public boolean d(o p0, long p1) {
        long var1 = p0.getPosition();
        long var2 = p0.e();
        if (r6 != null && r6 != 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        this.k.X(4);
        if (this.k == null || this.k == 0) {
            // jump to target [offset 13]
        }
        long var11 = p0.getPosition();
        if (4L >= 0) {
            // jump to target [offset 40]
        }
        byte[] var15 = this.k.f();
        boolean var16 = q.c(p0, var15, 0, 4, 1);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 28]
        }
        this.k.b0(0);
        long var21 = this.k.O();
        if (this.k != null && this.k != 0) {
            // jump to target [offset 6]
        }
        p0.j();
        return 1;
        p0.k(1);
        if (this.k == null || this.k == 0) {
            // jump to target [offset 10]
        }
        long var31 = p0.getPosition();
        if (r3 >= 0) {
            // jump to target [offset 10]
        }
        int var35 = p0.g(1);
        if (var35 == -1) {
            // jump to target [offset 3]
        }
        return 0;
    }
}
