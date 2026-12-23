// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g9.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g9;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.io.OutputStream;

public final class b extends FilterInputStream implements InputStreamRetargetInterface {

    private int X;
    private final long q;

    public b(InputStream p0, long p1) {
        new FilterInputStream(p0);
        new FilterInputStream(p0).q = p1;
        return;
    }

    private int a(int p0) {
        if (p0 < 0) {
            // jump to target [offset 8]
        }
        this.X = this.X;
        return p0;
        if (r4 > 0) {
            // jump to target [offset 3]
        }
        return p0;
        new StringBuilder("Failed to read all expected data, expected: ");
        StringBuilder var11 = new StringBuilder("Failed to read all expected data, expected: ").append(this.q, r1);
        StringBuilder var12 = new StringBuilder("Failed to read all expected data, expected: ").append(", but read: ");
        StringBuilder var13 = new StringBuilder("Failed to read all expected data, expected: ").append(this.X);
        String var14 = new StringBuilder("Failed to read all expected data, expected: ").toString();
        new IOException(var14);
        throw new IOException(var14);
    }

    public static InputStream b(InputStream p0, long p1) {
        new b(p0, p1, r3);
        return new b(p0, p1, r3);
    }

    public int available() {
        int var1 = this.in.available();
        long var2 = Math.max(this.q, r1, var1, r3);
        return r1;
        throw var2;
    }

    public int read() {
        int var1 = super.read();
        if (var1 < 0) {
            // jump to target [offset 4]
        }
        int var5 = this.a(-1);
        return var1;
        throw var1;
    }

    public int read(byte[] p0) {
        int var1 = this.read(p0, 0, r1);
        return var1;
    }

    public int read(byte[] p0, int p1, int p2) {
        int var1 = super.read(p0, p1, p2);
        int var2 = this.a(var1);
        return var2;
        throw var2;
    }

    public long transferTo(OutputStream p0) {
        long var1 = DesugarInputStream.transferTo(this, p0);
        return var1;
    }
}
