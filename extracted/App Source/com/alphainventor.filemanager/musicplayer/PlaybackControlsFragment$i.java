// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.PlaybackControlsFragment$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.widget.SeekBar;

class PlaybackControlsFragment$i implements SeekBar$OnSeekBarChangeListener {

    final PlaybackControlsFragment a;

    public PlaybackControlsFragment$i(PlaybackControlsFragment p0) {
        this.a = p0;
        super();
        return;
    }

    public void onProgressChanged(SeekBar p0, int p1, boolean p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 24]
        }
        ProgressBar var4 = PlaybackControlsFragment.T2(this.a);
        var4.setProgress(p1);
        boolean var6 = PlaybackControlsFragment.U2(this.a);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 7]
        }
        PlaybackControlsFragment.W2(this.a, p1);
        return;
    }

    public void onStartTrackingTouch(SeekBar p0) {
        boolean var1 = PlaybackControlsFragment.V2(this.a, 1);
        MediaControllerCompat var2 = PlaybackControlsFragment.X2(this.a);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 4]
        }
        MediaMetadataCompat var6 = 0.d();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        MediaDescriptionCompat var10 = var6.e();
        String var11 = var10.f();
        String var12 = PlaybackControlsFragment.Z2(this.a, var11);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        String var16 = var6.j("__PLAYLIST_ID__");
        String var17 = PlaybackControlsFragment.b3(this.a, var16);
        return;
    }

    public void onStopTrackingTouch(SeekBar p0) {
        MediaControllerCompat var1 = PlaybackControlsFragment.X2(this.a);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        MediaMetadataCompat var5 = 0.d();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 50]
        }
        String var9 = PlaybackControlsFragment.Y2(this.a);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 42]
        }
        String var13 = PlaybackControlsFragment.Y2(this.a);
        MediaDescriptionCompat var14 = var5.e();
        String var15 = var14.f();
        boolean var16 = TextUtils.equals(var13, var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 22]
        }
        String var20 = PlaybackControlsFragment.a3(this.a);
        String var21 = var5.j("__PLAYLIST_ID__");
        boolean var22 = TextUtils.equals(var20, var21);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 4]
        }
        boolean var26 = PlaybackControlsFragment.V2(this.a, 0);
        boolean var27 = PlaybackControlsFragment.c3(this.a);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 14]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 12]
        }
        int var34 = p0.getProgress();
        PlaybackControlsFragment.W2(this.a, var34);
        return;
        PlaybackControlsFragment.d3(this.a);
        return;
    }
}
