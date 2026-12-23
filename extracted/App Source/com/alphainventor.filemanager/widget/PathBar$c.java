// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.PathBar$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.View;

class PathBar$c implements View$OnClickListener {

    final PathBar q;

    public PathBar$c(PathBar p0) {
        this.q = p0;
        super();
        return;
    }

    public void onClick(View p0) {
        String var1 = PathBar.c(this.q);
        boolean var2 = PathBar.d(this.q, var1);
        if (var2) {
            boolean var3 = l.K();
            if (var3) {
                PathBar$h var4 = PathBar.b(this.q);
                var4.a("pathbar_up");
                return;
            }
        }
        PathBar$h var5 = PathBar.b(this.q);
        String var6 = PathBar.e(this.q);
        var5.c(var6);
        a var7 = a.i();
        a$b var8 = var7.m("navigation", "open_folder_back");
        o0 var9 = PathBar.a(this.q);
        i var10 = var9.d();
        String var11 = var10.A();
        a$b var12 = var8.c("loc", var11);
        a$b var13 = var12.c("by", "pathbar_up");
        var13.e();
        return;
    }
}
