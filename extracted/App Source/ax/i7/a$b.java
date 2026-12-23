// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i7.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i7;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.SharedPreferences;

class a$b implements DialogInterface$OnClickListener {

    final Activity X;
    final SharedPreferences q;

    public a$b(SharedPreferences p0, Activity p1) {
        this.q = p0;
        this.X = p1;
        new Object();
        return;
    }

    public void onClick(DialogInterface p0, int p1) {
        SharedPreferences$Editor var1 = this.q.edit();
        long var2 = System.currentTimeMillis();
        SharedPreferences$Editor var3 = var1.putLong("RATING_TIME", var2, r1);
        boolean var4 = var1.commit();
        this.X.finish();
        return;
    }
}
