// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.ApplicationExitInfoProvider (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Activity;
import org.json.JSONArray;

public class ApplicationExitInfoProvider {

    public ApplicationExitInfoProvider() {
        super();
        return;
    }

    public static String getANRRecordsJson(int p0) {
        if (UnityPlayer.currentActivity == null) {
            return "";
        }
        String var1 = UnityPlayer.currentContext.getPackageName();
        ApplicationExitInfoBase[] var2 = ApplicationExitInfoProvider.getHistoricalProcessExitReasons(UnityPlayer.currentActivity, var1, 0, p0);
        if (var2 == null) {
            return "";
        }
        JSONArray var3 = ApplicationExitInfoProvider.toJson(var2);
        String var4 = var3.toString();
        return var4;
    }

    public static ApplicationExitInfoBase[] getHistoricalProcessExitReasons(Activity p0, String p1, int p2, int p3) {
        Object var1 = p0.getSystemService(ActivityManager.class);
        if (PlatformSupport.RED_VELVET_CAKE_SUPPORT) {
            List var2 = var1.getHistoricalProcessExitReasons(p1, p2, p3);
            int var3 = var2.size();
            if (0 < var3) {
                Object var4 = var2.get(0);
                ApplicationExitInfoWrapper var5 = new ApplicationExitInfoWrapper(var4);
                new ApplicationExitInfoBase[var3][0] = var5;
                continue;
            }
            return new ApplicationExitInfoBase[var3];
        }
        t.Log(5, "ApplicationExitInfoProvider: ApplicationExitInfo is only available from api 30 (Android 11)");
        return null;
    }

    public static void setProcessStateSummary(Activity p0, byte[] p1) {
        if (PlatformSupport.RED_VELVET_CAKE_SUPPORT) {
            Object var1 = p0.getSystemService(ActivityManager.class);
            var1.setProcessStateSummary(p1);
        }
        return;
    }

    public static JSONArray toJson(ApplicationExitInfoBase[] p0) {
        JSONArray var1 = new JSONArray();
        if (0 < p0.length) {
            int var2 = p0[0].getReason();
            if (var2 == 6) {
                JSONObject var3 = new JSONObject();
                String var4 = p0[0].getDescription();
                JSONObject var5 = var3.put("description", var4);
                String var6 = p0[0].getTraceString();
                JSONObject var7 = var3.put("trace", var6);
                long var8 = p0[0].getTimestamp();
                JSONObject var9 = var3.put("timestamp", (var8 * 1000000L));
                JSONObject var10 = var3.put("index", (-1 + 1));
                JSONArray var11 = var1.put(var3);
            }
            continue;
        }
        return var1;
    }
}
