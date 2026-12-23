// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h8.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h8;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

public class e implements a {

    private static final String w = "e";
    private int[] a;
    private final int[] b;
    private ByteBuffer c;
    private byte[] d;
    private byte[] e;
    private int f;
    private int g;
    private short[] h;
    private byte[] i;
    private byte[] j;
    private byte[] k;
    private int[] l;
    private int m;
    private c n;
    private a$a o;
    private Bitmap p;
    private boolean q;
    private int r;
    private int s;
    private int t;
    private int u;
    private boolean v;

    public e(a$a p0) {
        new Object();
        new Object().b = new int[256];
        new Object().f = 0;
        new Object().g = 0;
        new Object().o = p0;
        new c();
        new Object().n = new c();
        return;
    }

    public e(a$a p0, c p1, ByteBuffer p2, int p3) {
        new e(p0);
        new e(p0).p(p1, p2, p3);
        return;
    }

    private int i(int p0, int p1, int p2) {
        if (p0 >= this.s) {
            // jump to target [offset 42]
        }
        if (p0 >= r8) {
            // jump to target [offset 37]
        }
        if (p0 >= p1) {
            // jump to target [offset 35]
        }
        if (this.a[idx] == null || this.a[idx] == 0) {
            // jump to target [offset 22]
        }
        if (p0 >= this.s) {
            // jump to target [offset 42]
        }
        if (p0 >= this.a[idx]) {
            // jump to target [offset 37]
        }
        if (p0 >= p1) {
            // jump to target [offset 35]
        }
        if (this.a[idx] == null || this.a[idx] == 0) {
            // jump to target [offset 22]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return p0;
    }

    private void j(b p0) {
        this.f = 0;
        this.g = 0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        Buffer var6 = this.c.position(p0.j);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 11]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 5]
        }
        if (this.k >= this.n.g.c) {
            // jump to target [offset 10]
        }
        byte[] var16 = this.o.e(this.n.g.c);
        this.k = var16;
        if (this.h != null && this.h != 0) {
            // jump to target [offset 6]
        }
        this.h = new short[4096];
        if (this.i != null && this.i != 0) {
            // jump to target [offset 6]
        }
        this.i = new byte[4096];
        if (this.j != null && this.j != 0) {
            // jump to target [offset 8]
        }
        this.j = new byte[4097];
        int var30 = this.n();
        if (0 >= r6) {
            // jump to target [offset 14]
        }
        array[idx] = 0;
        array[idx] = r12;
        if (0 >= this.n.g.c) {
            // jump to target [offset 252]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 13]
        }
        int var42 = this.m();
        if (var42 > 0) {
            // jump to target [offset 6]
        }
        this.r = 3;
        if (0 < var30) {
            // jump to target [offset 189]
        }
        if (-1 != r6) {
            // jump to target [offset 10]
        }
        if (-1 <= r8) {
            // jump to target [offset 5]
        }
        this.r = 3;
        if (-1 != r7) {
            // jump to target [offset 16]
        }
        if (-1 != -1) {
            // jump to target [offset 23]
        }
        array[idx] = this.i[idx];
        if (-1 < 1) {
            // jump to target [offset 17]
        }
        array[idx] = -1;
        if (-1 < r6) {
            // jump to target [offset 23]
        }
        array[idx] = this.i[idx];
        array[idx] = this.j;
        if (1 >= 4096) {
            // jump to target [offset 26]
        }
        array[idx] = 3;
        array[idx] = this.j;
        if (this.h != null && this.h != 0) {
            // jump to target [offset 11]
        }
        if (1 >= 4096) {
            // jump to target [offset 9]
        }
        if (this.j <= 0) {
            // jump to target [offset 21]
        }
        array[idx] = this.j[idx];
        if (r8 >= this.n.g.c) {
            // jump to target [offset 9]
        }
        array[idx] = 0;
        return;
    }

    private Bitmap l() {
        if (this.v == null || this.v == 0) {
            // jump to target [offset 5]
        }
        Bitmap var4 = this.o.a(this.u, this.t, Bitmap$Config.RGB_565);
        var4.setHasAlpha(1);
        return var4;
    }

    private int m() {
        int var1 = this.n();
        if (var1 <= 0) {
            // jump to target [offset 91]
        }
        if (this.d != null && this.d != 0) {
            // jump to target [offset 15]
        }
        byte[] var8 = this.o.e(255);
        this.d = var8;
        if (this.f < var1) {
            // jump to target [offset 13]
        }
        System.arraycopy(this.e, this.g, var8, 0, var1);
        this.g = this.g;
        return var1;
        int var16 = this.c.remaining();
        if (var16 < var1) {
            // jump to target [offset 33]
        }
        System.arraycopy(this.e, this.g, this.d, 0, this.e);
        this.g = this.f;
        this.o();
        System.arraycopy(this.e, 0, this.d, this.e, this.f);
        this.g = this.g;
        return var1;
        this.r = 1;
        return var1;
        int var28 = Log.w(e.w, "Error Reading Block", this.f);
        this.r = 1;
        return var1;
    }

    private int n() {
        this.o();
        this.g = r2;
        return this.e[idx];
        this.r = 1;
        return 0;
    }

    private void o() {
        if (this.f <= this.g) {
            // jump to target [offset 3]
        }
        return;
        if (this.e != null && this.e != 0) {
            // jump to target [offset 10]
        }
        byte[] var8 = this.o.e(16384);
        this.e = var8;
        this.g = 0;
        int var11 = this.c.remaining();
        int var12 = Math.min(var11, 16384);
        this.f = var12;
        ByteBuffer var14 = this.c.get(this.e, 0, var12);
        return;
    }

    private Bitmap q(b p0, b p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        Arrays.fill(this.l, 0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 73]
        }
        if (p1.g <= 0) {
            // jump to target [offset 69]
        }
        if (p1.g != 2) {
            // jump to target [offset 69]
        }
        if (p0.f != null && p0.f != 0) {
            // jump to target [offset 18]
        }
        if (p0.k == null || p0.k == 0) {
            // jump to target [offset 17]
        }
        if (this.n.j != p0.h) {
            // jump to target [offset 11]
        }
        if (this.m != null && this.m != 0) {
            // jump to target [offset -4]
        }
        this.v = 1;
        if (p1.b >= p1.d) {
            // jump to target [offset 16]
        }
        if (p1.b >= p1.a) {
            // jump to target [offset 7]
        }
        array[idx] = 0;
        if (p1.d != 3) {
            // jump to target [offset -2]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset -6]
        }
        this.p.getPixels(this.l, 0, this.u, 0, 0, this.u, this.t);
        this.j(p0);
        if (this.m != null && this.m != 0) {
            // jump to target [offset 4]
        }
        if (0 >= p0.d) {
            // jump to target [offset 132]
        }
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 24]
        }
        if (0 < p0.d) {
            // jump to target [offset 19]
        }
        if (1 == 2) {
            // jump to target [offset 13]
        }
        if (1 == 3) {
            // jump to target [offset 8]
        }
        if (1 == 4) {
            // jump to target [offset 3]
        }
        if (0 >= this.t) {
            // jump to target [offset 83]
        }
        if (1 >= 2) {
            // jump to target [offset 4]
        }
        if (r16 >= 2) {
            // jump to target [offset 52]
        }
        if (this.s != 1) {
            // jump to target [offset 13]
        }
        int var75 = this.i(this.u, p0.c, p0.c);
        if (var75 == null || var75 == 0) {
            // jump to target [offset 5]
        }
        array[idx] = var75;
        if (this.v != null && this.v != 0) {
            // jump to target [offset 7]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        this.v = 1;
        if (this.q == null || this.q == 0) {
            // jump to target [offset 10]
        }
        if (p0.g == null || p0.g == 0) {
            // jump to target [offset 9]
        }
        if (p0.g != 1) {
            // jump to target [offset 3]
        }
        if (this.p != null && this.p != 0) {
            // jump to target [offset 8]
        }
        Bitmap var99 = this.l();
        this.p = var99;
        var99.setPixels(this.p, 0, this.u, 0, 0, this.u, this.t);
        Bitmap var102 = this.l();
        var102.setPixels(this.p, 0, this.u, 0, 0, this.u, this.t);
        return var102;
    }

    public Bitmap a() {
        if (this.n.c <= 0) {
            // jump to target [offset 10]
        }
        if (this.m >= 0) {
            // jump to target [offset 45]
        }
        boolean var7 = Log.isLoggable(e.w, 3);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 31]
        }
        new StringBuilder("Unable to decode frame, frameCount=");
        StringBuilder var12 = new StringBuilder("Unable to decode frame, frameCount=").append(this.n.c);
        StringBuilder var13 = new StringBuilder("Unable to decode frame, frameCount=").append(", framePointer=");
        StringBuilder var14 = new StringBuilder("Unable to decode frame, frameCount=").append(this.m);
        String var15 = new StringBuilder("Unable to decode frame, frameCount=").toString();
        int var16 = Log.d(e.w, var15);
        this.r = 1;
        if (this.r == 1) {
            // jump to target [offset 104]
        }
        if (this.r != 2) {
            // jump to target [offset 3]
        }
        this.r = 0;
        Object var25 = this.n.e.get(this.m);
        if (this.m < 0) {
            // jump to target [offset 13]
        }
        Object var29 = this.n.e.get(this.m);
        if (var25.k == null || var25.k == 0) {
            // jump to target [offset 3]
        }
        this.a = this.n.a;
        if (this.n.a != null && this.n.a != 0) {
            // jump to target [offset 31]
        }
        boolean var37 = Log.isLoggable(e.w, 3);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 19]
        }
        new StringBuilder("No valid color table found for frame #");
        StringBuilder var42 = new StringBuilder("No valid color table found for frame #").append(this.m);
        String var43 = new StringBuilder("No valid color table found for frame #").toString();
        int var44 = Log.d(e.w, var43);
        this.r = 1;
        return 0;
        if (new StringBuilder("No valid color table found for frame #").f == null || new StringBuilder("No valid color table found for frame #").f == 0) {
            // jump to target [offset 16]
        }
        System.arraycopy(this.n.a, e.w, this.b, e.w, 0);
        this.a = this.b;
        array[idx] = e.w;
        Bitmap var53 = this.q(new StringBuilder("No valid color table found for frame #"), 0);
        return var53;
        boolean var55 = Log.isLoggable(e.w, 3);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 19]
        }
        new StringBuilder(var53);
        StringBuilder var60 = new StringBuilder(var53).append(this.r);
        String var61 = new StringBuilder(var53).toString();
        int var62 = Log.d(e.w, var61);
        return new StringBuilder("No valid color table found for frame #").h;
        throw var61;
    }

    public void b() {
        this.m = this.m;
        return;
    }

    public int c() {
        return this.n.c;
    }

    public void clear() {
        this.n = 0;
        if (this.k == null || this.k == 0) {
            // jump to target [offset 7]
        }
        this.o.d(this.k);
        if (this.l == null || this.l == 0) {
            // jump to target [offset 7]
        }
        this.o.f(this.l);
        if (this.p == null || this.p == 0) {
            // jump to target [offset 7]
        }
        this.o.c(this.p);
        this.p = 0;
        this.c = 0;
        this.v = 0;
        if (this.d == null || this.d == 0) {
            // jump to target [offset 7]
        }
        this.o.d(this.d);
        if (this.e == null || this.e == 0) {
            // jump to target [offset 7]
        }
        this.o.d(this.e);
        return;
    }

    public int d() {
        if (this.n.c <= 0) {
            // jump to target [offset 12]
        }
        if (this.m >= 0) {
            // jump to target [offset 3]
        }
        int var7 = this.k(this.m);
        return var7;
        return 0;
    }

    public void e() {
        this.m = -1;
        return;
    }

    public int f() {
        return this.m;
    }

    public int g() {
        int var1 = this.c.limit();
        return this.l;
    }

    public ByteBuffer getData() {
        return this.c;
    }

    public int h() {
        if (this.n.m != -1) {
            // jump to target [offset 3]
        }
        return 1;
        if (this.n.m != null && this.n.m != 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 0;
    }

    public int k(int p0) {
        if (p0 < 0) {
            // jump to target [offset 19]
        }
        if (p0 >= this.n.c) {
            // jump to target [offset 13]
        }
        Object var7 = this.n.e.get(p0);
        return var7.i;
        return -1;
    }

    public void p(c p0, ByteBuffer p1, int p2) {
        if (p2 <= 0) {
            // jump to target [offset 103]
        }
        int var4 = Integer.highestOneBit(p2);
        this.r = 0;
        this.n = p0;
        this.v = 0;
        this.m = -1;
        ByteBuffer var9 = p1.asReadOnlyBuffer();
        this.c = var9;
        Buffer var11 = var9.position(0);
        ByteBuffer var12 = this.c.order(ByteOrder.LITTLE_ENDIAN);
        this.q = 0;
        Iterator var14 = p0.e.iterator();
        boolean var15 = var14.hasNext();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 19]
        }
        Object var19 = var14.next();
        if (var19.g != 3) {
            // jump to target [offset -15]
        }
        this.q = 1;
        this.s = var4;
        this.u = var19.g;
        this.t = var4;
        byte[] var27 = this.o.e(p0.f);
        this.k = var27;
        int[] var29 = this.o.b(this.u);
        this.l = var29;
        return;
        new StringBuilder(var19.g);
        StringBuilder var33 = new StringBuilder(var19.g).append(this.t);
        String var34 = new StringBuilder(var19.g).toString();
        new IllegalArgumentException(var34);
        throw new IllegalArgumentException(var34);
        throw new IllegalArgumentException(var34);
    }
}
