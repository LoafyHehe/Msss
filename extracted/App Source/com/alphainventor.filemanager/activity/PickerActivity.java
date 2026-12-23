// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var2 == null || var2 == 0) {
            // jump to target [offset 31]
        }
        String var6 = p0.getAction();
        boolean var7 = "android.intent.action.PICK".equals(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 19]
        }
        String var11 = p0.getType();
        boolean var12 = "image/*".equals(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 7]
        }
        Intent var16 = var1.setType("*/*");
        return var1;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        Intent var2 = this.getIntent();
        String var3 = this.getCallingPackage();
        String var4 = var2.getAction();
        Intent var5 = this.I(var2, var3);
        boolean var6 = "android.intent.action.GET_CONTENT".equals(var4);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 18]
        }
        w.d0(this, var5, var3);
        d.d("picker security", var2);
        Toast var12 = Toast.makeText(this, 2131951934, 1);
        var12.show();
        boolean var14 = "android.intent.action.OPEN_DOCUMENT".equals(var4);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 6]
        }
        w.d0(this, var5, var3);
        boolean var19 = "android.intent.action.PICK".equals(var4);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 6]
        }
        w.d0(this, var5, var3);
        String var24 = var12.getAction();
        boolean var25 = "android.intent.action.RINGTONE_PICKER".equals(var24);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 3]
        }
        boolean var29 = "android.intent.action.CREATE_SHORTCUT".equals(var4);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 25]
        }
        w.d0(this, var5, var3);
        d.d("picker security", var29);
        Toast var35 = Toast.makeText(this, 2131951934, 1);
        var35.show();
        Toast var37 = Toast.makeText(this, 2131951934, 1);
        var37.show();
        this.finish();
        return;
    }
}
