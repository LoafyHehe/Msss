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
        if (p1 > 0) {
        } else {
        }
        a.a(false);
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = new byte[1];
        this.e = p1;
        return;
    }

    private boolean o() {
        int var1 = this.a.read(this.d, 0, 1);
        if (var1 == -1) {
            return false;
        }
        if (((this.d[0] & this.d[0]) << (this.d[0] & this.d[0])) == 0) {
            return true;
        }
        if (((this.d[0] & this.d[0]) << (this.d[0] & this.d[0])) > 0) {
            int var2 = this.a.read(new byte[((this.d[0] & this.d[0]) << (this.d[0] & this.d[0]))], 0, ((this.d[0] & this.d[0]) << (this.d[0] & this.d[0])));
            if (var2 == -1) {
                return false;
            }
            continue;
        }
        if (((this.d[0] & this.d[0]) << (this.d[0] & this.d[0])) > 0) {
            if (new byte[((this.d[0] & this.d[0]) << (this.d[0] & this.d[0]))][(-1 + ((this.d[0] & this.d[0]) << (this.d[0] & this.d[0])))] == 0) {
                continue;
            }
        }
        if (((this.d[0] & this.d[0]) << (this.d[0] & this.d[0])) > 0) {
            a0 var3 = new a0(new byte[((this.d[0] & this.d[0]) << (this.d[0] & this.d[0]))], ((this.d[0] & this.d[0]) << (this.d[0] & this.d[0])));
            this.c.a(var3);
        }
        return true;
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
        if (this.e == 0) {
            boolean var1 = this.o();
            if (var1) {
                this.e = this.b;
            } else {
                return -1;
            }
        }
        int var2 = Math.min(this.e, p2);
        int var3 = this.a.read(p0, p1, var2);
        if (var3 != -1) {
            this.e = (this.e - var3);
        }
        return var3;
    }
}
