// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPermissions (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageItemInfo;

public class UnityPermissions {

    private static final String SKIP_DIALOG_METADATA_NAME = "unityplayer.SkipPermissionsDialog";

    public UnityPermissions() {
        super();
        return;
    }

    private static boolean checkInfoForMetadata(PackageItemInfo p0) {
        boolean var1 = p0.metaData.getBoolean("unityplayer.SkipPermissionsDialog");
        return var1;
        return false;
    }

    public static boolean hasUserAuthorizedPermission(Context p0, String p1) {
        int var1 = p0.checkCallingOrSelfPermission(p1);
        if (var1 == 0) {
            return true;
        }
        return false;
    }

    public static void requestUserPermissions(Activity p0, String[] p1, IPermissionRequestCallbacks p2) {
        if (p0 != null) {
            if (p1 != null) {
                if (p1.length != 0) {
                    if ((p0 instanceof IUnityPermissionRequestSupport)) {
                        PermissionRequest var1 = new PermissionRequest(p1, p2);
                        p0.requestPermissions(var1);
                        return;
                    }
                    p0.requestPermissions(p1, 96489);
                }
            }
        }
        return;
    }

    static boolean shouldShowRequestPermissionRationale(Activity p0, String p1) {
        boolean var1 = p0.shouldShowRequestPermissionRationale(p1);
        return var1;
    }

    public static boolean skipPermissionsDialog(Activity p0) {
        PackageManager var1 = p0.getPackageManager();
        ComponentName var2 = p0.getComponentName();
        ActivityInfo var3 = var1.getActivityInfo(var2, 128);
        String var4 = p0.getPackageName();
        ApplicationInfo var5 = var1.getApplicationInfo(var4, 128);
        boolean var6 = UnityPermissions.checkInfoForMetadata(var3);
        if (!var6) {
            boolean var7 = UnityPermissions.checkInfoForMetadata(var5);
            if (!var7) { break; }
        }
        return true;
        return false;
    }
}
