// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import ax.x6.o0;
import com.alphainventor.filemanager.file.j;

public class c {

    private static c d;
    private o0 a;
    private String b;
    private long c;

    public c() {
        new Object();
        return;
    }

    public static c b() {
        if (c.d != null && c.d != 0) {
            // jump to target [offset 9]
        }
        new c();
        c.d = new c();
        return new c();
    }

    private boolean e() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean f(o0 p0, String p1) {
        if (p0 != this.a) {
            // jump to target [offset 14]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 10]
        }
        boolean var7 = this.b.equals(p1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void a() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
        return;
    }

    public long c(o0 p0, String p1) {
        boolean var1 = this.f(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return this.c;
        return 0L;
    }

    public long d(j p0) {
        o0 var1 = p0.I();
        String var2 = p0.v();
        long var3 = this.c(var1, var2);
        return var3;
    }

    public void g(o0 p0, String p1, long p2) {
        boolean var1 = this.f(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        if (var1 <= 0) {
            // jump to target [offset 4]
        }
        this.c = p2;
        return;
        this.a = this.c;
        this.b = p1;
        this.c = p2;
        return;
    }

    public void h(j p0, long p1) {
        o0 var1 = p0.I();
        String var2 = p0.v();
        this.g(var1, var2, p1, r4);
        return;
    }

    public void i(o0 p0, String p1, long p2) {
        boolean var1 = this.f(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        if (var1 <= 0) {
            // jump to target [offset 14]
        }
        this.c = p2;
        return;
        boolean var10 = this.e();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 5]
        }
        this.g(this.c, p1, p2, r5);
        return;
    }

    public void j(j p0, long p1) {
        o0 var1 = p0.I();
        String var2 = p0.v();
        this.i(var1, var2, p1, r4);
        return;
    }
}
