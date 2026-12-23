// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.SaveToActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import ax.n.e;
import java.util.logging.Logger;

public class SaveToActivity extends e {

    private static final Logger X;
    View q;

    static {
        Logger var1 = j.a(SaveToActivity.class);
        SaveToActivity.X = var1;
        return;
    }

    public SaveToActivity() {
        super();
        return;
    }

    private Uri I() {
        Uri var1 = this.getReferrer();
        return var1;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        Intent var2 = this.getIntent();
        String var3 = var2.getAction();
        boolean var4 = "android.intent.action.SEND".equals(var3);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 15]
        }
        boolean var8 = "android.intent.action.SEND_MULTIPLE".equals(var3);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        this.finish();
        return;
        this.setContentView(2131558439);
        View var15 = this.findViewById(2131362773);
        this.q = var15;
        boolean var17 = t.B1();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 7]
        }
        Uri var21 = this.I();
        SaveToActivity$a var22 = new SaveToActivity$a(this, this, var2, 0);
        o var23 = var22.i(new Void[0]);
        return;
    }
}
