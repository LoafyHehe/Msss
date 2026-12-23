// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import ax.bb.a;
import ax.eb.b;
import ax.eb.e;
import java.nio.ByteBuffer;

public class d implements b {

    private static final String e = "d";
    private c a;
    private b b;
    private j c;
    private f d;

    private d(a p0, ByteBuffer p1) {
        new Object();
        c var2 = c.m(p1);
        new Object().a = var2;
        short var4 = var2.f();
        short var5 = new Object().a.b();
        j var6 = j.d(p0, var4);
        new Object().c = var6;
        new b(p0, new Object().a, new Object().c);
        new Object().b = new b(p0, new Object().a, new Object().c);
        f var10 = f.x(p0, new b(p0, new Object().a, new Object().c), new Object().a);
        new Object().d = var10;
        String var12 = new Object().a.toString();
        int var13 = Log.d(d.e, var12);
        return;
    }

    public static d f(a p0) {
        ByteBuffer var1 = ByteBuffer.allocate(512);
        p0.g(0L, r2, var1);
        Buffer var3 = var1.flip();
        byte var4 = var1.get(82);
        if (var4 != 70) {
            // jump to target [offset 80]
        }
        byte var8 = var1.get(83);
        if (var8 != 65) {
            // jump to target [offset 69]
        }
        byte var12 = var1.get(84);
        if (var12 != 84) {
            // jump to target [offset 60]
        }
        byte var16 = var1.get(85);
        if (var16 != 51) {
            // jump to target [offset 49]
        }
        byte var20 = var1.get(86);
        if (var20 != 50) {
            // jump to target [offset 38]
        }
        byte var24 = var1.get(87);
        if (var24 != 32) {
            // jump to target [offset 27]
        }
        byte var28 = var1.get(88);
        if (var28 != 32) {
            // jump to target [offset 18]
        }
        byte var32 = var1.get(89);
        if (var32 == 32) {
            // jump to target [offset 3]
        }
        new d(p0, var1);
        return new d(p0, var1);
        return 0;
    }

    public int a() {
        return 2;
    }

    public long b() {
        long var1 = this.a.j();
        short var2 = this.a.b();
        return var1;
    }

    public long c() {
        long var1 = this.b();
        long var2 = this.e();
        return var1;
    }

    public e d() {
        return this.d;
    }

    public long e() {
        long var1 = this.c.b();
        int var2 = this.a.a();
        return var1;
    }
}
