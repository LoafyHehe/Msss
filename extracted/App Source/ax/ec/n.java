// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import android.content.Context;
import ax.oh.b;
import ax.zo.a;

public final class n implements a {

    public static n X;
    public final Object q;

    public n() {
        new Object();
        new c0();
        new Object().q = new c0();
        return;
    }

    public n(Context p0) {
        new Object();
        b var2 = b.a(p0);
        new Object().q = var2;
        GoogleSignInAccount var4 = var2.b();
        String var5 = var2.d("defaultGoogleSignInAccount");
        boolean var6 = TextUtils.isEmpty(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        String var10 = b.f("googleSignInOptions", var5);
        String var11 = var2.d(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        GoogleSignInOptions var15 = GoogleSignInOptions.k(var11);
        return;
    }

    public n(b p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public static n a(Context p0) {
        Context var1 = p0.getApplicationContext();
        n var2 = n.c(var1);
        return var2;
        throw var2;
    }

    public static n c(Context p0) {
        if (n.X == null || n.X == 0) {
            // jump to target [offset 4]
        }
        return n.X;
        new n(p0);
        n.X = new n(p0);
        return new n(p0);
        throw p0;
    }

    public void b() {
        this.q.a.lock();
        SharedPreferences$Editor var2 = this.q.b.edit();
        SharedPreferences$Editor var3 = var2.clear();
        var3.apply();
        this.q.a.unlock();
        return;
        this.q.a.unlock();
        throw var3;
        throw var3;
    }

    public Object get() {
        new b(this.q.q);
        return new b(this.q.q);
    }
}
