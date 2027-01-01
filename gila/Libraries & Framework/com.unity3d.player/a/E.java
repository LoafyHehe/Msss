// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.E (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.content.Context;
import android.graphics.Rect;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;

public final class E extends RelativeLayout {

    public Button a;
    public final EditText b;
    public final Context c;
    public final Rect d;
    public final Rect e;

    public E(Context p0, EditText p1) {
        super(p0);
        this.b = p1;
        this.c = p0;
        Rect var1 = new Rect(16, 16, 16, 16);
        this.d = var1;
        Rect var2 = new Rect(0, 0, 0, 0);
        this.e = var2;
        this.createUI();
        this.setBackgroundColor(-1);
        return;
    }

    public void createUI() {
        ViewGroup$LayoutParams var1 = new ViewGroup$LayoutParams(-1, -1);
        this.setLayoutParams(var1);
        Button var2 = new Button(this.c);
        this.a = var2;
        int var3 = View.generateViewId();
        var2.setId(var3);
        Resources var4 = this.c.getResources();
        int var5 = var4.getIdentifier("ok", "string", "android");
        this.a.setText(var5);
        RelativeLayout$LayoutParams var6 = new RelativeLayout$LayoutParams(-2, -2);
        var6.addRule(15);
        var6.addRule(11);
        this.a.setLayoutParams(var6);
        this.a.setBackgroundColor(0);
        this.addView(this.a);
        int var7 = View.generateViewId();
        this.b.setId(var7);
        RelativeLayout$LayoutParams var8 = new RelativeLayout$LayoutParams(-1, -2);
        var8.addRule(15);
        int var9 = this.a.getId();
        var8.addRule(0, var9);
        this.b.setLayoutParams(var8);
        this.addView(this.b);
        this.setPadding(this.d.left, this.d.top, this.d.right, this.d.bottom);
        return;
    }

    public final void setOnClickListener(View$OnClickListener p0) {
        this.a.setOnClickListener(p0);
        return;
    }
}
