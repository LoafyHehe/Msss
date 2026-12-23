// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import java.util.HashMap;

public final class c$f implements IBinder$DeathRecipient {

    public final String a;
    public final int b;
    public final int c;
    public final c$o d;
    public final HashMap e;
    public c$e f;
    public final c g;

    public c$f(c p0, String p1, int p2, int p3, c$p p4) {
        new Object();
        new Object().g = p0;
        new HashMap();
        new Object().e = new HashMap();
        new Object().a = p1;
        new Object().b = p2;
        new Object().c = p3;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 26]
        }
        boolean var11 = TextUtils.isEmpty(p1);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 14]
        }
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 5]
        }
        r.a(p2, p3, p1);
        new Object().d = p4;
        return;
        g.l("packageName should be nonempty");
        throw Build$VERSION.SDK_INT;
        g.i("package shouldn't be null");
        throw Build$VERSION.SDK_INT;
    }

    public final void binderDied() {
        new c$f$a(this);
        boolean var2 = this.g.p0.post(new c$f$a(this));
        return;
    }
}
