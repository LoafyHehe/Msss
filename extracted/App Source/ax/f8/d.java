// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f8.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f8;

import android.content.Context;
import ax.c9.f;
import ax.l8.i;
import ax.m8.b;
import ax.m8.d;
import ax.n8.h;
import ax.n8.i;
import ax.o8.a;
import ax.z8.d;
import java.util.Map;

public final class d {

    private final Map a;
    private i b;
    private d c;
    private b d;
    private h e;
    private a f;
    private a g;
    private a$a h;
    private i i;
    private d j;
    private int k;
    private f l;
    private l$b m;

    public d() {
        new Object();
        new a();
        new Object().a = new a();
        new Object().k = 4;
        new f();
        new Object().l = new f();
        return;
    }

    public c a(Context p0) {
        if (this.f != null && this.f != 0) {
            // jump to target [offset 8]
        }
        a var4 = a.r();
        this.f = var4;
        if (this.g != null && this.g != 0) {
            // jump to target [offset 8]
        }
        a var9 = a.d();
        this.g = var9;
        if (this.i != null && this.i != 0) {
            // jump to target [offset 13]
        }
        new i$a(p0);
        i var15 = new i$a(p0).i();
        this.i = var15;
        if (this.j != null && this.j != 0) {
            // jump to target [offset 9]
        }
        new f();
        this.j = new f();
        if (this.c != null && this.c != 0) {
            // jump to target [offset 25]
        }
        int var25 = this.i.c();
        if (var25 <= 0) {
            // jump to target [offset 10]
        }
        new j(var25);
        this.c = new j(var25);
        new e();
        this.c = new e();
        if (this.d != null && this.d != 0) {
            // jump to target [offset 15]
        }
        int var36 = this.i.b();
        new i(var36);
        this.d = new i(var36);
        if (this.e != null && this.e != 0) {
            // jump to target [offset 15]
        }
        int var42 = this.i.e();
        new g(var42);
        this.e = new g(var42);
        if (this.h != null && this.h != 0) {
            // jump to target [offset 9]
        }
        new f(p0);
        this.h = new f(p0);
        if (this.b != null && this.b != 0) {
            // jump to target [offset 19]
        }
        a var53 = a.x();
        new i(this.e, new f(p0), this.g, this.f, var53);
        this.b = new i(this.e, new f(p0), this.g, this.f, var53);
        new l(this.m);
        f var57 = this.l.G();
        new c(p0, this.b, this.e, this.c, this.d, new l(this.m), this.j, this.k, var57, this.a);
        return new c(p0, this.b, this.e, this.c, this.d, new l(this.m), this.j, this.k, var57, this.a);
    }

    public d b(l$b p0) {
        this.m = p0;
        return this;
    }
}
