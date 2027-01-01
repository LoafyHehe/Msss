// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.qck.nativegallerybridge.NativeGalleryUtils (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.qck.nativegallerybridge;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.OutputStream;

public class NativeGalleryUtils {

    private static int isXiaomiOrMIUI;
    private static String secondaryStoragePath;

    static {
        return;
    }

    public NativeGalleryUtils() {
        super();
        return;
    }

    public static String GetPathFromURI(Context p0, Uri p1) {
        if (p1 == null) {
            return null;
        }
        Context var1 = p0.getApplicationContext();
        boolean var2 = DocumentsContract.isDocumentUri(var1, p1);
        if (var2) {
            String var3 = p1.getAuthority();
            boolean var4 = "com.android.externalstorage.documents".equals(var3);
            if (var4) {
                String var5 = DocumentsContract.getDocumentId(p1);
                String[] var6 = var5.split(":");
                boolean var7 = "primary".equalsIgnoreCase(var6[0]);
                if (var7) {
                    StringBuilder var8 = new StringBuilder();
                    File var9 = Environment.getExternalStorageDirectory();
                    var8.append(var9);
                    var8.append(File.separator);
                    var8.append(var6[1]);
                    String var10 = var8.toString();
                    return var10;
                }
                boolean var11 = "raw".equalsIgnoreCase(var6[0]);
                if (var11) {
                    return var6[1];
                }
                String var12 = NativeGalleryUtils.GetSecondaryStoragePathFor(var6[1]);
                return var12;
            }
            String var13 = p1.getAuthority();
            boolean var14 = "com.android.providers.downloads.documents".equals(var13);
            if (var14) {
                String var15 = DocumentsContract.getDocumentId(p1);
                boolean var16 = var15.startsWith("raw:");
                if (var16) {
                    String var17 = var15.substring(4);
                    return var17;
                }
                int var18 = var15.indexOf(58);
                if (var18 < 0) {
                    Uri var19 = Uri.parse("content://downloads/public_downloads");
                    long var20 = Long.parseLong(var15);
                    Uri var21 = ContentUris.withAppendedId(var19, var20);
                } else {
                    return null;
                    String var22 = p1.getAuthority();
                    boolean var23 = "com.android.providers.media.documents".equals(var22);
                    if (var23) {
                        String var24 = DocumentsContract.getDocumentId(p1);
                        String[] var25 = var24.split(":");
                        new String[1][0] = var25[1];
                    }
                }
            }
        }
        String var26 = p1.getScheme();
        boolean var27 = "content".equalsIgnoreCase(var26);
        if (var27) {
            new String[1][0] = "_data";
            ContentResolver var28 = p0.getContentResolver();
            Cursor var29 = var28.query(p1, new String[1], null, null, null);
            if (var29 != null) {
                int var30 = var29.getColumnIndexOrThrow("_data");
                boolean var31 = var29.moveToFirst();
                if (var31) {
                    String var32 = var29.getString(var30);
                    if (var32 != null) {
                        int var33 = var32.length();
                        if (var33 > 0) {
                            if (var29 != null) {
                                var29.close();
                            }
                            return var32;
                        } else {
                            if (var29 == null) { break; }
                            var29.close();
                        }
                    }
                }
            }
            if (var29 != null) {
                var29.close();
            }
            throw var34;
            if (true) { break; }
            continue;
        }
        String var36 = p1.getScheme();
        boolean var37 = "file".equalsIgnoreCase(var36);
        if (var37) {
            String var38 = p1.getPath();
            return var38;
        }
        return null;
        int var40 = Log.e("Unity", "Exception:", var39);
        return null;
    }

    private static String GetSecondaryStoragePathFor(String p0) {
        if (NativeGalleryUtils.secondaryStoragePath == null) {
            File var1 = Environment.getExternalStorageDirectory();
            String var2 = var1.getAbsolutePath();
            String var3 = System.getenv("SECONDARY_STORAGE");
            if (var3 != null) {
                int var4 = var3.length();
                if (var4 != 0) { break; }
            }
            String var5 = System.getenv("EXTERNAL_SDCARD_STORAGE");
            if (var5 != null) {
                int var6 = var5.length();
                if (var6 > 0) {
                    boolean var7 = var5.contains(":");
                    if (!var7) {
                        StringBuilder var8 = new StringBuilder();
                        var8.append(var5);
                        var8.append(":");
                        String var9 = var8.toString();
                    }
                    String[] var10 = var9.split(":");
                    if (0 < var10.length) {
                        if (var10[0] != null) {
                            int var11 = var10[0].length();
                            if (var11 > 0) {
                                File var12 = new File(var10[0]);
                                boolean var13 = var12.exists();
                                if (!var13) { break; }
                                boolean var14 = var12.isDirectory();
                                if (!var14) { break; }
                                boolean var15 = var12.canRead();
                                if (!var15) { break; }
                                String var16 = var12.getAbsolutePath();
                                boolean var17 = var16.equalsIgnoreCase(var2);
                                if (var17) { break; }
                                StringBuilder var18 = new StringBuilder();
                                String var19 = var12.getAbsolutePath();
                                var18.append(var19);
                                var18.append(File.separator);
                                var18.append(p0);
                                String var20 = var18.toString();
                                File var21 = new File(var20);
                                boolean var22 = var21.exists();
                                if (!var22) { break; }
                                String var23 = var12.getAbsolutePath();
                                NativeGalleryUtils.secondaryStoragePath = var23;
                                return var20;
                            }
                        }
                        continue;
                    }
                }
            }
            new String[7][0] = "/storage";
            new String[7][1] = "/mnt";
            new String[7][2] = "/storage/removable";
            new String[7][3] = "/removable";
            new String[7][4] = "/data";
            new String[7][5] = "/mnt/media_rw";
            new String[7][6] = "/mnt/sdcard0";
            if (0 < 7) {
                File var24 = new File(new String[7][0]);
                File[] var25 = var24.listFiles();
                if (0 < var25.length) {
                    boolean var26 = var25[0].exists();
                    if (var26) {
                        boolean var27 = var25[0].isDirectory();
                        if (var27) {
                            boolean var28 = var25[0].canRead();
                            if (var28) {
                                String var29 = var25[0].getAbsolutePath();
                                boolean var30 = var29.equalsIgnoreCase(var2);
                                if (var30) { break; }
                                StringBuilder var31 = new StringBuilder();
                                String var32 = var25[0].getAbsolutePath();
                                var31.append(var32);
                                var31.append(File.separator);
                                var31.append(p0);
                                String var33 = var31.toString();
                                File var34 = new File(var33);
                                boolean var35 = var34.exists();
                                if (!var35) { break; }
                                String var36 = var25[0].getAbsolutePath();
                                NativeGalleryUtils.secondaryStoragePath = var36;
                                return var33;
                            }
                        }
                    }
                    continue;
                }
                continue;
            }
            NativeGalleryUtils.secondaryStoragePath = "_NulL_";
        } else {
            boolean var37 = NativeGalleryUtils.secondaryStoragePath.equals("_NulL_");
            if (!var37) {
                StringBuilder var38 = new StringBuilder();
                var38.append(NativeGalleryUtils.secondaryStoragePath);
                var38.append(File.separator);
                var38.append(p0);
                String var39 = var38.toString();
                return var39;
            }
        }
        return null;
    }

    public static boolean IsXiaomiOrMIUI() {
        if (NativeGalleryUtils.isXiaomiOrMIUI > 0) {
            return true;
        }
        if (NativeGalleryUtils.isXiaomiOrMIUI < 0) {
            return false;
        }
        boolean var1 = "xiaomi".equalsIgnoreCase(Build.MANUFACTURER);
        if (var1) {
            NativeGalleryUtils.isXiaomiOrMIUI = 1;
            return true;
        }
        Runtime var2 = Runtime.getRuntime();
        Process var3 = var2.exec("getprop ro.miui.ui.version.name");
        InputStream var4 = var3.getInputStream();
        InputStreamReader var5 = new InputStreamReader(var4);
        BufferedReader var6 = new BufferedReader(var5, 1024);
        String var7 = var6.readLine();
        if (var7 != null) {
            int var8 = var7.length();
            if (var8 > 0) {
                NativeGalleryUtils.isXiaomiOrMIUI = 1;
                var6.close();
                return true;
            }
        }
        NativeGalleryUtils.isXiaomiOrMIUI = -1;
        var6.close();
        return false;
        NativeGalleryUtils.isXiaomiOrMIUI = var9;
        if (var6 != null) {
            var6.close();
        }
        return false;
        if (var6 != null) {
            var6.close();
        }
        throw var9;
    }

    public static boolean WriteFileToStream(File p0, OutputStream p1) {
        FileInputStream var1 = new FileInputStream(p0);
        int var2 = var1.read(new byte[1024]);
        if (var2 > 0) {
            p1.write(new byte[1024], 0, var2);
            continue;
        }
        var1.close();
        int var4 = Log.e("Unity", "Exception:", var3);
        p1.close();
        int var6 = Log.e("Unity", "Exception:", var5);
        return true;
        var1.close();
        int var9 = Log.e("Unity", "Exception:", var8);
        throw var7;
        int var12 = Log.e("Unity", "Exception:", var11);
        p1.close();
        int var14 = Log.e("Unity", "Exception:", var13);
        return false;
        p1.close();
        int var16 = Log.e("Unity", "Exception:", var15);
        throw var10;
    }
}
