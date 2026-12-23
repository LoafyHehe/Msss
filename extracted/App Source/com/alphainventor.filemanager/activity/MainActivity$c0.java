// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.MainActivity$c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class MainActivity$c0 extends BroadcastReceiver {

    final MainActivity a;

    public MainActivity$c0(MainActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        if (p1 == null) {
        } else {
            String var1 = p1.getAction();
            boolean var2 = "local.intent.action.LICENSE_STATUS_CHANGED".equals(var1);
            if (!var2) { break; }
            boolean var3 = g.c();
            if (var3) {
                Button var4 = MainActivity.m1(this.a);
                if (var4 != null) {
                    Button var5 = MainActivity.m1(this.a);
                    var5.setVisibility(8);
                }
                j.a(p0);
            }
        }
        return;
        String var6 = p1.getAction();
        boolean var7 = "local.intent.action.SETTING_CHANGED".equals(var6);
        return;
    }
}
