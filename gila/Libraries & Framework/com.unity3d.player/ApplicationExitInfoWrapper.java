// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.ApplicationExitInfoWrapper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.ApplicationExitInfo;
import java.io.InputStream;

class ApplicationExitInfoWrapper extends ApplicationExitInfoBase {

    private ApplicationExitInfo mApplicationExitInfo;

    public ApplicationExitInfoWrapper(ApplicationExitInfo p0) {
        super();
        this.mApplicationExitInfo = p0;
        return;
    }

    protected static Object GetStaticFieldByReflection(Class p0, String p1, Object p2, boolean p3) {
        Field var1 = p0.getDeclaredField(p1);
        if (p3) {
            var1.setAccessible(true);
        }
        Object var2 = var1.get(null);
        return var2;
        StringBuilder var4 = new StringBuilder("ApplicationExitInfo: GetStaticFieldByReflection exception ");
        var4.append(var3);
        String var5 = var4.toString();
        t.Log(6, var5);
        StringBuilder var7 = new StringBuilder("ApplicationExitInfo: GetStaticFieldByReflection NoSuchFieldException ");
        var7.append(var6);
        String var8 = var7.toString();
        t.Log(6, var8);
        return p2;
    }

    private boolean checkSupport() {
        if (this.mApplicationExitInfo != null) {
            if (PlatformSupport.RED_VELVET_CAKE_SUPPORT) {
                return true;
            }
        }
        return false;
    }

    private byte[] readAllBytes(InputStream p0) {
        if (p0 == null) {
            return null;
        }
        ByteArrayOutputStream var1 = new ByteArrayOutputStream();
        int var2 = p0.read(new byte[1024], 0, 1024);
        if (var2 > 0) {
            var1.write(new byte[1024], 0, var2);
            continue;
        }
        byte[] var3 = var1.toByteArray();
        return var3;
        StringBuilder var5 = new StringBuilder("ApplicationExitInfo: readAllBytes exception ");
        var5.append(var4);
        String var6 = var5.toString();
        t.Log(6, var6);
        throw var4;
    }

    public int describeContents() {
        boolean var1 = this.checkSupport();
        if (var1) {
            int var2 = this.mApplicationExitInfo.describeContents();
            return var2;
        }
        return 0;
    }

    public int getDefiningUid() {
        boolean var1 = this.checkSupport();
        if (var1) {
            int var2 = this.mApplicationExitInfo.getDefiningUid();
            return var2;
        }
        return 0;
    }

    public String getDescription() {
        boolean var1 = this.checkSupport();
        if (var1) {
            String var2 = this.mApplicationExitInfo.getDescription();
            return var2;
        }
        return null;
    }

    public int getImportance() {
        boolean var1 = this.checkSupport();
        if (var1) {
            int var2 = this.mApplicationExitInfo.getImportance();
            return var2;
        }
        return 0;
    }

    public int getPackageUid() {
        boolean var1 = this.checkSupport();
        if (var1) {
            int var2 = this.mApplicationExitInfo.getPackageUid();
            return var2;
        }
        return 0;
    }

    public int getPid() {
        boolean var1 = this.checkSupport();
        if (var1) {
            int var2 = this.mApplicationExitInfo.getPid();
            return var2;
        }
        return 0;
    }

    public String getProcessName() {
        boolean var1 = this.checkSupport();
        if (var1) {
            String var2 = this.mApplicationExitInfo.getProcessName();
            return var2;
        }
        return null;
    }

    public byte[] getProcessStateSummary() {
        boolean var1 = this.checkSupport();
        if (var1) {
            byte[] var2 = this.mApplicationExitInfo.getProcessStateSummary();
            return var2;
        }
        return new byte[0];
    }

    public long getPss() {
        boolean var1 = this.checkSupport();
        if (var1) {
            long var2 = this.mApplicationExitInfo.getPss();
            return var2;
        }
        return 0L;
    }

    public int getRealUid() {
        boolean var1 = this.checkSupport();
        if (var1) {
            int var2 = this.mApplicationExitInfo.getRealUid();
            return var2;
        }
        return 0;
    }

    public int getReason() {
        boolean var1 = this.checkSupport();
        if (var1) {
            int var2 = this.mApplicationExitInfo.getReason();
            return var2;
        }
        return 0;
    }

    public long getRss() {
        boolean var1 = this.checkSupport();
        if (var1) {
            long var2 = this.mApplicationExitInfo.getRss();
            return var2;
        }
        return 0L;
    }

    public int getStatus() {
        boolean var1 = this.checkSupport();
        if (var1) {
            int var2 = this.mApplicationExitInfo.getStatus();
            return var2;
        }
        return 0;
    }

    public long getTimestamp() {
        boolean var1 = this.checkSupport();
        if (var1) {
            long var2 = this.mApplicationExitInfo.getTimestamp();
            return var2;
        }
        return 0L;
    }

    public byte[] getTrace() {
        boolean var1 = this.checkSupport();
        if (var1) {
            InputStream var2 = this.mApplicationExitInfo.getTraceInputStream();
            byte[] var3 = this.readAllBytes(var2);
            return var3;
            StringBuilder var5 = new StringBuilder("ApplicationExitInfo: getTrace exception ");
            var5.append(var4);
            String var6 = var5.toString();
            t.Log(6, var6);
        }
        return null;
    }

    public String getTraceString() {
        byte[] var1 = this.getTrace();
        if (var1 != null) {
            if (var1.length != 0) {
                String var2 = new String(var1, StandardCharsets.UTF_8);
                return var2;
            }
        }
        return "";
    }
}
