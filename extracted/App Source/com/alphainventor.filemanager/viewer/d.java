// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import java.util.List;

public class d extends ArrayAdapter {

    static List X;
    LayoutInflater q;

    public d(Context p0) {
        List var1 = d.c();
        super(p0, 0, var1);
        Context var3 = this.getContext();
        LayoutInflater var4 = LayoutInflater.from(var3);
        this.q = var4;
        return;
    }

    public static List c() {
        if (d.X != null && d.X != 0) {
            // jump to target [offset 119]
        }
        ArrayList var4 = new ArrayList();
        d.X = var4;
        d$a var6 = new d$a("0.25X", 1048576000);
        boolean var7 = var4.add(var6);
        d$a var8 = new d$a("0.5X", 1056964608);
        boolean var9 = d.X.add(var8);
        d$a var10 = new d$a("0.75X", 1061158912);
        boolean var11 = d.X.add(var10);
        d$a var12 = new d$a("1X", 1065353216);
        boolean var13 = d.X.add(var12);
        d$a var14 = new d$a("1.25X", 1067450368);
        boolean var15 = d.X.add(var14);
        d$a var16 = new d$a("1.5X", 1069547520);
        boolean var17 = d.X.add(var16);
        d$a var18 = new d$a("1.75X", 1071644672);
        boolean var19 = d.X.add(var18);
        d$a var20 = new d$a("2X", 1073741824);
        boolean var21 = d.X.add(var20);
        return d.X;
    }

    public static int d(float p0) {
        List var1 = d.c();
        int var2 = var1.size();
        if (0 >= var2) {
            // jump to target [offset 18]
        }
        Object var6 = var1.get(0);
        if (var6.b != null && var6.b != 0) {
            // jump to target [offset 3]
        }
        return 0;
        b.f();
        int var12 = d.d(1065353216);
        return var12;
    }

    public View b(int p0, View p1, ViewGroup p2, int p3) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 9]
        }
        View var4 = this.q.inflate(p3, p2, 0);
        Object var5 = this.getItem(p0);
        var4.setText(var5.a);
        return var4;
    }

    public View getDropDownView(int p0, View p1, ViewGroup p2) {
        View var1 = this.b(p0, p1, p2, 2131558589);
        return var1;
    }

    public View getView(int p0, View p1, ViewGroup p2) {
        View var1 = this.b(p0, p1, p2, 2131558588);
        return var1;
    }
}
