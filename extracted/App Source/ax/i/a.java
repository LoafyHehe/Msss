// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i;

import android.window.BackEvent;

public final class a {

    public static final a a;

    static {
        new Object();
        a.a = new Object();
        return;
    }

    public final BackEvent a(float p0, float p1, float p2, int p3) {
        new BackEvent(p0, p1, p2, p3);
        return new BackEvent(p0, p1, p2, p3);
    }

    public final float b(BackEvent p0) {
        Class var1 = p0.getClass();
        float var2 = p0.getProgress();
        return var2;
    }

    public final int c(BackEvent p0) {
        Class var1 = p0.getClass();
        int var2 = p0.getSwipeEdge();
        return var2;
    }

    public final float d(BackEvent p0) {
        Class var1 = p0.getClass();
        float var2 = p0.getTouchX();
        return var2;
    }

    public final float e(BackEvent p0) {
        Class var1 = p0.getClass();
        float var2 = p0.getTouchY();
        return var2;
    }
}
