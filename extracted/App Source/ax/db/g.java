// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.db.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.db;

import java.nio.ByteBuffer;

public class g {

    private int a;
    private int b;

    private g() {
        new Object();
        return;
    }

    public static g c(ByteBuffer p0) {
        ByteBuffer var1 = p0.order(ByteOrder.BIG_ENDIAN);
        new g();
        int var3 = p0.getInt();
        new g().a = var3;
        int var5 = p0.getInt();
        new g().b = var5;
        return new g();
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }
}
