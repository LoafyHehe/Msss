// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k2.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k2;

import ax.nf.x;
import java.nio.ByteBuffer;
import java.util.List;

public final class e {

    private final x a;
    private final List b;
    private ByteBuffer[] c;
    private f$a d;
    private f$a e;
    private boolean f;

    public e(x p0) {
        new Object();
        new Object().a = p0;
        new ArrayList();
        new Object().b = new ArrayList();
        new Object().c = new ByteBuffer[0];
        new Object().d = f$a.e;
        new Object().e = f$a.e;
        new Object().f = 0;
        return;
    }

    private int c() {
        return this.c;
    }

    private void g(ByteBuffer p0) {
        if (1 == null || 1 == 0) {
            // jump to target [offset 135]
        }
        int var4 = this.c();
        if (0 > var4) {
            // jump to target [offset 123]
        }
        boolean var8 = this.c[idx].hasRemaining();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        Object var12 = this.b.get(0);
        boolean var13 = var12.b();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 32]
        }
        boolean var17 = this.c[idx].hasRemaining();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 84]
        }
        int var21 = this.c();
        if (0 >= var21) {
            // jump to target [offset 78]
        }
        Object var25 = this.b.get(var13);
        var25.f();
        if (0 <= 0) {
            // jump to target [offset 9]
        }
        boolean var30 = p0.hasRemaining();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 4]
        }
        int var34 = f.a.remaining();
        var25.c(f.a);
        ByteBuffer var36 = var25.a();
        array[idx] = var36;
        int var38 = f.a.remaining();
        if (this.c > 0) {
            // jump to target [offset 15]
        }
        boolean var42 = this.c[idx].hasRemaining();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 3]
        }
        return;
    }

    public f$a a(f$a p0) {
        boolean var1 = p0.equals(f$a.e);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 47]
        }
        int var5 = this.a.size();
        if (0 >= var5) {
            // jump to target [offset 35]
        }
        Object var9 = this.a.get(0);
        f$a var10 = var9.e(p0);
        boolean var11 = var9.d();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 14]
        }
        boolean var15 = var10.equals(f$a.e);
        a.g(var15);
        this.e = var10;
        return var10;
        new f$b(var10);
        throw new f$b(var10);
    }

    public void b() {
        this.b.clear();
        this.d = this.e;
        this.f = 0;
        int var4 = this.a.size();
        if (0 >= var4) {
            // jump to target [offset 27]
        }
        Object var8 = this.a.get(0);
        var8.flush();
        boolean var10 = var8.d();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 7]
        }
        boolean var14 = this.b.add(var8);
        int var15 = this.b.size();
        this.c = new ByteBuffer[var15];
        int var17 = this.c();
        if (0 > var17) {
            // jump to target [offset 21]
        }
        Object var21 = this.b.get(0);
        ByteBuffer var22 = var21.a();
        array[idx] = var22;
        return;
    }

    public ByteBuffer d() {
        boolean var1 = this.f();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        return f.a;
        int var6 = this.c();
        boolean var7 = this.c[idx].hasRemaining();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return this.c[idx];
        this.g(f.a);
        int var13 = this.c();
        return this.c[idx];
    }

    public boolean e() {
        if (this.f == null || this.f == 0) {
            // jump to target [offset 36]
        }
        int var4 = this.c();
        Object var5 = this.b.get(var4);
        boolean var6 = var5.b();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 18]
        }
        int var10 = this.c();
        boolean var11 = this.c[idx].hasRemaining();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof e) != null && (p0 instanceof e) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var9 = this.a.size();
        int var10 = p0.a.size();
        if (var9 == var10) {
            // jump to target [offset 3]
        }
        return 0;
        int var15 = this.a.size();
        if (0 >= var15) {
            // jump to target [offset 20]
        }
        Object var19 = this.a.get(0);
        Object var20 = p0.a.get(0);
        if (var19 == var20) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public boolean f() {
        boolean var1 = this.b.isEmpty();
        return var1;
    }

    public void h() {
        boolean var1 = this.f();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 22]
        }
        if (this.f == null || this.f == 0) {
            // jump to target [offset 3]
        }
        this.f = 1;
        Object var9 = this.b.get(0);
        var9.f();
        return;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        return var1;
    }

    public void i(ByteBuffer p0) {
        boolean var1 = this.f();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        if (this.f == null || this.f == 0) {
            // jump to target [offset 3]
        }
        this.g(p0);
        return;
    }

    public void j() {
        int var1 = this.a.size();
        if (0 >= var1) {
            // jump to target [offset 19]
        }
        Object var5 = this.a.get(0);
        var5.flush();
        var5.reset();
        this.c = new ByteBuffer[0];
        this.d = f$a.e;
        this.e = f$a.e;
        this.f = 0;
        return;
    }
}
