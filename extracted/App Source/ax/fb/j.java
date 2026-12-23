// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import ax.bb.a;
import java.nio.ByteBuffer;

class j {

    static int d = -1;
    private static int e = 0;
    private static int f = 484;
    private static int g = 508;
    private static int h = 488;
    private static int i = 492;
    private static int j = 1096897106;
    private static int k = 1631679090;
    private static int l = -1437270016;
    private static final String m = "j";
    private int a;
    private a b;
    private ByteBuffer c;

    private j(a p0, int p1) {
        new Object();
        new Object().b = p0;
        new Object().a = p1;
        ByteBuffer var4 = ByteBuffer.allocate(512);
        new Object().c = var4;
        ByteBuffer var6 = var4.order(ByteOrder.LITTLE_ENDIAN);
        p0.g(var4, ByteOrder.LITTLE_ENDIAN, new Object().c);
        Buffer var8 = new Object().c.clear();
        int var9 = new Object().c.getInt(j.e);
        if (var9 != j.j) {
            // jump to target [offset 27]
        }
        int var13 = new Object().c.getInt(j.f);
        if (var13 != j.k) {
            // jump to target [offset 15]
        }
        int var17 = new Object().c.getInt(j.g);
        if (var17 != j.l) {
            // jump to target [offset 3]
        }
        return;
        new b("invalid fs info structure!");
        throw new b("invalid fs info structure!");
    }

    public static j d(a p0, int p1) {
        new j(p0, p1);
        return new j(p0, p1);
    }

    public void a(long p0) {
        long var1 = this.b();
        if (r4 == null || r4 == 0) {
            // jump to target [offset 6]
        }
        this.e(var1, r1);
        return;
    }

    public long b() {
        int var1 = this.c.getInt(j.h);
        return var1;
    }

    public long c() {
        int var1 = this.c.getInt(j.i);
        return var1;
    }

    public void e(long p0) {
        ByteBuffer var1 = this.c.putInt(j.h, r4);
        return;
    }

    public void f(long p0) {
        ByteBuffer var1 = this.c.putInt(j.i, r4);
        return;
    }

    public void g() {
        int var1 = Log.d(j.m, "writing to device");
        this.b.j(this.a, r2, this.c);
        Buffer var3 = this.c.clear();
        return;
    }
}
