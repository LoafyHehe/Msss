// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.os.FileObserver;

class a$b extends FileObserver {

    final a$c a;
    final a b;

    public a$b(a p0, String p1, a$c p2) {
        this.a = p2;
        this.b = p0;
        new FileObserver(p1);
        return;
    }

    public void onEvent(int p0, String p1) {
        boolean var1 = a$c.r(this.a);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 123]
        }
        boolean var5 = a$c.b(this.a);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        if (p0 != 32) {
            // jump to target [offset 15]
        }
        a.a(this.b, "observer : open");
        int var13 = a$c.g(this.a, 0);
        return;
        if (this.a != 8) {
            // jump to target [offset 17]
        }
        a.a(this.b, "observer : close write");
        a.d(this.b, this.a, 0);
        return;
        if (this.b != 1024) {
            // jump to target [offset 24]
        }
        a.a(this.b, "observer : delete_self");
        a.d(this.b, this.a, 0);
        a.b(this.b, this.a);
        return;
        if (this.b != 2) {
            // jump to target [offset 16]
        }
        a.a(this.b, "observer : modify");
        boolean var32 = a$c.p(this.a, 1);
        return;
        if (this.a != 32768) {
            // jump to target [offset 29]
        }
        a.a(this.b, "observer : ignored");
        int var38 = a$c.f(this.a);
        if (var38 > 0) {
            // jump to target [offset 14]
        }
        int var42 = a$c.h(this.a);
        a.b(this.b, this.a);
        return;
    }
}
