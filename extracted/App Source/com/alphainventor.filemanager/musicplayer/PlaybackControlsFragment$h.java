// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (!var1) {
        } else {
            n var2 = this.Y.h0();
            MediaControllerCompat var3 = var2.l0();
            if (var3 == null) { break; }
            MediaMetadataCompat var4 = var3.d();
            if (var4 == null) {
            } else {
                PlaybackStateCompat var5 = var3.e();
                if (var5 == null) {
                } else {
                    int var6 = var5.l();
                }
                String var7 = PlaybackControlsFragment.R2();
                String var8 = d.c(var6, "Button pressed, in state ");
                new Object[1][0] = var8;
                b.a(var7, new Object[1]);
                int var9 = p0.getId();
                if (var9 == 2131362731) {
                    String var10 = PlaybackControlsFragment.R2();
                    String var11 = d.c(var6, "Play button pressed, in state ");
                    new Object[1][0] = var11;
                    b.a(var10, new Object[1]);
                    if (var6 != 2) {
                        if (var6 != 1) {
                            if (var6 != 0) {
                                if (var6 != 7) { break; }
                                if (var6 == 3) { break; }
                                if (var6 == 6) { break; }
                                if (var6 != 8) { break; }
                                PlaybackControlsFragment.S2(this.Y);
                                return;
                            }
                        }
                    }
                    PlaybackControlsFragment.n3(this.Y);
                }
                return;
            }
        }
        PlaybackControlsFragment.i3(this.Y);
        return;
    }
}
