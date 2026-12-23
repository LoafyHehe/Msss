// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.data.ApkPlusInfo (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.data;

import ax.p6.c;

public class ApkPlusInfo {

    public static final String ICON_FILENAME = "icon.png";
    public static final String INFO_FILENAME = "apk+.json";
    public String app_name;
    public int min_sdk_version;
    public String package_name;
    public long version_code;
    public String version_name;

    public ApkPlusInfo() {
        super();
        return;
    }

    public void fillInfo(c p0) {
        String var1 = p0.s();
        this.app_name = var1;
        String var2 = p0.t();
        this.package_name = var2;
        long var3 = p0.A();
        this.version_code = var3;
        String var4 = p0.z();
        this.version_name = var4;
        int var5 = p0.r();
        this.min_sdk_version = var5;
        return;
    }
}
