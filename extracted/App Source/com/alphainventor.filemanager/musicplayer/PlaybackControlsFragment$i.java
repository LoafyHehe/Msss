// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p2) {
            ProgressBar var1 = PlaybackControlsFragment.T2(this.a);
            var1.setProgress(p1);
            boolean var2 = PlaybackControlsFragment.U2(this.a);
            if (!var2) {
                PlaybackControlsFragment.W2(this.a, p1);
            }
        }
        return;
    }

    public void onStartTrackingTouch(SeekBar p0) {
        boolean var1 = PlaybackControlsFragment.V2(this.a, true);
        MediaControllerCompat var2 = PlaybackControlsFragment.X2(this.a);
        if (var2 == null) {
        } else {
            MediaMetadataCompat var3 = var2.d();
        }
        if (var3 == null) {
        } else {
            MediaDescriptionCompat var4 = var3.e();
            String var5 = var4.f();
        }
        String var6 = PlaybackControlsFragment.Z2(this.a, var5);
        if (var3 == null) {
        } else {
            String var7 = var3.j("__PLAYLIST_ID__");
        }
        String var8 = PlaybackControlsFragment.b3(this.a, var7);
        return;
    }

    public void onStopTrackingTouch(SeekBar p0) {
        MediaControllerCompat var1 = PlaybackControlsFragment.X2(this.a);
        if (var1 == null) {
        } else {
            MediaMetadataCompat var2 = var1.d();
        }
        if (var2 != null) {
            String var3 = PlaybackControlsFragment.Y2(this.a);
            if (var3 != null) {
                String var4 = PlaybackControlsFragment.Y2(this.a);
                MediaDescriptionCompat var5 = var2.e();
                String var6 = var5.f();
                boolean var7 = TextUtils.equals(var4, var6);
                if (var7) {
                    String var8 = PlaybackControlsFragment.a3(this.a);
                    String var9 = var2.j("__PLAYLIST_ID__");
                    boolean var10 = TextUtils.equals(var8, var9);
                    if (var10) {
                    } else {
                    }
                }
            }
        }
        boolean var11 = PlaybackControlsFragment.V2(this.a, false);
        boolean var12 = PlaybackControlsFragment.c3(this.a);
        if (!var12) {
            if (0 != 0) {
                int var13 = p0.getProgress();
                PlaybackControlsFragment.W2(this.a, var13);
                return;
            }
        }
        PlaybackControlsFragment.d3(this.a);
        return;
    }
}
