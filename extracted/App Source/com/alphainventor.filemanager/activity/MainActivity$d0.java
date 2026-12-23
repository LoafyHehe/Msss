// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.MainActivity$d0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class MainActivity$d0 extends BroadcastReceiver {

    final MainActivity a;

    public MainActivity$d0(MainActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        String var4 = p1.getAction();
        boolean var5 = "local.intent.action.USB_IS_EJECTING".equals(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 18]
        }
        String var9 = p1.getStringExtra("desc");
        String var10 = p1.getStringExtra("uuid");
        MainActivity.n1(this.a, var9, var10);
        return;
        String var13 = var10.getAction();
        boolean var14 = "local.intent.action.USB_IS_EJECTED".equals(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 23]
        }
        String var18 = var10.getStringExtra("uuid");
        String var19 = MainActivity.o1(this.a);
        boolean var20 = v.j(var18, var19);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 7]
        }
        MainActivity.q1(this.a);
        return;
    }
}
