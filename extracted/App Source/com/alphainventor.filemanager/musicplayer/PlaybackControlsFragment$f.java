// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        String var2 = PlaybackControlsFragment.k3(this.b);
        boolean var3 = p0.equals(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 29]
        }
        String var7 = PlaybackControlsFragment.l3(this.b);
        boolean var8 = TextUtils.equals(this.a, var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        ImageView var12 = PlaybackControlsFragment.m3(this.b);
        var12.setImageResource(2131231132);
        return;
    }

    public void c(String p0, Bitmap p1, Bitmap p2, Bitmap p3) {
        String var1 = PlaybackControlsFragment.k3(this.b);
        boolean var2 = p0.equals(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 28]
        }
        String var6 = PlaybackControlsFragment.l3(this.b);
        boolean var7 = TextUtils.equals(this.a, var6);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 11]
        }
        ImageView var14 = PlaybackControlsFragment.m3(this.b);
        var14.setImageBitmap(p2);
        return;
    }
}
