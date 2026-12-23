// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h8.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h8;

import java.nio.ByteBuffer;

public class d {

    private final byte[] a;
    private ByteBuffer b;
    private c c;
    private int d;

    public d() {
        new Object();
        new Object().a = new byte[256];
        new Object().d = 0;
        return;
    }

    private boolean b() {
        if (this.c.b == null || this.c.b == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private int d() {
        byte var1 = this.b.get();
        return var1;
        this.c.b = 1;
        return 0;
    }

    private void e() {
        int var1 = this.n();
        this.c.d.a = var1;
        int var3 = this.n();
        this.c.d.b = var3;
        int var5 = this.n();
        this.c.d.c = var5;
        int var7 = this.n();
        this.c.d.d = var7;
        int var9 = this.d();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        double var13 = Math.pow(4611686018427387904L, r7, r4, r5);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        this.c.d.e = 1;
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        int[] var21 = this.g(var13);
        this.c.d.k = var21;
        this.c.d.k = 0;
        int var24 = this.b.position();
        this.c.d.j = var24;
        this.r();
        boolean var27 = this.b();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.c.c = this.c.c;
        boolean var33 = this.c.e.add(this.c.d);
        return;
    }

    private int f() {
        int var1 = this.d();
        this.d = var1;
        if (var1 <= 0) {
            // jump to target [offset 54]
        }
        if (0 >= this.d) {
            // jump to target [offset 49]
        }
        ByteBuffer var9 = this.b.get(this.a, 0, this.d);
        boolean var10 = Log.isLoggable("GifHeaderParser", 3);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 24]
        }
        StringBuilder var14 = y5.m("Error Reading Block n: ", 0, " count: ", this.d, " blockSize: ");
        StringBuilder var15 = var14.append(this.d);
        String var16 = var14.toString();
        int var17 = Log.d("GifHeaderParser", var16, this.b);
        this.c.b = 1;
        return 0;
    }

    private int[] g(int p0) {
        ByteBuffer var1 = this.b.get(new byte[r0]);
        if (0 >= p0) {
            // jump to target [offset 37]
        }
        array[idx] = new byte[r0][idx];
        return new int[256];
        boolean var7 = Log.isLoggable("GifHeaderParser", 3);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        int var11 = Log.d("GifHeaderParser", "Format Error Reading Color Table", p0);
        this.c.b = 1;
        return new int[256];
    }

    private void h() {
        this.i(2147483647);
        return;
    }

    private void i(int p0) {
        if (0 != null && 0 != 0) {
            // jump to target [offset 146]
        }
        boolean var4 = this.b();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 140]
        }
        if (this.c.c > p0) {
            // jump to target [offset 134]
        }
        int var11 = this.d();
        if (var11 == 33) {
            // jump to target [offset 34]
        }
        if (var11 == 44) {
            // jump to target [offset 13]
        }
        if (var11 == 59) {
            // jump to target [offset 7]
        }
        this.c.b = 1;
        if (this.c.d != null && this.c.d != 0) {
            // jump to target [offset 9]
        }
        new b();
        this.c.d = new b();
        this.e();
        int var28 = this.d();
        if (var28 == 1) {
            // jump to target [offset 82]
        }
        if (var28 == 249) {
            // jump to target [offset 64]
        }
        if (var28 == 254) {
            // jump to target [offset 56]
        }
        if (var28 == 255) {
            // jump to target [offset 6]
        }
        this.q();
        int var42 = this.f();
        if (0 >= 11) {
            // jump to target [offset 22]
        }
        new StringBuilder("");
        StringBuilder var47 = new StringBuilder("").append(this.a[idx]);
        String var48 = new StringBuilder("").toString();
        boolean var49 = var48.equals("NETSCAPE2.0");
        if (var49 == null || var49 == 0) {
            // jump to target [offset 6]
        }
        this.m();
        this.q();
        this.q();
        new b();
        this.c.d = new b();
        this.j();
        this.q();
        return;
    }

    private void j() {
        int var1 = this.d();
        int var2 = this.d();
        this.c.d.g = r2;
        if (r2 != null && r2 != 0) {
            // jump to target [offset 4]
        }
        this.c.d.g = 1;
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        this.c.d.f = 0;
        int var12 = this.n();
        if (var12 >= 2) {
            // jump to target [offset 4]
        }
        this.c.d.i = 10;
        int var17 = this.d();
        this.c.d.h = var17;
        int var19 = this.d();
        return;
    }

    private void k() {
        if (0 >= 6) {
            // jump to target [offset 22]
        }
        new StringBuilder("");
        int var5 = this.d();
        StringBuilder var6 = new StringBuilder("").append(var5);
        String var7 = new StringBuilder("").toString();
        boolean var8 = var7.startsWith("GIF");
        if (var8 != null && var8 != 0) {
            // jump to target [offset 8]
        }
        this.c.b = 1;
        return;
        this.l();
        if (this.c.h == null || this.c.h == 0) {
            // jump to target [offset 28]
        }
        boolean var18 = this.b();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 22]
        }
        int[] var22 = this.g(this.c.i);
        this.c.a = var22;
        this.c.l = this.c.a[idx];
        return;
    }

    private void l() {
        int var1 = this.n();
        this.c.f = var1;
        int var3 = this.n();
        this.c.g = var3;
        int var5 = this.d();
        if (r2 == null || r2 == 0) {
            // jump to target [offset 4]
        }
        this.c.h = 0;
        double var10 = Math.pow(4611686018427387904L, r5, 0, 1);
        this.c.i = var5;
        int var12 = this.d();
        this.c.j = var12;
        int var14 = this.d();
        this.c.k = var14;
        return;
    }

    private void m() {
        int var1 = this.f();
        if (this.a[idx] != 1) {
            // jump to target [offset 18]
        }
        this.c.m = this.a[idx];
        if (this.d <= 0) {
            // jump to target [offset 8]
        }
        boolean var9 = this.b();
        if (var9 == null || var9 == 0) {
            // jump to target [offset -35]
        }
        return;
    }

    private int n() {
        short var1 = this.b.getShort();
        return var1;
    }

    private void o() {
        this.b = 0;
        Arrays.fill(this.a, 0);
        new c();
        this.c = new c();
        this.d = 0;
        return;
    }

    private void q() {
        int var1 = this.d();
        int var2 = this.b.position();
        int var3 = this.b.limit();
        int var4 = Math.min(var2, var3);
        Buffer var5 = this.b.position(var4);
        if (var1 > 0) {
            // jump to target [offset -26]
        }
        return;
    }

    private void r() {
        int var1 = this.d();
        this.q();
        return;
    }

    public void a() {
        this.b = 0;
        this.c = 0;
        return;
    }

    public c c() {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 35]
        }
        boolean var4 = this.b();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        return this.c;
        this.k();
        boolean var10 = this.b();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 14]
        }
        this.h();
        if (this.c.c >= 0) {
            // jump to target [offset 5]
        }
        this.c.b = 1;
        return this.c;
        d.u("You must call setData() before parseHeader()");
        return 0;
    }

    public d p(ByteBuffer p0) {
        this.o();
        ByteBuffer var2 = p0.asReadOnlyBuffer();
        this.b = var2;
        Buffer var4 = var2.position(0);
        ByteBuffer var5 = this.b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
