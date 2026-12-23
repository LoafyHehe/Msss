// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.e;
import androidx.lifecycle.h;
import androidx.savedstate.a;
import ax.b2.f;
import ax.h5.b;
import ax.h5.c;

public class k extends Dialog implements f, u, c {

    private final b X;
    private final OnBackPressedDispatcher Y;
    private h q;

    public k(Context p0, int p1) {
        Class var1 = p0.getClass();
        new Dialog(p0, p1);
        new b(new Dialog(p0, p1));
        new Dialog(p0, p1).X = new b(new Dialog(p0, p1));
        new m(new Dialog(p0, p1), 1);
        new OnBackPressedDispatcher(new m(new Dialog(p0, p1), 1));
        new Dialog(p0, p1).Y = new OnBackPressedDispatcher(new m(new Dialog(p0, p1), 1));
        return;
    }

    public static void a(k p0) {
        k.d(p0);
        return;
    }

    private final h b() {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 9]
        }
        new h(this);
        this.q = new h(this);
        return new h(this);
    }

    private static final void d(k p0) {
        Class var1 = p0.getClass();
        super.onBackPressed();
        return;
    }

    public void addContentView(View p0, ViewGroup$LayoutParams p1) {
        Class var1 = p0.getClass();
        this.c();
        super.addContentView(p0, p1);
        return;
    }

    public void c() {
        Window var1 = this.getWindow();
        Class var2 = var1.getClass();
        View var3 = var1.getDecorView();
        Class var4 = var3.getClass();
        var3.setTag(2131363117, this);
        Window var6 = this.getWindow();
        Class var7 = var6.getClass();
        View var8 = var6.getDecorView();
        Class var9 = var8.getClass();
        var8.setTag(2131363118, this);
        Window var11 = this.getWindow();
        Class var12 = var11.getClass();
        View var13 = var11.getDecorView();
        Class var14 = var13.getClass();
        var13.setTag(2131363119, this);
        return;
    }

    public e getLifecycle() {
        h var1 = this.b();
        return var1;
    }

    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.Y;
    }

    public a getSavedStateRegistry() {
        return this.X.b;
    }

    public void onBackPressed() {
        this.Y.c();
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        if (Build$VERSION.SDK_INT < 33) {
            // jump to target [offset 21]
        }
        OnBackInvokedDispatcher var5 = this.getOnBackInvokedDispatcher();
        Class var6 = var5.getClass();
        Class var7 = this.Y.getClass();
        this.Y.e = var5;
        this.Y.d(this.Y.g);
        this.X.b(p0);
        h var11 = this.b();
        var11.f(e$a.ON_CREATE);
        return;
    }

    public Bundle onSaveInstanceState() {
        Bundle var1 = super.onSaveInstanceState();
        Class var2 = var1.getClass();
        this.X.c(var1);
        return var1;
    }

    public void onStart() {
        super.onStart();
        h var2 = this.b();
        var2.f(e$a.ON_RESUME);
        return;
    }

    public void onStop() {
        h var1 = this.b();
        var1.f(e$a.ON_DESTROY);
        this.q = 0;
        super.onStop();
        return;
    }

    public void setContentView(int p0) {
        this.c();
        super.setContentView(p0);
        return;
    }

    public void setContentView(View p0) {
        Class var1 = p0.getClass();
        this.c();
        super.setContentView(p0);
        return;
    }

    public void setContentView(View p0, ViewGroup$LayoutParams p1) {
        Class var1 = p0.getClass();
        this.c();
        super.setContentView(p0, p1);
        return;
    }
}
