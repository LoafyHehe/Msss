// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.PlayAssetDeliveryUnityWrapper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Activity;
import android.content.Context;

class PlayAssetDeliveryUnityWrapper {

    private static PlayAssetDeliveryUnityWrapper b;
    private final j a;

    private PlayAssetDeliveryUnityWrapper(UnityPlayer p0, Context p1) {
        super();
        this.a = null;
        if (PlayAssetDeliveryUnityWrapper.b == null) {
            Class var1 = this.getClass();
            ClassLoader var2 = var1.getClassLoader();
            Class var3 = var2.loadClass("com.google.android.play.core.assetpacks.AssetPackManager");
            new Class[1][0] = List.class;
            Method var4 = var3.getMethod("getPackStates", new Class[1]);
            Class var5 = var4.getReturnType();
            String var6 = var5.getName();
            boolean var7 = var6.equals("com.google.android.gms.tasks.Task");
            if (var7) {
                j var8 = PlayAssetDeliveryUnityWrapper.a(p0, p1);
                this.a = var8;
            }
            return;
            String var10 = var9.toString();
            t.logError(var10);
            return;
        }
        RuntimeException var11 = new RuntimeException("PlayAssetDeliveryUnityWrapper should be created only once. Use getInstance() instead.");
        throw var11;
    }

    private static j a(UnityPlayer p0, Context p1) {
        if (j.e == null) {
            j var1 = new j(p0, p1);
            j.e = var1;
        }
        return j.e;
    }

    private void a() {
        boolean var1 = this.playCoreApiMissing();
        if (!var1) {
            return;
        }
        RuntimeException var2 = new RuntimeException("AssetPackManager API is not available! Make sure your gradle project includes 'com.google.android.play:asset-delivery' dependency.");
        throw var2;
    }

    public static PlayAssetDeliveryUnityWrapper getInstance() {
        if (PlayAssetDeliveryUnityWrapper.b == null) {
            PlayAssetDeliveryUnityWrapper.class.wait(3000L);
            continue;
            String var2 = var1.toString();
            t.logError(var2);
            continue;
        }
        if (PlayAssetDeliveryUnityWrapper.b != null) {
            return PlayAssetDeliveryUnityWrapper.b;
        }
        RuntimeException var3 = new RuntimeException("PlayAssetDeliveryUnityWrapper is not yet initialised.");
        throw var3;
        throw var4;
    }

    public static PlayAssetDeliveryUnityWrapper init(UnityPlayer p0, Context p1) {
        if (PlayAssetDeliveryUnityWrapper.b == null) {
            PlayAssetDeliveryUnityWrapper var1 = new PlayAssetDeliveryUnityWrapper(p0, p1);
            PlayAssetDeliveryUnityWrapper.b = var1;
            PlayAssetDeliveryUnityWrapper.class.notifyAll();
            return PlayAssetDeliveryUnityWrapper.b;
        }
        RuntimeException var2 = new RuntimeException("PlayAssetDeliveryUnityWrapper.init() should be called only once. Use getInstance() instead.");
        throw var2;
        throw var3;
    }

    public void cancelAssetPackDownload(String p0) {
        new String[1][0] = p0;
        this.cancelAssetPackDownloads(new String[1]);
        return;
    }

    public void cancelAssetPackDownloads(String[] p0) {
        this.a();
        List var1 = Arrays.asList(p0);
        AssetPackStates var2 = this.a.b.cancel(var1);
        return;
    }

    public void downloadAssetPack(String p0, IAssetPackManagerDownloadStatusCallback p1) {
        new String[1][0] = p0;
        this.downloadAssetPacks(new String[1], p1);
        return;
    }

    public void downloadAssetPacks(String[] p0, IAssetPackManagerDownloadStatusCallback p1) {
        this.a();
        Class var1 = this.a.getClass();
        if (p0 != null) {
            if (p0.length != 0) {
                List var2 = Arrays.asList(p0);
                Task var3 = this.a.b.getPackStates(var2);
                g var4 = new g(this.a.a, p1, p0);
                Task var5 = var3.addOnCompleteListener(var4);
            }
        }
        return;
    }

    public String getAssetPackPath(String p0) {
        this.a();
        AssetPackLocation var1 = this.a.b.getPackLocation(p0);
        if (var1 == null) {
            return "";
        }
        String var2 = var1.assetsPath();
        return var2;
    }

    public void getAssetPackState(String p0, IAssetPackManagerStatusQueryCallback p1) {
        new String[1][0] = p0;
        this.getAssetPackStates(new String[1], p1);
        return;
    }

    public void getAssetPackStates(String[] p0, IAssetPackManagerStatusQueryCallback p1) {
        this.a();
        List var1 = Arrays.asList(p0);
        Task var2 = this.a.b.getPackStates(var1);
        i var3 = new i(this.a.a, p1, p0);
        Task var4 = var2.addOnCompleteListener(var3);
        return;
    }

    public boolean playCoreApiMissing() {
        if (this.a == null) {
            return true;
        }
        return false;
    }

    public Object registerDownloadStatusListener(IAssetPackManagerDownloadStatusCallback p0) {
        this.a();
        f var1 = new f(this.a, this.a.a, p0);
        this.a.b.registerListener(var1);
        return var1;
    }

    public void removeAssetPack(String p0) {
        this.a();
        Task var1 = this.a.b.removePack(p0);
        return;
    }

    public void requestToUseMobileData(Activity p0, IAssetPackManagerConfirmationDialogCallback p1) {
        this.a();
        Task var1 = this.a.b.showCellularDataConfirmation(p0);
        d var2 = new d(this.a.a, p1);
        Task var3 = var1.addOnSuccessListener(var2);
        return;
    }

    public void showConfirmationDialog(Activity p0, IAssetPackManagerConfirmationDialogCallback p1) {
        this.a();
        Task var1 = this.a.b.showConfirmationDialog(p0);
        d var2 = new d(this.a.a, p1);
        Task var3 = var1.addOnSuccessListener(var2);
        return;
    }

    public void unregisterDownloadStatusListener(Object p0) {
        this.a();
        Class var1 = this.a.getClass();
        if (!(p0 instanceof f)) {
            return;
        }
        this.a.b.unregisterListener(p0);
        return;
    }
}
