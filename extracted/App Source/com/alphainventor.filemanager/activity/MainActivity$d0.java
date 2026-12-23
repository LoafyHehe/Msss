// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p1 == null) {
        } else {
            String var1 = p1.getAction();
            boolean var2 = "local.intent.action.USB_IS_EJECTING".equals(var1);
            if (var2) {
                String var3 = p1.getStringExtra("desc");
                String var4 = p1.getStringExtra("uuid");
                MainActivity.n1(this.a, var3, var4);
                return;
            }
            String var5 = p1.getAction();
            boolean var6 = "local.intent.action.USB_IS_EJECTED".equals(var5);
            if (var6) {
                String var7 = p1.getStringExtra("uuid");
                String var8 = MainActivity.o1(this.a);
                boolean var9 = v.j(var7, var8);
                if (var9) {
                    MainActivity.q1(this.a);
                }
            }
        }
        return;
    }
}
