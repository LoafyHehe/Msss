// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var2 == null || var2 == 0) {
            // jump to target [offset 18]
        }
        boolean var6 = l.K();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 12]
        }
        PathBar$h var10 = PathBar.b(this.q);
        var10.a("pathbar_up");
        return;
        PathBar$h var13 = PathBar.b(this.q);
        String var14 = PathBar.e(this.q);
        var13.c(var14);
        a var16 = a.i();
        a$b var17 = var16.m("navigation", "open_folder_back");
        o0 var18 = PathBar.a(this.q);
        i var19 = var18.d();
        String var20 = var19.A();
        a$b var21 = var17.c("loc", var20);
        a$b var22 = var21.c("by", "pathbar_up");
        var22.e();
        return;
    }
}
