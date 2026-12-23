// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.WallpaperActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.os.Bundle;
import ax.n.e;

public class WallpaperActivity extends e {

    public WallpaperActivity() {
        super();
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        Intent var1 = this.getIntent();
        WallpaperManager var2 = WallpaperManager.getInstance(this);
        if (var2 != null) {
            Uri var3 = var1.getData();
            if (var3 != null) {
                Uri var4 = var1.getData();
                Intent var5 = var2.getCropAndSetWallpaperIntent(var4);
                this.startActivity(var5);
            } else {
                Toast var6 = Toast.makeText(this, 2131951934, 1);
                var6.show();
                Toast var7 = Toast.makeText(this, 2131951934, 1);
                var7.show();
            }
        }
        this.finish();
        return;
    }
}
