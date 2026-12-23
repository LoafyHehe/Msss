// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.ResultActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import ax.n.e;

public class ResultActivity extends e implements DialogInterface$OnDismissListener {

    public static String X = "MESSAGE";
    public static String Y = "SUB_MESSAGE";
    public static String Z = "RESULT_INFO";
    public static String q = "COMMAND_RESULT";

    public ResultActivity() {
        super();
        return;
    }

    private void I(Intent p0) {
        String var1 = p0.getAction();
        boolean var2 = "com.filemanager.BRING_TO_FRONT".equals(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        Serializable var6 = p0.getSerializableExtra(ResultActivity.q);
        if (var6 == g$b.Y) {
            // jump to target [offset 3]
        }
        return;
        String var11 = p0.getStringExtra(ResultActivity.X);
        String var12 = p0.getStringExtra(ResultActivity.Y);
        ArrayList var13 = p0.getStringArrayListExtra(ResultActivity.Z);
        l var14 = l.l3(2131951901, var11, var12, var13);
        FragmentManager var15 = this.getSupportFragmentManager();
        v.e0(var15, var14, "result", 0);
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        Intent var2 = this.getIntent();
        Intent var3 = this.getIntent();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 6]
        }
        this.finish();
        return;
        Serializable var9 = var2.getSerializableExtra(ResultActivity.q);
        if (var9 == g$b.Y) {
            // jump to target [offset 6]
        }
        this.finish();
        return;
        this.I(var2);
        return;
    }

    public void onDismiss(DialogInterface p0) {
        this.finish();
        return;
    }

    public void onNewIntent(Intent p0) {
        super.onNewIntent(p0);
        this.I(p0);
        return;
    }

    public void onResume() {
        super.onResume();
        f var2 = f.k(this);
        var2.b(104);
        return;
    }
}
