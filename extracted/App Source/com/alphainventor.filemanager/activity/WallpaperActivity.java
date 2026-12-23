// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        Intent var2 = this.getIntent();
        WallpaperManager var3 = WallpaperManager.getInstance(this);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 20]
        }
        Uri var7 = var2.getData();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 14]
        }
        Uri var11 = var2.getData();
        Intent var12 = var3.getCropAndSetWallpaperIntent(var11);
        this.startActivity(var12);
        Toast var14 = Toast.makeText(this, 2131951934, 1);
        var14.show();
        Toast var16 = Toast.makeText(this, 2131951934, 1);
        var16.show();
        this.finish();
        return;
    }
}
