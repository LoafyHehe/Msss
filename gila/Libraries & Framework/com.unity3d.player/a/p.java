// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.unity3d.player.UnityPlayerForActivityOrService;
import com.unity3d.player.X;

public final class p extends FrameLayout {

    public final UnityPlayerForActivityOrService a;
    public final X b;

    public p(Context p0, UnityPlayerForActivityOrService p1) {
        super(p0);
        this.a = p1;
        X var1 = new X(p1);
        this.b = var1;
        this.addView(var1);
        return;
    }

    public final boolean onGenericMotionEvent(MotionEvent p0) {
        if (this.b.a != null) {
            if (Float.compare(this.b.a.a, 0) > 0) {
                return false;
            }
        }
        boolean var1 = this.a.injectEvent(p0);
        return var1;
    }

    public final boolean onKeyDown(int p0, KeyEvent p1) {
        boolean var1 = this.a.injectEvent(p1);
        return var1;
    }

    public final boolean onKeyLongPress(int p0, KeyEvent p1) {
        boolean var1 = this.a.injectEvent(p1);
        return var1;
    }

    public final boolean onKeyMultiple(int p0, int p1, KeyEvent p2) {
        boolean var1 = this.a.injectEvent(p2);
        return var1;
    }

    public final boolean onKeyUp(int p0, KeyEvent p1) {
        boolean var1 = this.a.injectEvent(p1);
        return var1;
    }

    public final boolean onTouchEvent(MotionEvent p0) {
        if (this.b.a != null) {
            if (Float.compare(this.b.a.a, 0) > 0) {
                return false;
            }
        }
        boolean var1 = this.a.injectEvent(p0);
        return var1;
    }
}
