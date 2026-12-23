// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0 == null) {
            PlaybackControlsFragment.h3(this.d, null);
            return;
        }
        String var1 = PlaybackControlsFragment.R2();
        MediaDescriptionCompat var2 = p0.e();
        String var3 = var2.f();
        MediaDescriptionCompat var4 = p0.e();
        CharSequence var5 = var4.j();
        new Object[4][0] = "Received metadata state change to mediaId=";
        new Object[4][1] = var3;
        new Object[4][2] = " song=";
        new Object[4][3] = var5;
        b.a(var1, new Object[4]);
        b var7 = c.h();
        b var8 = var7.f();
        b var9 = var8.d("METADATA COULD NOT READ BITMAP");
        b var10 = var9.l(var6);
        var10.h();
        PlaybackControlsFragment.h3(this.d, p0);
        return;
    }

    public void e(PlaybackStateCompat p0) {
        String var1 = PlaybackControlsFragment.R2();
        int var2 = p0.l();
        Integer var3 = Integer.valueOf(var2);
        new Object[2][0] = "Received playback state change to state ";
        new Object[2][1] = var3;
        b.a(var1, new Object[2]);
        PlaybackControlsFragment.f3(this.d, p0, false);
        return;
    }

    public void f(List p0) {
        PlaybackControlsFragment.Q2(this.d);
        return;
    }
}
