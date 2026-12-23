// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.service.HttpServerService$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class HttpServerService$c extends BroadcastReceiver {

    final HttpServerService a;

    public HttpServerService$c(HttpServerService p0) {
        this.a = p0;
        super();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        int var1 = p1.getIntExtra("state", 0);
        Logger var2 = HttpServerService.e();
        StringBuilder var3 = new StringBuilder("music playback stop received : ");
        boolean var4 = HttpServerService.f(this.a);
        StringBuilder var5 = var3.append(var4);
        StringBuilder var6 = var3.append(":");
        StringBuilder var7 = var3.append(var1);
        String var8 = var3.toString();
        var2.fine(var8);
        boolean var10 = HttpServerService.f(this.a);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 15]
        }
        if (var1 != 1) {
            // jump to target [offset 7]
        }
        boolean var17 = HttpServerService.g(this.a, 0);
        this.a.u();
        return;
    }
}
