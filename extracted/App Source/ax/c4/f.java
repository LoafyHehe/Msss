// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c4.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c4;

import ax.k3.o;
import ax.m2.a0;

final class f {

    private final a0 a;
    private int b;

    public f() {
        super();
        a0 var1 = new a0(8);
        this.a = var1;
        return;
    }

    private long a(o p0) {
        byte[] var1 = this.a.f();
        p0.n(var1, 0, 1);
        byte[] var2 = this.a.f();
        if ((var2[0] & 255) == 0) {
            return -9223372036854775808L;
        }
        if (((var2[0] & 255) & 128) == 0) {
            continue;
        }
        byte[] var3 = this.a.f();
        p0.n(var3, 1, 0);
        if (0 < 0) {
            byte[] var4 = this.a.f();
            continue;
        }
        this.b = ((0 + 1) + this.b);
        return ((long) ((var2[0] & 255) & (~128)));
    }

    public boolean b(o p0) {
        long var1 = p0.getLength();
        if (Long.compare(var1, -1L) != 0) {
            if (Long.compare(var1, 1024L) <= 0) {
            }
        }
        byte[] var2 = this.a.f();
        p0.n(var2, 0, 4);
        long var3 = this.a.O();
        this.b = 4;
        if (Long.compare(var3, 440786851L) != 0) {
            this.b = (this.b + 1);
            if ((this.b + 1) == ((int) var1)) {
                return false;
            }
            byte[] var4 = this.a.f();
            p0.n(var4, 0, 1);
            byte[] var5 = this.a.f();
            continue;
        }
        long var6 = this.a(p0);
        if (Long.compare(var6, -9223372036854775808L) != 0) {
            if (Long.compare(var1, -1L) != 0) {
                if (Long.compare((((long) this.b) + var6), var1) < 0) {
                    if (Long.compare(((long) this.b), (((long) this.b) + var6)) < 0) {
                        long var7 = this.a(p0);
                        if (Long.compare(var7, -9223372036854775808L) == 0) {
                            return false;
                        }
                        long var8 = this.a(p0);
                        if (Long.compare(var8, 0L) >= 0) {
                            if (Long.compare(var8, 2147483647L) <= 0) {
                                if (Long.compare(var8, 0L) == 0) { continue; }
                                p0.f(((int) var8));
                                this.b = (this.b + ((int) var8));
                                continue;
                            }
                        }
                        return false;
                    }
                    if (Long.compare(((long) this.b), (((long) this.b) + var6)) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
