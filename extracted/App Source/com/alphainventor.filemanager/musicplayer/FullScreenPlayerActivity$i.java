// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.alphainventor.filemanager.viewer.a;

class FullScreenPlayerActivity$i implements View$OnTouchListener {

    final GestureDetector X;
    final FullScreenPlayerActivity Y;
    final a q;

    public FullScreenPlayerActivity$i(FullScreenPlayerActivity p0, a p1, GestureDetector p2) {
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        super();
        return;
    }

    public boolean onTouch(View p0, MotionEvent p1) {
        boolean var1 = this.q.g(p1);
        boolean var2 = this.X.onTouchEvent(p1);
        boolean var3 = FullScreenPlayerActivity.h0(this.Y);
        if (var3) {
            int var4 = p1.getAction();
            if (var4 == 1) {
                FullScreenPlayerActivity.i0(this.Y);
            }
            return true;
        }
        boolean var5 = FullScreenPlayerActivity.k0(this.Y);
        if (var5) {
            int var6 = p1.getAction();
            if (var6 == 1) {
                FullScreenPlayerActivity.l0(this.Y);
            }
            return true;
        }
        return var2;
    }
}
