// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i7.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i7;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;

class a$a implements DialogInterface$OnClickListener {

    final Context X;
    final SharedPreferences q;

    public a$a(SharedPreferences p0, Context p1) {
        this.q = p0;
        this.X = p1;
        new Object();
        return;
    }

    public void onClick(DialogInterface p0, int p1) {
        SharedPreferences$Editor var1 = this.q.edit();
        SharedPreferences$Editor var2 = var1.putLong("RATING_TIME", 1L, r1);
        boolean var3 = var1.commit();
        new StringBuilder("market://details?id=");
        String var5 = this.X.getPackageName();
        StringBuilder var6 = new StringBuilder("market://details?id=").append(var5);
        String var7 = new StringBuilder("market://details?id=").toString();
        Uri var8 = Uri.parse(var7);
        new Intent("android.intent.action.VIEW", var8);
        Intent var10 = new Intent("android.intent.action.VIEW", var8).setFlags(524288);
        w.r0(this.X, new Intent("android.intent.action.VIEW", var8));
        return;
    }
}
