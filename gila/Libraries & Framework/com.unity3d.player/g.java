// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

public final class g implements OnCompleteListener {

    public final IAssetPackManagerDownloadStatusCallback a;
    public final UnityPlayer b;
    public final String[] c;

    public g(UnityPlayer p0, IAssetPackManagerDownloadStatusCallback p1, String[] p2) {
        super();
        this.b = p0;
        this.a = p1;
        this.c = p2;
        return;
    }

    public final void onComplete(Task p0) {
        Object var1 = p0.getResult();
        Map var2 = var1.packStates();
        int var3 = var2.size();
        if (var3 != 0) {
            Vector var4 = new Vector();
            Collection var5 = var2.values();
            Iterator var6 = var5.iterator();
            boolean var7 = var6.hasNext();
            if (var7) {
                Object var8 = var6.next();
                int var9 = var8.errorCode();
                if (var9 == 0) {
                    int var10 = var8.status();
                    if (var10 != 4) {
                        int var11 = var8.status();
                        if (var11 != 5) {
                            int var12 = var8.status();
                            if (var12 != 0) {
                                String var13 = var8.name();
                                boolean var14 = var4.add(var13);
                                continue;
                            }
                        }
                    }
                }
                String var15 = var8.name();
                int var16 = var8.status();
                int var17 = var8.errorCode();
                long var18 = var1.totalBytes();
                if (var16 != 4) {
                }
                Set var19 = Collections.singleton(this.a);
                e var20 = new e(var19, var15, var16, var18, 0L, 0, var17);
                this.b.invokeOnMainThread(var20);
                continue;
            }
            int var21 = var4.size();
            if (var21 > 0) {
                Class var22 = j.e.getClass();
                if (j.e.d == null) {
                    f var23 = new f(j.e, this.b, this.a);
                    j.e.b.registerListener(var23);
                    j.e.d = var23;
                } else {
                    j.e.d.a(this.a);
                }
                boolean var24 = j.e.c.addAll(var4);
                Task var25 = j.e.b.fetch(var4);
                return;
                throw var26;
                if (var26.c.length == 1) {
                    if ((var27 instanceof AssetPackException)) {
                        int var28 = var27.getErrorCode();
                    } else {
                        Throwable var29 = var27.getCause();
                        if (var29 != null) { continue; }
                        continue;
                    }
                    Set var30 = Collections.singleton(var26.a);
                    e var31 = new e(var30, var26.c[0], 0, 0L, 0L, 0, var28);
                    var26.b.invokeOnMainThread(var31);
                } else {
                    Class var32 = j.e.getClass();
                    if (0 < var26.c.length) {
                        List var33 = Collections.singletonList(var26.c[0]);
                        Task var34 = j.e.b.getPackStates(var33);
                        new String[1][0] = var26.c[0];
                        g var35 = new g(j.e.a, var26.a, new String[1]);
                        Task var36 = var34.addOnCompleteListener(var35);
                        continue;
                    }
                }
            }
        }
        return;
    }
}
