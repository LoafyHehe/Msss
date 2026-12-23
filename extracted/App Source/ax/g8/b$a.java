// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g8.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g8;

import java.io.ByteArrayOutputStream;

class b$a extends ByteArrayOutputStream {

    final b q;

    public b$a(b p0, int p1) {
        this.q = p0;
        new ByteArrayOutputStream(p1);
        return;
    }

    public String toString() {
        if (this.count <= 0) {
            // jump to target [offset 14]
        }
        if (this.buf[idx] != 13) {
            // jump to target [offset 4]
        }
        Charset var7 = b.a(this.q);
        String var8 = var7.name();
        new String(this.buf, 0, this.count, var8);
        return new String(this.buf, 0, this.count, var8);
        new AssertionError(this.count);
        throw new AssertionError(this.count);
    }
}
