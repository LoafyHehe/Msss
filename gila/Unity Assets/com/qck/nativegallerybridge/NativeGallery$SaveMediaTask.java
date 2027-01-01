// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.qck.nativegallerybridge.NativeGallery$SaveMediaTask (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.qck.nativegallerybridge;

import android.content.Context;
import android.os.AsyncTask;

class NativeGallery$SaveMediaTask extends AsyncTask {

    private NativeGallery$SaveMediaCallback callback;
    private Context context;
    private String directoryName;
    private String filePath;

    public NativeGallery$SaveMediaTask(Context p0, String p1, String p2, NativeGallery$SaveMediaCallback p3) {
        super();
        this.context = p0;
        this.filePath = p1;
        this.directoryName = p2;
        this.callback = p3;
        return;
    }

    protected Object doInBackground(Object[] p0) {
        String var1 = this.doInBackground(p0);
        return var1;
    }

    protected String doInBackground(Void[] p0) {
        File var1 = new File(this.filePath);
        boolean var2 = var1.exists();
        if (!var2) {
            int var3 = Log.e("LCK", "Original media file is missing or inaccessible!");
            return "";
        }
        int var4 = this.filePath.lastIndexOf(46);
        String var5 = var1.getName();
        if (var4 >= 0) {
            String var6 = this.filePath.substring((var4 + 1));
        }
        int var7 = "".length();
        if (var7 > 0) {
            MimeTypeMap var8 = MimeTypeMap.getSingleton();
            String var9 = "".toLowerCase(Locale.ENGLISH);
            String var10 = var8.getMimeTypeFromExtension(var9);
        }
        if (false) {
            boolean var11 = 0.startsWith("image/");
            if (!(var11)) {
                if (true) { break; }
                boolean var12 = 0.startsWith("video/");
                if (!var12) { break; }
            }
        }
        ContentValues var13 = new ContentValues();
        var13.put("_display_name", var5);
        var13.put("mime_type", null);
        long var14 = System.currentTimeMillis();
        Long var15 = Long.valueOf((var14 / 1000L));
        var13.put("date_added", var15);
        long var16 = System.currentTimeMillis();
        Long var17 = Long.valueOf(var16);
        var13.put("datetaken", var17);
        StringBuilder var18 = new StringBuilder();
        var18.append(Environment.DIRECTORY_MOVIES);
        var18.append("/");
        var18.append(this.directoryName);
        String var19 = var18.toString();
        var13.put("relative_path", var19);
        ContentResolver var20 = this.context.getContentResolver();
        Uri var21 = var20.insert(MediaStore$Video$Media.EXTERNAL_CONTENT_URI, var13);
        if (var21 != null) {
            ContentResolver var22 = this.context.getContentResolver();
            OutputStream var23 = var22.openOutputStream(var21);
            boolean var24 = NativeGalleryUtils.WriteFileToStream(var1, var23);
            if (var24) {
                StringBuilder var25 = new StringBuilder("Saved media to: ");
                String var26 = var21.toString();
                var25.append(var26);
                String var27 = var25.toString();
                int var28 = Log.d("LCK", var27);
                ContentResolver var29 = this.context.getContentResolver();
                new String[1][0] = "_data";
                Cursor var30 = var29.query(var21, new String[1], null, null, null);
                if (var30 != null) {
                    boolean var31 = var30.moveToFirst();
                    if (var31) {
                        int var32 = var30.getColumnIndex("_data");
                        if (var32 != -1) {
                            String var33 = var30.getString(var32);
                        }
                    }
                    var30.close();
                }
                if (false) {
                    StringBuilder var34 = new StringBuilder("Resolved absolute path: ");
                    var34.append(null);
                    String var35 = var34.toString();
                    int var36 = Log.d("LCK", var35);
                    Intent var37 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    Intent var38 = var37.setData(var21);
                    this.context.sendBroadcast(var37);
                    return null;
                }
                int var39 = Log.e("LCK", "Failed to resolve absolute path");
                int var42 = Log.e("LCK", "Exception:", var40);
                if (var21 != null) {
                    ContentResolver var43 = this.context.getContentResolver();
                    int var44 = var43.delete(var21, null, null);
                }
            }
        }
        return "";
        StringBuilder var45 = new StringBuilder("Unsupported file type: ");
        var45.append(null);
        String var46 = var45.toString();
        int var47 = Log.e("LCK", var46);
        return "";
    }

    protected void onPostExecute(Object p0) {
        this.onPostExecute(p0);
        return;
    }

    protected void onPostExecute(String p0) {
        if (this.callback != null) {
            if (p0 != null) {
                boolean var1 = p0.isEmpty();
                if (var1) {
                }
            }
            this.callback.onMediaSaved(false, p0);
        }
        File var2 = new File(this.filePath);
        boolean var3 = var2.exists();
        if (var3) {
            boolean var4 = var2.delete();
        }
        return;
    }
}
