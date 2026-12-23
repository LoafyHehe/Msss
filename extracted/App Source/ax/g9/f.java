// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g9.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g9;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.io.OutputStream;

public class f extends FilterInputStream implements InputStreamRetargetInterface {

    private int q;

    public f(InputStream p0) {
        new FilterInputStream(p0);
        new FilterInputStream(p0).q = -2147483648;
        return;
    }

    private long a(long p0) {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 5]
        }
        return -1L;
        if (this.q == -2147483648) {
            // jump to target [offset 8]
        }
        if (r3 <= 0) {
            // jump to target [offset 3]
        }
        return -1L;
    }

    private void b(long p0) {
        if (this.q == -2147483648) {
            // jump to target [offset 13]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 7]
        }
        this.q = p0;
        return;
    }

    public int available() {
        if (this.q != -2147483648) {
            // jump to target [offset 7]
        }
        int var4 = super.available();
        return var4;
        int var6 = super.available();
        int var7 = Math.min(var4, var6);
        return var7;
    }

    public void mark(int p0) {
        super.mark(p0);
        this.q = p0;
        return;
    }

    public int read() {
        long var1 = this.a(1L, r1);
        if (r6 != null && r6 != 0) {
            // jump to target [offset 4]
        }
        return -1;
        int var6 = super.read();
        this.b(-1, r1);
        return var6;
    }

    public int read(byte[] p0, int p1, int p2) {
        long var1 = this.a(r0, r1);
        if (p2 != -1) {
            // jump to target [offset 3]
        }
        return -1;
        int var6 = super.read(p0, p1, p2);
        this.b(p1, p2);
        return var6;
    }

    public void reset() {
        super.reset();
        this.q = -2147483648;
        return;
    }

    public long skip(long p0) {
        long var1 = this.a(p0, r5);
        if (r2 != null && r2 != 0) {
            // jump to target [offset 3]
        }
        return -1L;
        long var6 = super.skip(var1, r5);
        this.b(var6, r5);
        return var6;
    }

    public long transferTo(OutputStream p0) {
        long var1 = DesugarInputStream.transferTo(this, p0);
        return var1;
    }
}
