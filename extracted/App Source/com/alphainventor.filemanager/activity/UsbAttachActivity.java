// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.UsbAttachActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.os.Bundle;
import ax.n.e;

public class UsbAttachActivity extends e {

    public UsbAttachActivity() {
        super();
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        boolean var1 = m.r(this);
        if (!var1) {
            long var2 = SystemClock.elapsedRealtime();
            if (Long.compare(var2, 300000L) >= 0) {
                w.g0(this);
                Toast var4 = Toast.makeText(this, 2131952469, 1);
                var4.show();
                d.c(var3);
                this.finish();
                return;
            }
        }
        this.finish();
        return;
    }
}
