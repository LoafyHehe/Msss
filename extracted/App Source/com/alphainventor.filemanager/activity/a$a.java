// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class a$a extends BroadcastReceiver {

    final a a;

    public a$a(a p0) {
        this.a = p0;
        super();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        String var1 = p1.getAction();
        boolean var2 = "local.intent.action.THEME_CHANGED".equals(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        b.g(this.a);
        return;
    }
}
