// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a8.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a8;

import com.box.androidsdk.content.models.BoxSession;
import java.io.InputStream;
import java.io.OutputStream;

public class b extends a {

    public b(BoxSession p0) {
        new a(p0);
        return;
    }

    public BoxRequestsFile$CopyFile c(String p0, String p1) {
        String var1 = this.g(p0);
        new BoxRequestsFile$CopyFile(p0, p1, var1, this.a);
        return new BoxRequestsFile$CopyFile(p0, p1, var1, this.a);
    }

    public BoxRequestsFile$DeleteFile d(String p0) {
        String var1 = this.i(p0);
        new BoxRequestsFile$DeleteFile(p0, var1, this.a);
        return new BoxRequestsFile$DeleteFile(p0, var1, this.a);
    }

    public BoxRequestsFile$DownloadFile e(OutputStream p0, String p1) {
        String var1 = this.h(p1);
        new BoxRequestsFile$DownloadFile(p1, p0, var1, this.a);
        return new BoxRequestsFile$DownloadFile(p1, p0, var1, this.a);
    }

    public BoxRequestsFile$DownloadThumbnail f(OutputStream p0, String p1) {
        String var1 = this.m(p1);
        new BoxRequestsFile$DownloadThumbnail(p1, p0, var1, this.a);
        return new BoxRequestsFile$DownloadThumbnail(p1, p0, var1, this.a);
    }

    public String g(String p0) {
        new StringBuilder();
        String var2 = this.i(p0);
        StringBuilder var3 = new StringBuilder().append(var2);
        StringBuilder var4 = new StringBuilder().append("/copy");
        String var5 = new StringBuilder().toString();
        String var6 = String.format(Locale.ENGLISH, var5, new Object[0]);
        return var6;
    }

    public String h(String p0) {
        new StringBuilder();
        String var2 = this.i(p0);
        StringBuilder var3 = new StringBuilder().append(var2);
        StringBuilder var4 = new StringBuilder().append("/content");
        String var5 = new StringBuilder().toString();
        return var5;
    }

    public String i(String p0) {
        String var1 = this.l();
        String var2 = d.s(var1, "/", p0);
        return var2;
    }

    public String j(String p0) {
        String var1 = this.a();
        new StringBuilder();
        StringBuilder var3 = new StringBuilder().append(var1);
        StringBuilder var4 = new StringBuilder().append("/files/");
        StringBuilder var5 = new StringBuilder().append(p0);
        StringBuilder var6 = new StringBuilder().append("/content");
        String var7 = new StringBuilder().toString();
        return var7;
    }

    public String k() {
        String var1 = this.a();
        String var2 = l.l(var1, "/files/content");
        return var2;
    }

    public String l() {
        String var1 = this.b();
        String var2 = l.l(var1, "/files");
        return var2;
    }

    public String m(String p0) {
        new StringBuilder();
        String var2 = this.i(p0);
        StringBuilder var3 = new StringBuilder().append(var2);
        StringBuilder var4 = new StringBuilder().append("/thumbnail");
        String var5 = new StringBuilder().toString();
        return var5;
    }

    public BoxRequestsFile$UpdateFile n(String p0) {
        String var1 = this.i(p0);
        new BoxRequestsFile$UpdateFile(p0, var1, this.a);
        return new BoxRequestsFile$UpdateFile(p0, var1, this.a);
    }

    public BoxRequestsFile$UploadNewVersion o(InputStream p0, String p1) {
        String var1 = this.j(p1);
        new BoxRequestsFile$UploadNewVersion(p0, var1, this.a);
        return new BoxRequestsFile$UploadNewVersion(p0, var1, this.a);
    }

    public BoxRequestsFile$UploadFile p(InputStream p0, String p1, String p2) {
        String var1 = this.k();
        new BoxRequestsFile$UploadFile(p0, p1, p2, var1, this.a);
        return new BoxRequestsFile$UploadFile(p0, p1, p2, var1, this.a);
    }
}
