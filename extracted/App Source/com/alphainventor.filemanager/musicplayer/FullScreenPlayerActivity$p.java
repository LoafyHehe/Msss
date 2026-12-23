// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        MediaControllerCompat var6 = FullScreenPlayerActivity.P(this.Y);
        int var7 = f.j(var6);
        ImageView var8 = FullScreenPlayerActivity.Q(this.Y);
        boolean var9 = var8.isAccessibilityFocused();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 44]
        }
        if (var7 != 1) {
            // jump to target [offset 21]
        }
        ImageView var16 = FullScreenPlayerActivity.Q(this.Y);
        String var17 = this.Y.getString(2131952627);
        var16.announceForAccessibility(var17);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 20]
        }
        ImageView var22 = FullScreenPlayerActivity.Q(this.Y);
        String var23 = this.Y.getString(2131952626);
        var22.announceForAccessibility(var23);
        a var25 = a.i();
        a$b var26 = var25.m("menu_music_player", "shuffle");
        a$b var27 = var26.c("loc", "fullscreen_player");
        var27.e();
        return;
    }
}
