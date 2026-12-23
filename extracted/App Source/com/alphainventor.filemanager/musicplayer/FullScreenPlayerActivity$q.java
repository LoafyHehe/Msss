// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        MediaControllerCompat var6 = FullScreenPlayerActivity.P(this.Y);
        int var7 = f.i(var6);
        ImageView var8 = FullScreenPlayerActivity.R(this.Y);
        boolean var9 = var8.isAccessibilityFocused();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 88]
        }
        if (var7 != 2) {
            // jump to target [offset 21]
        }
        ImageView var16 = FullScreenPlayerActivity.R(this.Y);
        String var17 = this.Y.getString(2131952557);
        var16.announceForAccessibility(var17);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 21]
        }
        ImageView var22 = FullScreenPlayerActivity.R(this.Y);
        String var23 = this.Y.getString(2131952558);
        var22.announceForAccessibility(var23);
        if (var22 != 1) {
            // jump to target [offset 21]
        }
        ImageView var28 = FullScreenPlayerActivity.R(this.Y);
        String var29 = this.Y.getString(2131952561);
        var28.announceForAccessibility(var29);
        if (var28 != 3) {
            // jump to target [offset 20]
        }
        ImageView var34 = FullScreenPlayerActivity.R(this.Y);
        String var35 = this.Y.getString(2131952559);
        var34.announceForAccessibility(var35);
        a var37 = a.i();
        a$b var38 = var37.m("menu_music_player", "repeat");
        a$b var39 = var38.c("loc", "fullscreen_player");
        var39.e();
        return;
    }
}
