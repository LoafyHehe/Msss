// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var2) {
        } else {
            Serializable var3 = p0.getSerializableExtra(ResultActivity.q);
            if (var3 == g$b.Y) { break; }
        }
        return;
        String var4 = p0.getStringExtra(ResultActivity.X);
        String var5 = p0.getStringExtra(ResultActivity.Y);
        ArrayList var6 = p0.getStringArrayListExtra(ResultActivity.Z);
        l var7 = l.l3(2131951901, var4, var5, var6);
        FragmentManager var8 = this.getSupportFragmentManager();
        v.e0(var8, var7, "result", false);
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        Intent var1 = this.getIntent();
        Intent var2 = this.getIntent();
        if (var2 == null) {
            this.finish();
            return;
        }
        Serializable var3 = var1.getSerializableExtra(ResultActivity.q);
        if (var3 != g$b.Y) {
            this.finish();
            return;
        }
        this.I(var1);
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
        f var1 = f.k(this);
        var1.b(104);
        return;
    }
}
