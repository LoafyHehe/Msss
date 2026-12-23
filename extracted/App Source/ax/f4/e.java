// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f4.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f4;

import ax.k3.o;
import ax.m2.a0;

final class e {

    private final f a;
    private final a0 b;
    private int c;
    private int d;
    private boolean e;

    public e() {
        new Object();
        new f();
        new Object().a = new f();
        new a0(new byte[65025], 0);
        new Object().b = new a0(new byte[65025], 0);
        new Object().c = -1;
        return;
    }

    private int a(int p0) {
        this.d = 0;
        if (r2 >= this.a.g) {
            // jump to target [offset 16]
        }
        this.d = this.a;
        if (this.a.j[idx] == 255) {
            // jump to target [offset -22]
        }
        return 0;
    }

    public f b() {
        return this.a;
    }

    public a0 c() {
        return this.b;
    }

    public boolean d(o p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        if (this.e == null || this.e == 0) {
            // jump to target [offset 9]
        }
        this.e = 0;
        this.b.X(0);
        if (this.e != null && this.e != 0) {
            // jump to target [offset 138]
        }
        if (this.c >= 0) {
            // jump to target [offset 56]
        }
        boolean var16 = this.a.c(p0);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 47]
        }
        boolean var20 = this.a.a(p0, 1);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        if (this.a.b != 1) {
            // jump to target [offset 18]
        }
        int var27 = this.b.j();
        if (var27 != null && var27 != 0) {
            // jump to target [offset 10]
        }
        int var31 = this.a(0);
        boolean var32 = q.f(p0, this.a.h);
        if (var32 != null && var32 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        this.c = 0;
        return 0;
        int var39 = this.a(0);
        if (var39 <= 0) {
            // jump to target [offset 58]
        }
        int var43 = this.b.j();
        this.b.d(var43);
        byte[] var45 = this.b.f();
        int var46 = this.b.j();
        boolean var47 = q.e(p0, var45, var46, var39);
        if (var47 != null && var47 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var52 = this.b.j();
        this.b.a0(var52);
        if (this.a.j[idx] == 255) {
            // jump to target [offset 4]
        }
        this.e = 0;
        if (this.c != this.a.g) {
            // jump to target [offset 3]
        }
        this.c = -1;
        return 1;
    }

    public void e() {
        this.a.b();
        this.b.X(0);
        this.c = -1;
        this.e = 0;
        return;
    }

    public void f() {
        byte[] var1 = this.b.f();
        if (var1 != 65025) {
            // jump to target [offset 3]
        }
        return;
        byte[] var6 = this.b.f();
        int var7 = this.b.j();
        int var8 = Math.max(65025, var7);
        byte[] var9 = Arrays.copyOf(var6, var8);
        int var10 = this.b.j();
        this.b.Z(var9, var10);
        return;
    }
}
