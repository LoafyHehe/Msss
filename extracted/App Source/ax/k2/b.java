// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k2.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k2;

import android.media.AudioFocusRequest;
import android.os.Handler;
import ax.j2.c;

public final class b {

    private final int a;
    private final AudioManager$OnAudioFocusChangeListener b;
    private final Handler c;
    private final c d;
    private final boolean e;
    private final Object f;

    public b(int p0, AudioManager$OnAudioFocusChangeListener p1, Handler p2, c p3, boolean p4) {
        new Object();
        new Object().a = p0;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        if (Build$VERSION.SDK_INT >= 26) {
            // jump to target [offset 10]
        }
        new b$c(p1, p2);
        new Object().b = new b$c(p1, p2);
        new Object().b = p1;
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 32]
        }
        new AudioFocusRequest$Builder(p0);
        c$d var16 = p3.a();
        AudioFocusRequest$Builder var17 = new AudioFocusRequest$Builder(p0).setAudioAttributes(var16.a);
        AudioFocusRequest$Builder var18 = var17.setWillPauseWhenDucked(p4);
        AudioFocusRequest$Builder var19 = var18.setOnAudioFocusChangeListener(p1, p2);
        AudioFocusRequest var20 = var19.build();
        new Object().f = var20;
        return;
        new Object().f = 0;
        return;
    }

    public b$b a() {
        new b$b(this, 0);
        return new b$b(this, 0);
    }

    public c b() {
        return this.d;
    }

    public AudioFocusRequest c() {
        Object var1 = a.e(this.f);
        AudioFocusRequest var2 = b.f(var1);
        return var2;
    }

    public Handler d() {
        return this.c;
    }

    public int e() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof b) != null && (p0 instanceof b) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.a != p0.a) {
            // jump to target [offset 39]
        }
        if (this.e != p0.e) {
            // jump to target [offset 33]
        }
        boolean var15 = Objects.equals(this.b, p0.b);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 23]
        }
        boolean var19 = Objects.equals(this.c, p0.c);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 13]
        }
        boolean var23 = Objects.equals(this.d, p0.d);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public AudioManager$OnAudioFocusChangeListener f() {
        return this.b;
    }

    public boolean g() {
        return this.e;
    }

    public int hashCode() {
        Integer var1 = Integer.valueOf(this.a);
        Boolean var2 = Boolean.valueOf(this.e);
        array[idx] = var1;
        array[idx] = this.b;
        array[idx] = this.c;
        array[idx] = this.d;
        array[idx] = var2;
        int var8 = Objects.hash(new Object[5]);
        return var8;
    }
}
