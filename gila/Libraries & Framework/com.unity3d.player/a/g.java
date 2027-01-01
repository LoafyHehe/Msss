// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.view.MotionEvent;
import android.view.SurfaceView;
import com.unity3d.player.UnityPlayerForActivityOrService;

public final class g extends SurfaceView {

    public float a;
    public final UnityPlayerForActivityOrService b;

    public g(UnityPlayerForActivityOrService p0) {
        Context var1 = p0.getContext();
        super(var1);
        this.b = p0;
        return;
    }

    public final boolean onCapturedPointerEvent(MotionEvent p0) {
        boolean var1 = this.b.injectEvent(p0);
        return var1;
    }

    public final boolean onGenericMotionEvent(MotionEvent p0) {
        if (Float.compare(this.a, 0) > 0) {
            boolean var1 = this.b.injectEvent(p0);
            return var1;
        }
        return false;
    }

    public void onMeasure(int p0, int p1) {
        if (Float.compare(this.a, 0) <= 0) {
            super.onMeasure(p0, p1);
            return;
        }
        int var1 = View$MeasureSpec.getSize(p0);
        int var2 = View$MeasureSpec.getSize(p1);
        if (var1 > 0) {
            if (var2 > 0) {
                int var3 = View$MeasureSpec.getMode(p0);
                if (var3 == -2147483648) {
                    int var4 = View$MeasureSpec.getMode(p1);
                    if (var4 == -2147483648) {
                        if (Float.compare((((float) var1) / ((float) var2)), this.a) >= 0) {
                        }
                        this.setMeasuredDimension(((int) (((float) var2) * this.a)), var2);
                        return;
                    }
                }
            }
        }
        super.onMeasure(p0, p1);
        return;
    }

    public final boolean onTouchEvent(MotionEvent p0) {
        if (Float.compare(this.a, 0) > 0) {
            boolean var1 = this.b.injectEvent(p0);
            return var1;
        }
        return false;
    }
}
