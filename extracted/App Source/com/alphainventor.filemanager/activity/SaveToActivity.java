// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        Intent var1 = this.getIntent();
        String var2 = var1.getAction();
        boolean var3 = "android.intent.action.SEND".equals(var2);
        if (!var3) {
            boolean var4 = "android.intent.action.SEND_MULTIPLE".equals(var2);
            if (var4) {
            } else {
                this.finish();
                return;
            }
        }
        this.setContentView(2131558439);
        View var5 = this.findViewById(2131362773);
        this.q = var5;
        boolean var6 = t.B1();
        if (var6) {
            Uri var7 = this.I();
        } else {
        }
        SaveToActivity$a var8 = new SaveToActivity$a(this, this, var1, null);
        o var9 = var8.i(new Void[0]);
        return;
    }
}
