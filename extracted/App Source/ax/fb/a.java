// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import ax.bb.a;
import java.nio.ByteBuffer;

public class a {

    private static final String f = "a";
    private a a;
    private b b;
    private Long[] c;
    private long d;
    private long e;

    public a(long p0, a p1, b p2, c p3) {
        new Object();
        int var2 = Log.d(a.f, "Init a cluster chain, reading from FAT");
        new Object().b = p2;
        new Object().a = p1;
        int var5 = p3.a();
        new Object().d = "Init a cluster chain, reading from FAT";
        Long[] var7 = p2.c(p0, r5, "Init a cluster chain, reading from FAT", r2);
        new Object().c = var7;
        long var9 = p3.c();
        new Object().e = var9;
        int var11 = Log.d(a.f, "Finished init of a cluster chain");
        return;
    }

    private long b(long p0, int p1) {
        return p0;
    }

    public int a() {
        return this.c;
    }

    public long c() {
        return this.c;
    }

    public void d(long p0, ByteBuffer p1) {
        int var1 = p1.remaining();
        if (r5 == null || r5 == 0) {
            // jump to target [offset 128]
        }
        if (r5 == null || r5 == 0) {
            // jump to target [offset 40]
        }
        int var8 = Math.min(var1, r2);
        int var9 = p1.position();
        Buffer var10 = p1.limit(var9);
        long var11 = this.c[idx].longValue();
        long var12 = this.b(var11, r8, r4);
        this.a.g(var12, r4, p1);
        if (var1 <= 0) {
            // jump to target [offset 78]
        }
        long var17 = Math.min(this.d, this.a, var12, r4);
        int var18 = p1.position();
        Buffer var19 = p1.limit(var18);
        long var20 = this.c[idx].longValue();
        long var21 = this.b(var20, r4, 0);
        this.a.g(var21, r4, p1);
        StringBuilder var23 = y5.m("read index out of bounds :", r6, ":", var1, ":");
        StringBuilder var24 = var23.append(this.c);
        StringBuilder var25 = var23.append(":");
        StringBuilder var26 = var23.append(p0, r11);
        StringBuilder var27 = var23.append(":");
        StringBuilder var28 = var23.append(this.d, r11);
        String var29 = var23.toString();
        new IOException(var29);
        throw new IOException(var29);
        return;
        e.g("cluster size == 0");
        return;
    }

    public void e(int p0) {
        int var1 = this.a();
        if (p0 != var1) {
            // jump to target [offset 3]
        }
        return;
        if (p0 <= var1) {
            // jump to target [offset 21]
        }
        int var9 = Log.d(a.f, "grow chain");
        Long[] var10 = this.b.a(this.c, p0);
        this.c = var10;
        return;
        int var13 = Log.d(a.f, "shrink chain");
        Long[] var14 = this.b.b(this.c, var1);
        this.c = var14;
        return;
    }

    public void f(long p0) {
        this.e(r6);
        return;
    }

    public void g(long p0, ByteBuffer p1) {
        int var1 = p1.remaining();
        if (r3 == null || r3 == 0) {
            // jump to target [offset 40]
        }
        int var5 = Math.min(var1, r2);
        int var6 = p1.position();
        Buffer var7 = p1.limit(var6);
        long var8 = this.c[idx].longValue();
        long var9 = this.b(var8, r6, r3);
        this.a.j(var9, r6, p1);
        if (var1 <= 0) {
            // jump to target [offset 68]
        }
        long var14 = Math.min(this.d, this.a, var9, r6);
        int var15 = p1.position();
        Buffer var16 = p1.limit(var15);
        long var17 = this.c[idx].longValue();
        long var18 = this.b(var17, r6, 0);
        this.a.j(var18, r6, p1);
        new StringBuilder("ChainIndexError:");
        StringBuilder var21 = new StringBuilder("ChainIndexError:").append(r4);
        StringBuilder var22 = new StringBuilder("ChainIndexError:").append(":");
        StringBuilder var23 = new StringBuilder("ChainIndexError:").append(p0, r11);
        String var24 = new StringBuilder("ChainIndexError:").toString();
        new IOException(var24);
        throw new IOException(var24);
        return;
    }
}
