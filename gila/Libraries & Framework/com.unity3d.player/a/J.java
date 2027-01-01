// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.J (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.content.Context;
import android.widget.EditText;
import com.unity3d.player.C;
import com.unity3d.player.UnityPlayerForActivityOrService;
import com.unity3d.player.y;

public final class J extends y {

    public C h;

    public J(Context p0, UnityPlayerForActivityOrService p1) {
        super(p0, p1);
        return;
    }

    public final void a() {
        this.h.show();
        return;
    }

    public final void a(String p0, int p1, boolean p2, boolean p3, boolean p4, boolean p5, String p6, int p7, boolean p8, boolean p9) {
        C var1 = new C(this.a, this.b);
        this.h = var1;
        var1.a(this, p8, p9);
        H var2 = new H(this);
        this.h.setOnDismissListener(var2);
        this.e = p9;
        this.setupTextInput(p0, p1, p2, p3, p4, p5, p6, p7);
        this.setHideInputField(p8);
        boolean var3 = this.c.requestFocus();
        I var4 = new I(this);
        this.h.setOnCancelListener(var4);
        return;
    }

    public EditText createEditText(y p0) {
        G var1 = new G(this, this.a, p0);
        return var1;
    }

    public final void hide() {
        this.h.dismiss();
        return;
    }

    public final void setHideInputField(boolean p0) {
        this.d = p0;
        this.h.a(p0);
        return;
    }
}
