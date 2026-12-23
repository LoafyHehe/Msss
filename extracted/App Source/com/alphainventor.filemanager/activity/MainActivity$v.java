// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1 != null) {
            if (var2 != null) {
                Bookmark var3 = Bookmark.i(this.q, var1, var2);
                d var4 = this.q.O1();
                var4.a(var3);
            }
        }
        f var5 = MainActivity.k1(this.q);
        Object var6 = var5.getItem(p2);
        if (var6 != null) {
            a$b var7 = l.e("menu_drawer", "open_in_drawer", "by", "top_window");
            i var8 = var6.s();
            String var9 = var8.A();
            a$b var10 = var7.c("tgt", var9);
            var10.e();
            this.q.d2();
            this.q.o2(var6, "history", null, null, null);
        }
        return;
    }
}
