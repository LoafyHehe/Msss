// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        String var4 = p1.getAction();
        boolean var5 = "local.intent.action.LICENSE_STATUS_CHANGED".equals(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 31]
        }
        boolean var9 = g.c();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 24]
        }
        Button var13 = MainActivity.m1(this.a);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 13]
        }
        Button var17 = MainActivity.m1(this.a);
        var17.setVisibility(8);
        j.a(p0);
        return;
        String var21 = var17.getAction();
        boolean var22 = "local.intent.action.SETTING_CHANGED".equals(var21);
        return;
    }
}
