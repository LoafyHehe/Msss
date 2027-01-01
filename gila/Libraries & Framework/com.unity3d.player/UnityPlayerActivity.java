// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPlayerActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;

public class UnityPlayerActivity extends Activity implements IUnityPlayerLifecycleEvents, IUnityPermissionRequestSupport, IUnityPlayerSupport {

    protected UnityPlayerForActivityOrService mUnityPlayer;

    public UnityPlayerActivity() {
        super();
        return;
    }

    public boolean dispatchKeyEvent(KeyEvent p0) {
        int var1 = p0.getAction();
        if (var1 == 2) {
            boolean var2 = this.mUnityPlayer.injectEvent(p0);
            return var2;
        }
        boolean var3 = super.dispatchKeyEvent(p0);
        return var3;
    }

    public UnityPlayer getUnityPlayerConnection() {
        UnityPlayerForActivityOrService var1 = this.getUnityPlayerConnection();
        return var1;
    }

    public UnityPlayerForActivityOrService getUnityPlayerConnection() {
        return this.mUnityPlayer;
    }

    public void onConfigurationChanged(Configuration p0) {
        super.onConfigurationChanged(p0);
        this.mUnityPlayer.configurationChanged(p0);
        return;
    }

    protected void onCreate(Bundle p0) {
        boolean var1 = this.requestWindowFeature(1);
        super.onCreate(p0);
        Intent var2 = this.getIntent();
        String var3 = var2.getStringExtra("unity");
        String var4 = this.updateUnityCommandLineArguments(var3);
        Intent var5 = this.getIntent();
        Intent var6 = var5.putExtra("unity", var4);
        UnityPlayerForActivityOrService var7 = new UnityPlayerForActivityOrService(this, this);
        this.mUnityPlayer = var7;
        FrameLayout var8 = var7.getFrameLayout();
        this.setContentView(var8);
        FrameLayout var9 = this.mUnityPlayer.getFrameLayout();
        boolean var10 = var9.requestFocus();
        return;
    }

    protected void onDestroy() {
        this.mUnityPlayer.destroy();
        super.onDestroy();
        return;
    }

    public boolean onGenericMotionEvent(MotionEvent p0) {
        FrameLayout var1 = this.mUnityPlayer.getFrameLayout();
        boolean var2 = var1.onGenericMotionEvent(p0);
        return var2;
    }

    public boolean onKeyDown(int p0, KeyEvent p1) {
        FrameLayout var1 = this.mUnityPlayer.getFrameLayout();
        boolean var2 = var1.onKeyDown(p0, p1);
        return var2;
    }

    public boolean onKeyUp(int p0, KeyEvent p1) {
        FrameLayout var1 = this.mUnityPlayer.getFrameLayout();
        boolean var2 = var1.onKeyUp(p0, p1);
        return var2;
    }

    public void onLowMemory() {
        super.onLowMemory();
        this.mUnityPlayer.onTrimMemory(UnityPlayerForActivityOrService$MemoryUsage.Critical);
        return;
    }

    public void onMultiWindowModeChanged(boolean p0, Configuration p1) {
        super.onMultiWindowModeChanged(p0, p1);
        this.mUnityPlayer.onMultiWindowModeChanged(p0, p1);
        return;
    }

    protected void onNewIntent(Intent p0) {
        this.setIntent(p0);
        this.mUnityPlayer.newIntent(p0);
        return;
    }

    protected void onPause() {
        super.onPause();
        this.mUnityPlayer.onPause();
        return;
    }

    public void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        super.onRequestPermissionsResult(p0, p1, p2);
        this.mUnityPlayer.permissionResponse(this, p0, p1, p2);
        return;
    }

    protected void onResume() {
        super.onResume();
        this.mUnityPlayer.onResume();
        return;
    }

    protected void onStart() {
        super.onStart();
        this.mUnityPlayer.onStart();
        return;
    }

    protected void onStop() {
        super.onStop();
        this.mUnityPlayer.onStop();
        return;
    }

    public boolean onTouchEvent(MotionEvent p0) {
        FrameLayout var1 = this.mUnityPlayer.getFrameLayout();
        boolean var2 = var1.onTouchEvent(p0);
        return var2;
    }

    public void onTrimMemory(int p0) {
        super.onTrimMemory(p0);
        if (p0 != 5) {
            if (p0 != 10) {
                if (p0 != 15) {
                    return;
                }
                this.mUnityPlayer.onTrimMemory(UnityPlayerForActivityOrService$MemoryUsage.Critical);
                return;
            }
            this.mUnityPlayer.onTrimMemory(UnityPlayerForActivityOrService$MemoryUsage.High);
            return;
        }
        this.mUnityPlayer.onTrimMemory(UnityPlayerForActivityOrService$MemoryUsage.Medium);
        return;
    }

    public void onUnityPlayerQuitted() {
        return;
    }

    public void onUnityPlayerUnloaded() {
        boolean var1 = this.moveTaskToBack(true);
        return;
    }

    public void onWindowFocusChanged(boolean p0) {
        super.onWindowFocusChanged(p0);
        this.mUnityPlayer.windowFocusChanged(p0);
        return;
    }

    public void requestPermissions(PermissionRequest p0) {
        this.mUnityPlayer.addPermissionRequest(p0);
        return;
    }

    protected String updateUnityCommandLineArguments(String p0) {
        return p0;
    }
}
