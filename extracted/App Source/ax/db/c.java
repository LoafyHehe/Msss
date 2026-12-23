// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.db.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.db;

import java.nio.ByteBuffer;

public class c extends a {

    private byte g;

    public c(byte p0) {
        new a(p0, a$a.q, 0, 6);
        new a(p0, a$a.q, 0, 6).g = p0;
        return;
    }

    public void d(ByteBuffer p0) {
        super.d(p0);
        ByteBuffer var2 = p0.put(18);
        ByteBuffer var3 = p0.put(0);
        ByteBuffer var4 = p0.put(0);
        ByteBuffer var5 = p0.put(0);
        ByteBuffer var6 = p0.put(this.g);
        return;
    }
}
