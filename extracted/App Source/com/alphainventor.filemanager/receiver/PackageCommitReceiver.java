// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.receiver.PackageCommitReceiver (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class PackageCommitReceiver extends BroadcastReceiver {

    public PackageCommitReceiver() {
        super();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        int var1 = p1.getIntExtra("android.content.pm.extra.STATUS", -9999);
        if (var1 != -9999) {
            // jump to target [offset 4]
        }
        if (var1 != -1) {
            // jump to target [offset 68]
        }
        Parcelable var8 = p1.getParcelableExtra("android.intent.extra.INTENT");
        Intent var9 = var8.addFlags(268435456);
        w.r0(p0, var8);
        return;
        Toast var12 = Toast.makeText(p0, 2131951934, 1);
        var12.show();
        b var14 = c.i(p0);
        b var15 = var14.f();
        b var16 = var15.b("PACKAGE COMMIT RECEIVER ERROR");
        b var17 = var16.l(var8);
        var17.h();
        var8.printStackTrace();
        Toast var20 = Toast.makeText(var17, 2131952469, 1);
        var20.show();
        if ("PACKAGE COMMIT RECEIVER ERROR" != null && "PACKAGE COMMIT RECEIVER ERROR" != 0) {
            // jump to target [offset 60]
        }
        String var25 = 2131952469.getStringExtra("android.content.pm.extra.PACKAGE_NAME");
        if (var25 == null || var25 == 0) {
            // jump to target [offset 144]
        }
        b var29 = b.F(var20);
        c var30 = var29.x(var25);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 22]
        }
        String var34 = var30.s();
        new Object[1][0] = var34;
        String var36 = var20.getString(2131952332, new Object[1]);
        Toast var37 = Toast.makeText(var20, var36, 1);
        var37.show();
        return;
        new Object[1][0] = var36;
        String var41 = var37.getString(2131952332, new Object[1]);
        Toast var42 = Toast.makeText(var37, var41, 1);
        var42.show();
        return;
        if (new Object[1] != 3) {
            // jump to target [offset 3]
        }
        if (new Object[1] != 7) {
            // jump to target [offset 41]
        }
        String var51 = var41.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
        String var52 = var42.getString(2131952332);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 23]
        }
        StringBuilder var56 = new StringBuilder();
        StringBuilder var57 = var56.append(var52);
        StringBuilder var58 = var56.append(" (");
        StringBuilder var59 = var56.append(var51);
        StringBuilder var60 = var56.append(")");
        String var61 = var56.toString();
        Toast var62 = Toast.makeText(var42, var61, 1);
        var62.show();
        return;
        if (var61 <= 0) {
            // jump to target [offset 40]
        }
        String var68 = var51.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
        String var69 = var62.getString(2131952332);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 23]
        }
        StringBuilder var73 = new StringBuilder();
        StringBuilder var74 = var73.append(var69);
        StringBuilder var75 = var73.append(" (");
        StringBuilder var76 = var73.append(var68);
        StringBuilder var77 = var73.append(")");
        String var78 = var73.toString();
        Toast var79 = Toast.makeText(var62, var78, 1);
        var79.show();
        return;
    }
}
