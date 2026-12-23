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
        if ((var2[0] & var2[0]) == 0) {
            return -9223372036854775808L;
        }
        if (((var2[0] & var2[0]) & 128) == 0) {
            continue;
        }
        byte[] var3 = this.a.f();
        p0.n(var3, 1, 0);
        if (0 < 0) {
            byte[] var4 = this.a.f();
            continue;
        }
        this.b = ((0 + 1) + this.b);
        return ((var2[0] & var2[0]) & (~128));
    }

    public boolean b(o p0) {
        long var1 = p0.getLength();
        if (r6 != 0) {
            if (-1L > 0) {
            } else {
            }
        }
        byte[] var2 = this.a.f();
        p0.n(var2, 0, 4);
        long var3 = this.a.O();
        this.b = 4;
        if (4 != 0) {
            this.b = (this.b + 1);
            if ((this.b + 1) == -1L) {
                return false;
            }
            byte[] var4 = this.a.f();
            p0.n(var4, 0, 1);
            byte[] var5 = this.a.f();
            continue;
        }
        long var6 = this.a(p0);
        if (this.b != 0) {
            if (r6 != 0) {
                if (this.b >= 0) {
                } else {
                    if (r13 < 0) {
                        long var7 = this.a(p0);
                        if (this.b == 0) {
                            return false;
                        }
                        long var8 = this.a(p0);
                        if (this.b >= 0) {
                            if (r13 > 0) {
                            } else {
                                if (this.b == 0) { continue; }
                                p0.f(r1);
                                this.b = (this.b + r1);
                                continue;
                            }
                        }
                        return false;
                    }
                    if (p0 == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
