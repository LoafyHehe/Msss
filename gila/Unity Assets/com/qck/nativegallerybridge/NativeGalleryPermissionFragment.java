// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.qck.nativegallerybridge.NativeGalleryPermissionFragment (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.qck.nativegallerybridge;

import android.app.Fragment;
import android.os.Bundle;

public class NativeGalleryPermissionFragment extends Fragment {

    public static final String MEDIA_TYPE_ID = "NG_MediaType";
    private static final int PERMISSIONS_REQUEST_CODE = 123655;
    public static final String READ_PERMISSION_ONLY = "NG_ReadOnly";
    private final NativeGalleryPermissionReceiver permissionReceiver;

    public NativeGalleryPermissionFragment() {
        super();
        this.permissionReceiver = null;
        return;
    }

    public NativeGalleryPermissionFragment(NativeGalleryPermissionReceiver p0) {
        super();
        this.permissionReceiver = p0;
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        if (this.permissionReceiver == null) {
            this.onRequestPermissionsResult(123655, new String[0], new int[0]);
            return;
        }
        Bundle var1 = this.getArguments();
        boolean var2 = var1.getBoolean("NG_ReadOnly");
        if (!var2) {
            if (Build$VERSION.SDK_INT < 30) {
                new String[2][0] = "android.permission.WRITE_EXTERNAL_STORAGE";
                new String[2][1] = "android.permission.READ_EXTERNAL_STORAGE";
                this.requestPermissions(new String[2], 123655);
                return;
            }
        }
        if (Build$VERSION.SDK_INT >= 33) {
            Activity var3 = this.getActivity();
            ApplicationInfo var4 = var3.getApplicationInfo();
            if (var4.targetSdkVersion >= 33) {
                this.onRequestPermissionsResult(123655, new String[0], new int[0]);
                return;
            }
        }
        new String[1][0] = "android.permission.READ_EXTERNAL_STORAGE";
        this.requestPermissions(new String[1], 123655);
        return;
    }

    public void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        if (p0 != 123655) {
            return;
        }
        if (this.permissionReceiver == null) {
            int var1 = Log.e("Unity", "Fragment data got reset while asking permissions!");
            FragmentManager var2 = this.getFragmentManager();
            FragmentTransaction var3 = var2.beginTransaction();
            FragmentTransaction var4 = var3.remove(this);
            int var5 = var4.commitAllowingStateLoss();
            return;
        }
        if (p1.length != 0) {
            if (p2.length != 0) {
                if (0 < p1.length) {
                    if (0 < p2.length) {
                        if (p2[0] == -1) {
                            boolean var6 = this.shouldShowRequestPermissionRationale(p1[0]);
                            if (var6) {
                                continue;
                            }
                        }
                    }
                }
            }
        }
        this.permissionReceiver.OnPermissionResult(1);
        FragmentManager var7 = this.getFragmentManager();
        FragmentTransaction var8 = var7.beginTransaction();
        FragmentTransaction var9 = var8.remove(this);
        int var10 = var9.commitAllowingStateLoss();
        Activity var11 = this.getActivity();
        Activity var12 = this.getActivity();
        Class var13 = var12.getClass();
        Intent var14 = new Intent(var11, var13);
        Intent var15 = var14.setFlags(131072);
        Activity var16 = this.getActivity();
        boolean var17 = var16.startActivityIfNeeded(var14, 0);
        return;
        int var19 = Log.e("Unity", "Exception (resume):", var18);
        return;
    }
}
