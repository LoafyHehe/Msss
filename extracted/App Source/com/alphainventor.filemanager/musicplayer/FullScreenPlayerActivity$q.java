// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.view.View;
import ax.c7.c;

class FullScreenPlayerActivity$q extends c {

    final FullScreenPlayerActivity Y;

    public FullScreenPlayerActivity$q(FullScreenPlayerActivity p0) {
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
        int var3 = f.i(var2);
        ImageView var4 = FullScreenPlayerActivity.R(this.Y);
        boolean var5 = var4.isAccessibilityFocused();
        if (var5) {
            if (var3 == 2) {
                ImageView var6 = FullScreenPlayerActivity.R(this.Y);
                String var7 = this.Y.getString(2131952557);
                var6.announceForAccessibility(var7);
            } else {
                if (var3 == 0) {
                    ImageView var8 = FullScreenPlayerActivity.R(this.Y);
                    String var9 = this.Y.getString(2131952558);
                    var8.announceForAccessibility(var9);
                } else {
                    if (var3 == 1) {
                        ImageView var10 = FullScreenPlayerActivity.R(this.Y);
                        String var11 = this.Y.getString(2131952561);
                        var10.announceForAccessibility(var11);
                    } else {
                        if (var3 == 3) {
                            ImageView var12 = FullScreenPlayerActivity.R(this.Y);
                            String var13 = this.Y.getString(2131952559);
                            var12.announceForAccessibility(var13);
                        }
                    }
                }
            }
        }
        a var14 = a.i();
        a$b var15 = var14.m("menu_music_player", "repeat");
        a$b var16 = var15.c("loc", "fullscreen_player");
        var16.e();
        return;
    }
}
