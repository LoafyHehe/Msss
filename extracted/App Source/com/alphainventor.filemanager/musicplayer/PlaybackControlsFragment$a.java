// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.musicplayer.PlaybackControlsFragment$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

class PlaybackControlsFragment$a implements Runnable {

    final PlaybackControlsFragment q;

    public PlaybackControlsFragment$a(PlaybackControlsFragment p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        Handler var1 = PlaybackControlsFragment.g3(this.q);
        Runnable var2 = PlaybackControlsFragment.e3(this.q);
        boolean var3 = var1.post(var2);
        return;
    }
}
