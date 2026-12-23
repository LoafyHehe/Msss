// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.c$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.media.AudioAttributes;

public final class c$d {

    public final AudioAttributes a;

    private c$d(c p0) {
        new Object();
        new AudioAttributes$Builder();
        AudioAttributes$Builder var3 = new AudioAttributes$Builder().setContentType(p0.a);
        AudioAttributes$Builder var4 = var3.setFlags(p0.b);
        AudioAttributes$Builder var5 = var4.setUsage(p0.c);
        if (Build$VERSION.SDK_INT < 29) {
            // jump to target [offset 7]
        }
        c$b.a(var5, p0.d);
        if (Build$VERSION.SDK_INT < 32) {
            // jump to target [offset 12]
        }
        c$c.b(var5, p0.e);
        c$c.a(var5, p0.f);
        AudioAttributes var15 = var5.build();
        new Object().a = var15;
        return;
    }

    public c$d(c p0, c$a p1) {
        new c$d(p0);
        return;
    }
}
