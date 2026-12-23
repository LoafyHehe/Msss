// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.PlaybackControlsFragment$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.List;

class PlaybackControlsFragment$b extends MediaControllerCompat$a {

    final PlaybackControlsFragment d;

    public PlaybackControlsFragment$b(PlaybackControlsFragment p0) {
        this.d = p0;
        super();
        return;
    }

    public void c(Bundle p0) {
        PlaybackControlsFragment.Q2(this.d);
        return;
    }

    public void d(MediaMetadataCompat p0) {
        PlaybackControlsFragment.Q2(this.d);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 9]
        }
        PlaybackControlsFragment.h3(this.d, 0);
        return;
        String var7 = PlaybackControlsFragment.R2();
        MediaDescriptionCompat var8 = this.d.e();
        String var9 = var8.f();
        MediaDescriptionCompat var10 = this.d.e();
        CharSequence var11 = var10.j();
        new Object[4][0] = "Received metadata state change to mediaId=";
        new Object[4][1] = var9;
        new Object[4][2] = " song=";
        new Object[4][3] = var11;
        b.a(var7, new Object[4]);
        b var17 = c.h();
        b var18 = var17.f();
        b var19 = var18.d("METADATA COULD NOT READ BITMAP");
        b var20 = var19.l(var7);
        var20.h();
        PlaybackControlsFragment.h3(this.d, this.d);
        return;
    }

    public void e(PlaybackStateCompat p0) {
        String var1 = PlaybackControlsFragment.R2();
        int var2 = p0.l();
        Integer var3 = Integer.valueOf(var2);
        new Object[2][0] = "Received playback state change to state ";
        new Object[2][1] = var3;
        b.a(var1, new Object[2]);
        PlaybackControlsFragment.f3(this.d, p0, 0);
        return;
    }

    public void f(List p0) {
        PlaybackControlsFragment.Q2(this.d);
        return;
    }
}
