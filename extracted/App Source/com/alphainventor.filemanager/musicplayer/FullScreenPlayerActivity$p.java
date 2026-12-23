// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.view.View;
import ax.c7.c;

class FullScreenPlayerActivity$p extends c {

    final FullScreenPlayerActivity Y;

    public FullScreenPlayerActivity$p(FullScreenPlayerActivity p0) {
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
        int var3 = f.j(var2);
        ImageView var4 = FullScreenPlayerActivity.Q(this.Y);
        boolean var5 = var4.isAccessibilityFocused();
        if (var5) {
            if (var3 == 1) {
                ImageView var6 = FullScreenPlayerActivity.Q(this.Y);
                String var7 = this.Y.getString(2131952627);
                var6.announceForAccessibility(var7);
            } else {
                if (var3 == 0) {
                    ImageView var8 = FullScreenPlayerActivity.Q(this.Y);
                    String var9 = this.Y.getString(2131952626);
                    var8.announceForAccessibility(var9);
                }
            }
        }
        a var10 = a.i();
        a$b var11 = var10.m("menu_music_player", "shuffle");
        a$b var12 = var11.c("loc", "fullscreen_player");
        var12.e();
        return;
    }
}
