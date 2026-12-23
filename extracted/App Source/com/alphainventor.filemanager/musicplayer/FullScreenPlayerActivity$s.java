// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.view.View;
import ax.c7.c;

class FullScreenPlayerActivity$s extends c {

    final FullScreenPlayerActivity Y;

    public FullScreenPlayerActivity$s(FullScreenPlayerActivity p0) {
        this.Y = p0;
        super();
        return;
    }

    public void a(View p0) {
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
        MediaControllerCompat$e var2 = var1.j();
        var2.k();
        a var4 = a.i();
        a$b var5 = var4.m("menu_music_player", "prev");
        a$b var6 = var5.c("loc", "fullscreen_player");
        var6.e();
        return;
    }
}
