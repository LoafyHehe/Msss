// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.unity3d.player.a.r;

public abstract class y implements TextWatcher, r {

    public final Context a;
    public final UnityPlayerForActivityOrService b;
    public final EditText c;
    public boolean d;
    public boolean e;
    public P0 f;
    public S0 g;

    public y(Context p0, UnityPlayerForActivityOrService p1) {
        super();
        this.a = p0;
        this.b = p1;
        EditText var1 = this.createEditText(this);
        this.c = var1;
        return;
    }

    public final void a(P0 p0) {
        this.f = p0;
        return;
    }

    public final void a(S0 p0) {
        this.g = p0;
        return;
    }

    public void a(String p0, int p1, boolean p2, boolean p3, boolean p4, boolean p5, String p6, int p7, boolean p8, boolean p9) {
        this.e = p9;
        this.setupTextInput(p0, p1, p2, p3, p4, p5, p6, p7);
        this.setHideInputField(p8);
        return;
    }

    public final void a(String p0, boolean p1) {
        this.c.setSelection(0, 0);
        this.b.reportSoftInputStr(p0, 1, p1);
        return;
    }

    public final void afterTextChanged(Editable p0) {
        String var1 = p0.toString();
        this.b.reportSoftInputStr(var1, 0, false);
        int var2 = this.c.getSelectionStart();
        int var3 = this.c.getSelectionEnd();
        this.b.reportSoftInputSelection(var2, (var3 - var2));
        return;
    }

    public final String b() {
        if (this.c == null) {
            return null;
        }
        Editable var1 = this.c.getText();
        String var2 = var1.toString();
        return var2;
    }

    public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        return;
    }

    public final void c() {
        Object var1 = this.a.getSystemService(InputMethodManager.class);
        boolean var2 = var1.showSoftInput(this.c, 0);
        return;
    }

    public abstract EditText createEditText(y p0);

    public void invokeOnClose() {
        if (this.g != null) {
            this.g.a.a = true;
            if (this.g.a.b) {
                this.g.a.c.release();
            }
        }
        return;
    }

    public boolean isConsumeOutsideTouchesEnabled() {
        return this.e;
    }

    public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        return;
    }

    public final void setCharacterLimit(int p0) {
        if (this.c != null) {
            if (p0 > 0) {
                InputFilter$LengthFilter var1 = new InputFilter$LengthFilter(p0);
                new InputFilter[1][0] = var1;
                this.c.setFilters(new InputFilter[1]);
                return;
            }
            this.c.setFilters(new InputFilter[0]);
        }
        return;
    }

    public abstract void setHideInputField(boolean p0);

    public final void setSelection(int p0, int p1) {
        if (this.c != null) {
            Editable var1 = this.c.getText();
            int var2 = var1.length();
            if (var2 >= (p1 + p0)) {
                this.c.setSelection(p0, (p1 + p0));
            }
        }
        return;
    }

    public final void setText(String p0) {
        if (this.c != null) {
            this.c.setText(p0);
            int var1 = p0.length();
            this.c.setSelection(var1);
        }
        return;
    }

    public void setupTextInput(String p0, int p1, boolean p2, boolean p3, boolean p4, boolean p5, String p6, int p7) {
        x var1 = new x(this);
        this.c.setOnEditorActionListener(var1);
        this.c.setBackgroundColor(-1);
        this.c.setImeOptions(6);
        this.c.setText(p0);
        this.c.setHint(p6);
        this.c.setHintTextColor(1627389952);
        if (!(p2)) {
        }
        if (!(p3)) {
        }
        if (!(p4)) {
        }
        if (p1 >= 0) {
            if (p1 <= 11) {
                if ((new int[12][p1] & 2) != 0) {
                    if (!(p4)) {
                    }
                }
            }
        }
        this.c.setInputType((((524288 | 0) | 0) | new int[12][p1]));
        this.c.setImeOptions(33554432);
        if (p7 > 0) {
            InputFilter$LengthFilter var2 = new InputFilter$LengthFilter(p7);
            new InputFilter[1][0] = var2;
            this.c.setFilters(new InputFilter[1]);
        }
        this.c.addTextChangedListener(this);
        Editable var3 = this.c.getText();
        int var4 = var3.length();
        this.c.setSelection(var4);
        this.c.setClickable(true);
        return;
    }
}
