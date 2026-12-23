// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.PlaybackControlsFragment$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.view.View;
import ax.c7.c;

class PlaybackControlsFragment$h extends c {

    final PlaybackControlsFragment Y;

    public PlaybackControlsFragment$h(PlaybackControlsFragment p0) {
        this.Y = p0;
        super();
        return;
    }

    public void a(View p0) {
        boolean var1 = this.Y.Z0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        n var5 = this.Y.h0();
        MediaControllerCompat var6 = var5.l0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 99]
        }
        MediaMetadataCompat var10 = var6.d();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        PlaybackStateCompat var14 = var6.e();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 4]
        }
        int var18 = 0.l();
        String var19 = PlaybackControlsFragment.R2();
        String var20 = d.c(var18, "Button pressed, in state ");
        new Object[1][0] = var20;
        b.a(var19, new Object[1]);
        int var23 = p0.getId();
        if (var23 != 2131362731) {
            // jump to target [offset 51]
        }
        String var27 = PlaybackControlsFragment.R2();
        String var28 = d.c(var18, "Play button pressed, in state ");
        new Object[1][0] = var28;
        b.a(var27, new Object[1]);
        if (var18 == 2) {
            // jump to target [offset 26]
        }
        if (var18 == 1) {
            // jump to target [offset 24]
        }
        if (var18 == null || var18 == 0) {
            // jump to target [offset 22]
        }
        if (var18 != 7) {
            // jump to target [offset 3]
        }
        if (var18 == 3) {
            // jump to target [offset 9]
        }
        if (var18 == 6) {
            // jump to target [offset 6]
        }
        if (var18 != 8) {
            // jump to target [offset 13]
        }
        PlaybackControlsFragment.S2(this.Y);
        return;
        PlaybackControlsFragment.n3(this.Y);
        return;
        PlaybackControlsFragment.i3(this.Y);
        return;
    }
}
