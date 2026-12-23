// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.MusicPlayer (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.os.Bundle;
import ax.n.e;

public class MusicPlayer extends e {

    public MusicPlayer() {
        super();
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        b var2 = l.d("MUSIC PLAYER ACTIVITY LAUNCHED");
        StringBuilder var3 = new StringBuilder("data : ");
        Intent var4 = this.getIntent();
        Uri var5 = var4.getData();
        StringBuilder var6 = var3.append(var5);
        String var7 = var3.toString();
        b var8 = var2.g(var7);
        var8.h();
        Toast var10 = Toast.makeText(this, 2131951934, 1);
        var10.show();
        this.finish();
        return;
    }
}
