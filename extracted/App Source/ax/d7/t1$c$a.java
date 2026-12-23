// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.t1$c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.View;

class t1$c$a implements View$OnAttachStateChangeListener {

    final t1$c q;

    public t1$c$a(t1$c p0) {
        this.q = p0;
        new Object();
        return;
    }

    public void onViewAttachedToWindow(View p0) {
        Object var1 = p0.getTag();
        boolean var2 = Boolean.TRUE.equals(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        Drawable var6 = this.q.i.getDrawable();
        var6.start();
        return;
    }

    public void onViewDetachedFromWindow(View p0) {
        Drawable var1 = this.q.i.getDrawable();
        var1.stop();
        return;
    }
}
