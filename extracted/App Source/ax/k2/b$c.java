// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k2.b$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k2;

import android.os.Handler;

class b$c implements AudioManager$OnAudioFocusChangeListener {

    private final AudioManager$OnAudioFocusChangeListener X;
    private final Handler q;

    public b$c(AudioManager$OnAudioFocusChangeListener p0, Handler p1) {
        new Object();
        new Object().X = p0;
        Looper var3 = p1.getLooper();
        Handler var4 = l0.z(var3, 0);
        new Object().q = var4;
        return;
    }

    public static void a(b$c p0, int p1) {
        p0.b(p1);
        return;
    }

    private void b(int p0) {
        this.X.onAudioFocusChange(p0);
        return;
    }

    public void onAudioFocusChange(int p0) {
        new c(this, p0);
        boolean var2 = l0.l1(this.q, new c(this, p0));
        return;
    }
}
