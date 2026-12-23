// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.PickerActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.Intent;
import android.os.Bundle;
import ax.n.e;

public class PickerActivity extends e {

    public PickerActivity() {
        super();
        return;
    }

    private Intent I(Intent p0, String p1) {
        Intent var1 = new Intent(p0);
        boolean var2 = "com.discord".equals(p1);
        if (var2) {
            String var3 = p0.getAction();
            boolean var4 = "android.intent.action.PICK".equals(var3);
            if (var4) {
                String var5 = p0.getType();
                boolean var6 = "image/*".equals(var5);
                if (var6) {
                    Intent var7 = var1.setType("*/*");
                }
            }
        }
        return var1;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        Intent var1 = this.getIntent();
        String var2 = this.getCallingPackage();
        String var3 = var1.getAction();
        Intent var4 = this.I(var1, var2);
        boolean var5 = "android.intent.action.GET_CONTENT".equals(var3);
        if (var5) {
            w.d0(this, var4, var2);
            d.d("picker security", var6);
            Toast var7 = Toast.makeText(this, 2131951934, 1);
            var7.show();
        } else {
            boolean var8 = "android.intent.action.OPEN_DOCUMENT".equals(var3);
            if (var8) {
                w.d0(this, var4, var2);
            } else {
                boolean var9 = "android.intent.action.PICK".equals(var3);
                if (var9) {
                    w.d0(this, var4, var2);
                } else {
                    String var10 = var1.getAction();
                    boolean var11 = "android.intent.action.RINGTONE_PICKER".equals(var10);
                    if (var11) {
                    } else {
                        boolean var12 = "android.intent.action.CREATE_SHORTCUT".equals(var3);
                        if (var12) {
                            w.d0(this, var4, var2);
                            d.d("picker security", var13);
                            Toast var14 = Toast.makeText(this, 2131951934, 1);
                            var14.show();
                            Toast var15 = Toast.makeText(this, 2131951934, 1);
                            var15.show();
                        }
                    }
                }
            }
        }
        this.finish();
        return;
    }
}
