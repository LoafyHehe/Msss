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
        Context var2 = this.getContext();
        LayoutInflater var3 = LayoutInflater.from(var2);
        this.q = var3;
        return;
    }

    public static List c() {
        if (d.X == null) {
            ArrayList var1 = new ArrayList();
            d.X = var1;
            d$a var2 = new d$a("0.25X", 1048576000);
            boolean var3 = var1.add(var2);
            d$a var4 = new d$a("0.5X", 1056964608);
            boolean var5 = d.X.add(var4);
            d$a var6 = new d$a("0.75X", 1061158912);
            boolean var7 = d.X.add(var6);
            d$a var8 = new d$a("1X", 1065353216);
            boolean var9 = d.X.add(var8);
            d$a var10 = new d$a("1.25X", 1067450368);
            boolean var11 = d.X.add(var10);
            d$a var12 = new d$a("1.5X", 1069547520);
            boolean var13 = d.X.add(var12);
            d$a var14 = new d$a("1.75X", 1071644672);
            boolean var15 = d.X.add(var14);
            d$a var16 = new d$a("2X", 1073741824);
            boolean var17 = d.X.add(var16);
        }
        return d.X;
    }

    public static int d(float p0) {
        List var1 = d.c();
        int var2 = var1.size();
        if (0 < var2) {
            Object var3 = var1.get(0);
            if (Float.compare(var3.b, p0) == 0) {
                return 0;
            }
            continue;
        }
        b.f();
        int var4 = d.d(1065353216);
        return var4;
    }

    public View b(int p0, View p1, ViewGroup p2, int p3) {
        if (p1 == null) {
            View var1 = this.q.inflate(p3, p2, false);
        }
        Object var2 = this.getItem(p0);
        var1.setText(var2.a);
        return var1;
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
