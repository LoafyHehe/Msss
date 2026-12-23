// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.net.Uri;
import ax.o2.f;
import ax.o2.j;
import ax.o2.y;
import java.util.Map;

final class x implements f {

    private final f a;
    private final int b;
    private final x$a c;
    private final byte[] d;
    private int e;

    public x(f p0, int p1, x$a p2) {
        super();
        if (p1 <= 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = new byte[1];
        this.e = p1;
        return;
    }

    private boolean o() {
        int var1 = this.a.read(this.d, 0, 1);
        if (var1 != -1) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.d[0] != null && this.d[0] != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (this.d[0] <= 0) {
            // jump to target [offset 14]
        }
        int var13 = this.a.read(new byte[this.d[0]], 0, this.d[0]);
        if (var13 != -1) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.d[0] <= 0) {
            // jump to target [offset 11]
        }
        if (new byte[this.d[0]][-1] != null && new byte[this.d[0]][-1] != 0) {
            // jump to target [offset 5]
        }
        if (this.d[0] <= 0) {
            // jump to target [offset 12]
        }
        a0 var27 = new a0(new byte[this.d[0]], this.d[0]);
        this.c.a(var27);
        return 1;
    }

    public long b(j p0) {
        UnsupportedOperationException var1 = new UnsupportedOperationException();
        throw var1;
    }

    public void close() {
        UnsupportedOperationException var1 = new UnsupportedOperationException();
        throw var1;
    }

    public Uri getUri() {
        Uri var1 = this.a.getUri();
        return var1;
    }

    public Map i() {
        Map var1 = this.a.i();
        return var1;
    }

    public void l(y p0) {
        Object var1 = a.e(p0);
        this.a.l(p0);
        return;
    }

    public int read(byte[] p0, int p1, int p2) {
        if (this.e != null && this.e != 0) {
            // jump to target [offset 14]
        }
        boolean var4 = this.o();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        this.e = this.b;
        return -1;
        int var10 = Math.min(this.b, p2);
        int var11 = this.a.read(p0, p1, var10);
        if (var11 == -1) {
            // jump to target [offset 7]
        }
        this.e = this.e;
        return var11;
    }
}
