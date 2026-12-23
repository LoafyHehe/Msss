// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.musicplayer.PlaybackControlsFragment$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.graphics.Bitmap;

class PlaybackControlsFragment$f extends a$b {

    final String a;
    final PlaybackControlsFragment b;

    public PlaybackControlsFragment$f(PlaybackControlsFragment p0, String p1) {
        this.a = p1;
        this.b = p0;
        super();
        return;
    }

    public void b(String p0, Exception p1) {
        super.b(p0, p1);
        String var1 = PlaybackControlsFragment.k3(this.b);
        boolean var2 = p0.equals(var1);
        if (var2) {
            String var3 = PlaybackControlsFragment.l3(this.b);
            boolean var4 = TextUtils.equals(this.a, var3);
            if (!var4) {
            } else {
                ImageView var5 = PlaybackControlsFragment.m3(this.b);
                var5.setImageResource(2131231132);
            }
        }
        return;
    }

    public void c(String p0, Bitmap p1, Bitmap p2, Bitmap p3) {
        String var1 = PlaybackControlsFragment.k3(this.b);
        boolean var2 = p0.equals(var1);
        if (var2) {
            String var3 = PlaybackControlsFragment.l3(this.b);
            boolean var4 = TextUtils.equals(this.a, var3);
            if (!var4) {
            } else {
                if (p3 != null) {
                    ImageView var5 = PlaybackControlsFragment.m3(this.b);
                    var5.setImageBitmap(p2);
                }
            }
        }
        return;
    }
}
