// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k;

import androidx.lifecycle.g;
import ax.b2.f;
import ax.l.a;

public final class d implements g {

    public final String X;
    public final b Y;
    public final a Z;
    public final e q;

    public d(e p0, String p1, b p2, a p3) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        return;
    }

    public final void b(f p0, e$a p1) {
        if (e$a.ON_START != p1) {
            // jump to target [offset 53]
        }
        new e$a(this.Z, this.Y);
        Object var5 = this.q.e.put(this.X, new e$a(this.Z, this.Y));
        boolean var6 = this.q.f.containsKey(this.X);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 12]
        }
        Object var10 = this.q.f.get(this.X);
        Object var11 = this.q.f.remove(this.X);
        this.Y.a(var10);
        Object var13 = b.a(this.q.g, this.X);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 32]
        }
        this.q.g.remove(this.X);
        Object var18 = this.Z.c(var13.q, var13.X);
        this.Y.a(var18);
        return;
        if (e$a.ON_STOP != this.Z) {
            // jump to target [offset 6]
        }
        Object var24 = this.q.e.remove(this.X);
        return;
        if (e$a.ON_DESTROY != this.Z) {
            // jump to target [offset 5]
        }
        var18.e(this.X);
        return;
    }
}
