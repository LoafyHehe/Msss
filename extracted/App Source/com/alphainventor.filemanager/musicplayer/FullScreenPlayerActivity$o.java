// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

class FullScreenPlayerActivity$o extends MediaBrowserCompat$c {

    final FullScreenPlayerActivity c;

    public FullScreenPlayerActivity$o(FullScreenPlayerActivity p0) {
        this.c = p0;
        super();
        return;
    }

    public void a() {
        String var1 = FullScreenPlayerActivity.Y();
        new Object[1][0] = "onConnected";
        b.a(var1, new Object[1]);
        MediaBrowserCompat var2 = FullScreenPlayerActivity.M(this.c);
        MediaSessionCompat$Token var3 = var2.c();
        FullScreenPlayerActivity.N(this.c, var3);
        return;
        String var5 = FullScreenPlayerActivity.Y();
        new Object[1][0] = "could not connect media controller";
        b.b(var5, var4, new Object[1]);
        return;
    }
}
