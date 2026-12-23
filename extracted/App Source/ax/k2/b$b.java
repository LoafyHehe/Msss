// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k2.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k2;

import android.os.Handler;
import ax.j2.c;

public final class b$b {

    private int a;
    private AudioManager$OnAudioFocusChangeListener b;
    private Handler c;
    private c d;
    private boolean e;

    public b$b(int p0) {
        new Object();
        new Object().d = c.h;
        new Object().a = p0;
        return;
    }

    private b$b(b p0) {
        new Object();
        int var2 = p0.e();
        new Object().a = var2;
        AudioManager$OnAudioFocusChangeListener var4 = p0.f();
        new Object().b = var4;
        Handler var6 = p0.d();
        new Object().c = var6;
        c var8 = p0.b();
        new Object().d = var8;
        boolean var10 = p0.g();
        new Object().e = var10;
        return;
    }

    public b$b(b p0, b$a p1) {
        new b$b(p0);
        return;
    }

    public b a() {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 22]
        }
        Object var4 = a.e(this.c);
        new b(this.a, this.b, var4, this.d, this.e);
        return new b(this.a, this.b, var4, this.d, this.e);
        d.u("Can't build an AudioFocusRequestCompat instance without a listener");
        return 0;
    }

    public b$b b(c p0) {
        Object var1 = a.e(p0);
        this.d = p0;
        return this;
    }

    public b$b c(AudioManager$OnAudioFocusChangeListener p0, Handler p1) {
        Object var1 = a.e(p0);
        Object var2 = a.e(p1);
        this.b = p0;
        this.c = p1;
        return this;
    }

    public b$b d(boolean p0) {
        this.e = p0;
        return this;
    }
}
