// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.db.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.db;

import java.nio.ByteBuffer;

public abstract class a {

    private int a;
    protected int b;
    private byte c;
    private byte d;
    private byte e;
    private a$a f;

    public a(int p0, a$a p1, byte p2, byte p3) {
        new Object();
        new Object().b = p0;
        new Object().f = p1;
        if (p1 != a$a.q) {
            // jump to target [offset 6]
        }
        new Object().c = -128;
        new Object().d = p2;
        new Object().e = p3;
        return;
    }

    public a$a a() {
        return this.f;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public void d(ByteBuffer p0) {
        ByteBuffer var1 = p0.order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer var2 = p0.putInt(1128420181);
        ByteBuffer var3 = p0.putInt(this.a);
        ByteBuffer var4 = p0.putInt(this.b);
        ByteBuffer var5 = p0.put(this.c);
        ByteBuffer var6 = p0.put(this.d);
        ByteBuffer var7 = p0.put(this.e);
        return;
    }
}
