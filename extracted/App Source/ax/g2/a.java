// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.media.AudioFocusRequest;
import android.os.Handler;
import androidx.media.AudioAttributesCompat;
import ax.na.b;

public final class a {

    public static final int e;
    public final AudioManager$OnAudioFocusChangeListener a;
    public final Handler b;
    public final AudioAttributesCompat c;
    public final Object d;

    static {
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 8]
        }
        new AudioAttributesImplApi21$a();
        new AudioAttributesImplApi21$a();
        AudioAttributesImpl$a var6 = new AudioAttributesImplApi21$a().a();
        AudioAttributesImpl var7 = new AudioAttributesImplApi21$a().build();
        return;
    }

    public a(b p0, Handler p1, AudioAttributesCompat p2) {
        new Object();
        new Object().b = p1;
        new Object().c = p2;
        if (Build$VERSION.SDK_INT >= 26) {
            // jump to target [offset 21]
        }
        Looper var7 = p1.getLooper();
        Looper var8 = Looper.getMainLooper();
        if (var7 == var8) {
            // jump to target [offset 11]
        }
        new a$b(p0, p1);
        new Object().a = new a$b(p0, p1);
        new Object().a = new a$b(p0, p1);
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 19]
        }
        Object var18 = p2.a.b();
        AudioFocusRequest var19 = a$a.a(1, var18, 0, new a$b(p0, p1), p1);
        new Object().d = var19;
        return;
        new Object().d = 0;
        return;
    }

    public final AudioFocusRequest a() {
        AudioFocusRequest var1 = b.f(this.d);
        return var1;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        if ((p0 instanceof a) != null && (p0 instanceof a) != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = Objects.equals(this.a, p0.a);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 24]
        }
        boolean var11 = this.b.equals(p0.b);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 14]
        }
        boolean var15 = this.c.equals(p0.c);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        Integer var1 = Integer.valueOf(1);
        array[idx] = var1;
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        array[idx] = Boolean.FALSE;
        int var7 = Objects.hash(new Object[5]);
        return var7;
    }
}
