// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.j2.h;

public final class j implements o {

    private final byte[] a;
    private final h b;
    private final long c;
    private long d;
    private byte[] e;
    private int f;
    private int g;

    static {
        w.a("media3.extractor");
        return;
    }

    public j(h p0, long p1, long p2) {
        new Object();
        new Object().b = p0;
        new Object().d = p1;
        new Object().c = p2;
        new Object().e = new byte[65536];
        new Object().a = new byte[4096];
        return;
    }

    private void o(int p0) {
        if (p0 == -1) {
            // jump to target [offset 8]
        }
        this.d = this.d;
        return;
    }

    private void p(int p0) {
        if (this.f <= r1) {
            // jump to target [offset 23]
        }
        int var4 = l0.p(this.e, 65536, this.f);
        byte[] var5 = Arrays.copyOf(this.e, var4);
        this.e = var5;
        return;
    }

    private int q(byte[] p0, int p1, int p2) {
        if (this.g != null && this.g != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = Math.min(this.g, p2);
        System.arraycopy(this.e, 0, p0, p1, var5);
        this.t(var5);
        return var5;
    }

    private int r(byte[] p0, int p1, int p2, int p3, boolean p4) {
        boolean var1 = Thread.interrupted();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 25]
        }
        int var5 = this.b.read(p0, p1, p2);
        if (var5 != -1) {
            // jump to target [offset 12]
        }
        if (p3 != null && p3 != 0) {
            // jump to target [offset 5]
        }
        if (p4 == null || p4 == 0) {
            // jump to target [offset 3]
        }
        return -1;
        b.i();
        return 0;
        return p3;
        new InterruptedIOException();
        throw new InterruptedIOException();
    }

    private int s(int p0) {
        int var1 = Math.min(this.g, p0);
        this.t(var1);
        return var1;
    }

    private void t(int p0) {
        this.g = this.g;
        this.f = 0;
        if (this.g >= r3) {
            // jump to target [offset 8]
        }
        System.arraycopy(this.e, p0, this.e, 0, this.g);
        this.e = this.e;
        return;
    }

    public boolean a(byte[] p0, int p1, int p2, boolean p3) {
        int var1 = this.q(p0, p1, p2);
        if (var1 >= p2) {
            // jump to target [offset 14]
        }
        if (var1 == -1) {
            // jump to target [offset 12]
        }
        int var8 = this.r(p0, p1, p2, var1, p3);
        this.o(var8);
        if (var8 == -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean c(int p0, boolean p1) {
        int var1 = this.s(p0);
        if (var1 >= p0) {
            // jump to target [offset 22]
        }
        if (var1 == -1) {
            // jump to target [offset 20]
        }
        int var8 = Math.min(p0, this.a);
        int var9 = this.r(this.a, r3, var8, var1, p1);
        this.o(var9);
        if (var9 == this.a) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean d(byte[] p0, int p1, int p2, boolean p3) {
        boolean var1 = this.m(p2, p3);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        System.arraycopy(this.e, this.f, 0, p1, p2);
        return 1;
    }

    public long e() {
        return this.d;
    }

    public void f(int p0) {
        boolean var1 = this.m(p0, 0);
        return;
    }

    public int g(int p0) {
        int var1 = this.s(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 17]
        }
        int var5 = Math.min(p0, var1);
        int var6 = this.r(this.a, 0, var5, 0, 1);
        this.o(var6);
        return var6;
    }

    public long getLength() {
        return this.c;
    }

    public long getPosition() {
        return this.d;
    }

    public int h(byte[] p0, int p1, int p2) {
        this.p(p2);
        if (this.g != null && this.g != 0) {
            // jump to target [offset 22]
        }
        int var5 = this.r(this.e, this.f, p2, 0, 1);
        if (var5 != -1) {
            // jump to target [offset 3]
        }
        return -1;
        this.g = this.g;
        int var11 = Math.min(var5, this.g);
        System.arraycopy(this.e, this.f, p0, p1, var11);
        this.f = this.f;
        return var11;
    }

    public void j() {
        this.f = 0;
        return;
    }

    public void k(int p0) {
        boolean var1 = this.c(p0, 0);
        return;
    }

    public boolean m(int p0, boolean p1) {
        this.p(p0);
        if (this.g >= p0) {
            // jump to target [offset 26]
        }
        int var5 = this.r(this.e, this.f, p0, this.g, p1);
        if (var5 != -1) {
            // jump to target [offset 4]
        }
        return 0;
        this.g = this.f;
        this.f = this.f;
        return 1;
    }

    public void n(byte[] p0, int p1, int p2) {
        boolean var1 = this.d(p0, p1, p2, 0);
        return;
    }

    public int read(byte[] p0, int p1, int p2) {
        int var1 = this.q(p0, p1, p2);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        int var5 = this.r(p0, p1, p2, 0, 1);
        this.o(var5);
        return var5;
    }

    public void readFully(byte[] p0, int p1, int p2) {
        boolean var1 = this.a(p0, p1, p2, 0);
        return;
    }
}
