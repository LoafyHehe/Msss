// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1 == -9999) {
        } else {
            if (var1 == -1) {
                Parcelable var2 = p1.getParcelableExtra("android.intent.extra.INTENT");
                Intent var3 = var2.addFlags(268435456);
                w.r0(p0, var2);
                return;
                Toast var6 = Toast.makeText(p0, 2131951934, 1);
                var6.show();
                b var7 = c.i(p0);
                b var8 = var7.f();
                b var9 = var8.b("PACKAGE COMMIT RECEIVER ERROR");
                b var10 = var9.l(var4);
                var10.h();
                var5.printStackTrace();
                Toast var11 = Toast.makeText(p0, 2131952469, 1);
                var11.show();
            } else {
                if (var1 == 0) {
                    String var12 = p1.getStringExtra("android.content.pm.extra.PACKAGE_NAME");
                    if (var12 == null) { break; }
                    b var13 = b.F(p0);
                    c var14 = var13.x(var12);
                    if (var14 != null) {
                        String var15 = var14.s();
                        new Object[1][0] = var15;
                        String var16 = p0.getString(2131952332, new Object[1]);
                        Toast var17 = Toast.makeText(p0, var16, 1);
                        var17.show();
                        return;
                    }
                    new Object[1][0] = var12;
                    String var18 = p0.getString(2131952332, new Object[1]);
                    Toast var19 = Toast.makeText(p0, var18, 1);
                    var19.show();
                    return;
                }
                if (var1 == 3) {
                } else {
                    if (var1 == 7) {
                        String var20 = p1.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
                        String var21 = p0.getString(2131951934);
                        if (var20 != null) {
                            StringBuilder var22 = new StringBuilder();
                            var22.append(var21);
                            var22.append(" (");
                            var22.append(var20);
                            var22.append(")");
                            String var23 = var22.toString();
                        }
                        Toast var24 = Toast.makeText(p0, var23, 1);
                        var24.show();
                        return;
                    }
                    if (var1 > 0) {
                        String var25 = p1.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
                        String var26 = p0.getString(2131951934);
                        if (var25 != null) {
                            StringBuilder var27 = new StringBuilder();
                            var27.append(var26);
                            var27.append(" (");
                            var27.append(var25);
                            var27.append(")");
                            String var28 = var27.toString();
                        }
                        Toast var29 = Toast.makeText(p0, var28, 1);
                        var29.show();
                    }
                }
            }
        }
        return;
    }
}
