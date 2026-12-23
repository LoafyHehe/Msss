// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1) {
            f var2 = f.k(p0);
            var2.b(201);
            return;
        }
        boolean var3 = o0.f.equals(p1);
        if (var3) {
            f var4 = f.k(p0);
            var4.b(202);
            return;
        }
        f var5 = f.k(p0);
        var5.b(201);
        f var6 = f.k(p0);
        var6.b(202);
        return;
    }

    public static void b(Context p0, boolean p1) {
        boolean var1 = j.J(p0);
        if (!var1) {
            return;
        }
        Intent var2 = new Intent(p0, StorageCheckReceiver.class);
        Intent var3 = var2.setAction("filemanager.intent.action.STORAGE_CHECK");
        PendingIntent var4 = k.b(p0, 200, var2, 0);
        Calendar var5 = Calendar.getInstance();
        int var6 = var5.get(11);
        var5.set(11, 21);
        var5.set(12, 0);
        var5.set(13, 0);
        var5.set(14, 0);
        long var7 = var5.getTimeInMillis();
        if ((21 - var6) <= 1) {
        }
        Object var8 = p0.getSystemService("alarm");
        var8.cancel(var4);
        var8.setInexactRepeating(1, (var7 + 86400000L), r5, 86400000L, r7, var4);
        return;
        b var10 = c.h();
        b var11 = var10.f();
        b var12 = var11.d("AlarmManager Error");
        b var13 = var12.l(var9);
        var13.h();
        return;
    }

    private static void c(Context p0, CharSequence p1, o0 p2, int p3) {
        f var1 = f.k(p0);
        Notification var2 = var1.i(p0, p2, p1);
        f var3 = f.k(p0);
        var3.m(p3, var2);
        a var4 = a.i();
        a$b var5 = var4.m("notification", "storage_full_notified");
        i var6 = p2.d();
        String var7 = var6.A();
        a$b var8 = var5.c("loc", var7);
        var8.e();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        b.k(p0);
        boolean var1 = j.J(p0);
        if (!var1) {
        } else {
            boolean var2 = m.e(p0);
            if (!var2) {
            } else {
                j var3 = j.G();
                boolean var4 = var3.o0(p0);
                if (var4) {
                    String var5 = p0.getString(2131952176);
                    j var6 = j.G();
                    float var7 = var6.Q();
                    StringBuilder var8 = new StringBuilder("<font color='red'>");
                    String var9 = v.Q(var7);
                    var8.append(var9);
                    var8.append("</font>");
                    String var10 = var8.toString();
                    new Object[2][0] = var5;
                    new Object[2][1] = var10;
                    String var11 = p0.getString(2131952672, new Object[2]);
                    Spanned var12 = Html.fromHtml(var11);
                    StorageCheckReceiver.c(p0, var12, o0.e, 201);
                }
                j var13 = j.G();
                boolean var14 = var13.t0();
                if (var14) {
                    j var15 = j.G();
                    boolean var16 = var15.u0(p0);
                    if (var16) {
                        String var17 = p0.getString(2131952189);
                        j var18 = j.G();
                        float var19 = var18.V();
                        StringBuilder var20 = new StringBuilder("<font color='red'>");
                        String var21 = v.Q(var19);
                        var20.append(var21);
                        var20.append("</font>");
                        String var22 = var20.toString();
                        new Object[2][0] = var17;
                        new Object[2][1] = var22;
                        String var23 = p0.getString(2131952672, new Object[2]);
                        Spanned var24 = Html.fromHtml(var23);
                        StorageCheckReceiver.c(p0, var24, o0.f, 202);
                    }
                }
            }
        }
        return;
    }
}
