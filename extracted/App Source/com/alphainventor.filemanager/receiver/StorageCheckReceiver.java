// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.receiver.StorageCheckReceiver (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ax.x6.o0;

public class StorageCheckReceiver extends BroadcastReceiver {

    public StorageCheckReceiver() {
        super();
        return;
    }

    public static void a(Context p0, o0 p1) {
        boolean var1 = o0.e.equals(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        f var5 = f.k(p0);
        var5.b(201);
        return;
        boolean var8 = o0.f.equals(p1);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 10]
        }
        f var12 = f.k(var5);
        var12.b(202);
        return;
        f var15 = f.k(var12);
        var15.b(201);
        f var17 = f.k(var12);
        var17.b(202);
        return;
    }

    public static void b(Context p0, boolean p1) {
        boolean var1 = j.J(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        Intent var6 = new Intent(p0, StorageCheckReceiver.class);
        Intent var7 = var6.setAction("filemanager.intent.action.STORAGE_CHECK");
        PendingIntent var8 = k.b(p0, 200, var6, 0);
        Calendar var9 = Calendar.getInstance();
        int var10 = var9.get(11);
        var9.set(11, 21);
        var9.set(12, 0);
        var9.set(13, 0);
        var9.set(14, 0);
        long var15 = var9.getTimeInMillis();
        if (21 > 1) {
            // jump to target [offset 3]
        }
        Object var19 = p0.getSystemService("alarm");
        var19.cancel(var8);
        var19.setInexactRepeating(1, var15, r5, 86400000L, r7, var8);
        return;
        b var23 = c.h();
        b var24 = var23.f();
        b var25 = var24.d("AlarmManager Error");
        b var26 = var25.l(var15);
        var26.h();
        return;
    }

    private static void c(Context p0, CharSequence p1, o0 p2, int p3) {
        f var1 = f.k(p0);
        Notification var2 = var1.i(p0, p2, p1);
        f var3 = f.k(p0);
        var3.m(p3, var2);
        a var5 = a.i();
        a$b var6 = var5.m("notification", "storage_full_notified");
        i var7 = p2.d();
        String var8 = var7.A();
        a$b var9 = var6.c("loc", var8);
        var9.e();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        b.k(p0);
        boolean var2 = j.J(p0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 4]
        }
        boolean var6 = m.e(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        j var10 = j.G();
        boolean var11 = var10.o0(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 57]
        }
        String var15 = p0.getString(2131952176);
        j var16 = j.G();
        float var17 = var16.Q();
        StringBuilder var18 = new StringBuilder("<font color='red'>");
        String var19 = v.Q(var17);
        StringBuilder var20 = var18.append(var19);
        StringBuilder var21 = var18.append("</font>");
        String var22 = var18.toString();
        new Object[2][0] = var15;
        new Object[2][1] = var22;
        String var25 = p0.getString(2131952672, new Object[2]);
        Spanned var26 = Html.fromHtml(var25);
        StorageCheckReceiver.c(p0, var26, o0.e, 201);
        j var28 = j.G();
        boolean var29 = var28.t0();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 67]
        }
        j var33 = j.G();
        boolean var34 = var33.u0(p0);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 57]
        }
        String var38 = p0.getString(2131952189);
        j var39 = j.G();
        float var40 = var39.V();
        StringBuilder var41 = new StringBuilder("<font color='red'>");
        String var42 = v.Q(var40);
        StringBuilder var43 = var41.append(var42);
        StringBuilder var44 = var41.append("</font>");
        String var45 = var41.toString();
        new Object[2][0] = var38;
        new Object[2][1] = var45;
        String var48 = p0.getString(2131952672, new Object[2]);
        Spanned var49 = Html.fromHtml(var48);
        StorageCheckReceiver.c(p0, var49, o0.f, 202);
        return;
    }
}
