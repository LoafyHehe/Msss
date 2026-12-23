// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

class FullScreenPlayerActivity$n extends MediaControllerCompat$a {

    final FullScreenPlayerActivity d;

    public FullScreenPlayerActivity$n(FullScreenPlayerActivity p0) {
        this.d = p0;
        super();
        return;
    }

    public void c(Bundle p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        FullScreenPlayerActivity.z0(this.d, p0);
        return;
    }

    public void d(MediaMetadataCompat p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 21]
        }
        FullScreenPlayerActivity.u0(this.d, p0);
        FullScreenPlayerActivity.x0(this.d, p0);
        FullScreenPlayerActivity.y0(this.d);
        this.d.A1();
        return;
        this.d.finish();
        return;
    }

    public void e(PlaybackStateCompat p0) {
        String var1 = FullScreenPlayerActivity.Y();
        new Object[2][0] = "onPlaybackstate changed";
        new Object[2][1] = p0;
        b.a(var1, new Object[2]);
        FullScreenPlayerActivity.j0(this.d, p0);
        return;
    }

    public void h(int p0) {
        FullScreenPlayerActivity.A0(this.d, p0);
        FullScreenPlayerActivity.y0(this.d);
        return;
    }

    public void l(int p0) {
        FullScreenPlayerActivity.B0(this.d, p0);
        return;
    }
}
