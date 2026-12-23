// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.db.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.db;

import java.nio.ByteBuffer;

public class b {

    private static final String e = "b";
    private int a;
    private int b;
    private int c;
    private byte d;

    public b() {
        new Object();
        return;
    }

    public byte a() {
        return this.d;
    }

    public int b() {
        return this.b;
    }

    public void c(ByteBuffer p0) {
        ByteBuffer var1 = p0.order(ByteOrder.LITTLE_ENDIAN);
        int var2 = p0.getInt();
        this.a = var2;
        if (var2 == 1396855637) {
            // jump to target [offset 23]
        }
        new StringBuilder("unexpected dCSWSignature ");
        StringBuilder var8 = new StringBuilder("unexpected dCSWSignature ").append(this.a);
        String var9 = new StringBuilder("unexpected dCSWSignature ").toString();
        int var10 = Log.e(b.e, var9);
        int var11 = p0.getInt();
        this.b = var11;
        int var13 = p0.getInt();
        this.c = var13;
        byte var15 = p0.get();
        this.d = var15;
        return;
    }
}
