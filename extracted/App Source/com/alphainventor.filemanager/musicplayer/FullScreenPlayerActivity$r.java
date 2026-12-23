// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.view.View;
import ax.c7.c;

class FullScreenPlayerActivity$r extends c {

    final FullScreenPlayerActivity Y;

    public FullScreenPlayerActivity$r(FullScreenPlayerActivity p0) {
        this.Y = p0;
        super();
        return;
    }

    public void a(View p0) {
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
        MediaControllerCompat$e var2 = var1.j();
        var2.j();
        a var3 = a.i();
        a$b var4 = var3.m("menu_music_player", "next");
        a$b var5 = var4.c("loc", "fullscreen_player");
        var5.e();
        return;
    }
}
