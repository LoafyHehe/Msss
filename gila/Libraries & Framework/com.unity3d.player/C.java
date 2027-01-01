// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.C (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Dialog;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.unity3d.player.a.E;
import com.unity3d.player.a.J;
import com.unity3d.player.a.x;

public final class C extends Dialog implements View$OnClickListener {

    public final Context a;
    public final UnityPlayerForActivityOrService b;
    public E c;
    public J d;
    public x e;
    public A f;
    public int g;

    public C(Context p0, UnityPlayerForActivityOrService p1) {
        super(p0);
        this.c = null;
        this.d = null;
        this.e = null;
        this.g = 0;
        this.a = p0;
        this.b = p1;
        return;
    }

    public final void a(J p0, boolean p1, boolean p2) {
        this.d = p0;
        Window var1 = this.getWindow();
        boolean var2 = var1.requestFeature(1);
        WindowManager$LayoutParams var3 = var1.getAttributes();
        var3.gravity = 80;
        var3.x = 0;
        var3.y = 0;
        var1.setAttributes(var3);
        ColorDrawable var4 = new ColorDrawable(0);
        Window var5 = this.getWindow();
        var5.setBackgroundDrawable(var4);
        E var6 = this.createSoftInputView(this.d.c);
        this.c = var6;
        A var7 = new A(this, this);
        this.f = var7;
        var6.addOnLayoutChangeListener(var7);
        var1.setLayout(-1, -2);
        var1.clearFlags(2);
        if (!p2) {
            var1.addFlags(32);
            var1.addFlags(262144);
        }
        this.a(p1);
        Window var8 = this.getWindow();
        var8.setSoftInputMode(5);
        B var9 = new B(this);
        x var10 = s.a(this, 1000000, var9);
        this.e = var10;
        return;
    }

    public final void a(boolean p0) {
        if (p0) {
            ViewGroup$LayoutParams var1 = this.c.b.getLayoutParams();
            var1.height = 1;
            this.c.b.setLayoutParams(var1);
            ViewGroup$LayoutParams var2 = this.c.a.getLayoutParams();
            var2.height = 1;
            this.c.a.setLayoutParams(var2);
            this.c.setPadding(this.c.e.left, this.c.e.top, this.c.e.right, this.c.e.bottom);
            this.c.b.setBackgroundColor(0);
            this.c.setBackgroundColor(0);
        } else {
            this.c.setVisibility(0);
            this.c.setPadding(this.c.d.left, this.c.d.top, this.c.d.right, this.c.d.bottom);
            ViewGroup$LayoutParams var3 = this.c.b.getLayoutParams();
            var3.height = -2;
            this.c.b.setLayoutParams(var3);
            ViewGroup$LayoutParams var4 = this.c.a.getLayoutParams();
            var4.height = -2;
            this.c.a.setLayoutParams(var4);
        }
        this.c.invalidate();
        this.c.requestLayout();
        return;
    }

    public E createSoftInputView(EditText p0) {
        E var1 = new E(this.a, p0);
        var1.a.setOnClickListener(this);
        this.setContentView(var1);
        return var1;
    }

    public final boolean dispatchTouchEvent(MotionEvent p0) {
        if (!this.d.e) {
            int var1 = p0.getAction();
            if (var1 != 4) {
                if (!this.d.d) { break; }
            }
            return true;
        }
        boolean var2 = super.dispatchTouchEvent(p0);
        return var2;
    }

    public final void onBackPressed() {
        if (this.e != null) {
            if (this.e.a != null) {
                if (this.e.a.a != null) {
                    this.e.a.a.run();
                }
            }
        }
        return;
    }

    public final void onClick(View p0) {
        String var1 = this.d.b();
        this.d.a(var1, false);
        return;
    }

    public final void onStop() {
        if (this.f != null) {
            if (this.c != null) {
                this.c.removeOnLayoutChangeListener(this.f);
                this.f = null;
            }
        }
        if (this.e != null) {
            this.e.unregisterOnBackPressedCallback();
            this.e = null;
        }
        super.onStop();
        return;
    }
}
