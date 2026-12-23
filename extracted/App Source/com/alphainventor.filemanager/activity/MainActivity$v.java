// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.MainActivity$v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.view.View;
import android.widget.AdapterView;

class MainActivity$v implements AdapterView$OnItemClickListener {

    final MainActivity q;

    public MainActivity$v(MainActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public void onItemClick(AdapterView p0, View p1, int p2, long p3) {
        o0 var1 = MainActivity.i1(this.q);
        String var2 = MainActivity.j1(this.q);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 19]
        }
        if (var2 == null || var2 == 0) {
            // jump to target [offset 17]
        }
        Bookmark var9 = Bookmark.i(this.q, var1, var2);
        d var10 = this.q.O1();
        var10.a(var9);
        f var12 = MainActivity.k1(this.q);
        Object var13 = var12.getItem(p2);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 46]
        }
        a$b var17 = l.e("menu_drawer", "open_in_drawer", "by", "top_window");
        i var18 = var13.s();
        String var19 = var18.A();
        a$b var20 = var17.c("tgt", var19);
        var20.e();
        this.q.d2();
        this.q.o2(var13, "history", 0, 0, 0);
        return;
    }
}
