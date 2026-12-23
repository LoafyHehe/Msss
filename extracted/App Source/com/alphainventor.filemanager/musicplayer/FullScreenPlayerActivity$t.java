// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.view.View;
import ax.c7.c;

class FullScreenPlayerActivity$t extends c {

    final FullScreenPlayerActivity Y;

    public FullScreenPlayerActivity$t(FullScreenPlayerActivity p0) {
        this.Y = p0;
        super();
        return;
    }

    public void a(View p0) {
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
        if (var1 == null) {
            return;
        }
        MediaControllerCompat var2 = FullScreenPlayerActivity.P(this.Y);
        FullScreenPlayerActivity.T(this.Y, var2, false, false);
        return;
    }
}
