// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.a$c$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

class a$c$b implements ActivatableFrameLayout$a {

    final a$c a;

    public a$c$b(a$c p0) {
        this.a = p0;
        super();
        return;
    }

    public void a(boolean p0) {
        View var1 = a$c.d(this.a);
        if (var1 != null) {
            if (p0) {
                View var2 = a$c.d(this.a);
                var2.setVisibility(0);
                return;
            }
            View var3 = a$c.d(this.a);
            var3.setVisibility(8);
        }
        return;
    }
}
