// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        b var1 = l.d("MUSIC PLAYER ACTIVITY LAUNCHED");
        StringBuilder var2 = new StringBuilder("data : ");
        Intent var3 = this.getIntent();
        Uri var4 = var3.getData();
        var2.append(var4);
        String var5 = var2.toString();
        b var6 = var1.g(var5);
        var6.h();
        Toast var7 = Toast.makeText(this, 2131951934, 1);
        var7.show();
        this.finish();
        return;
    }
}
