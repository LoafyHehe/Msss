// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j8.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j8;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import java.io.InputStream;

public class l extends j {

    private static final UriMatcher Z;

    static {
        new UriMatcher(-1);
        l.Z = new UriMatcher(-1);
        new UriMatcher(-1).addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        new UriMatcher(-1).addURI("com.android.contacts", "contacts/lookup/*", 1);
        new UriMatcher(-1).addURI("com.android.contacts", "contacts/#/photo", 2);
        new UriMatcher(-1).addURI("com.android.contacts", "contacts/#", 3);
        new UriMatcher(-1).addURI("com.android.contacts", "contacts/#/display_photo", 4);
        new UriMatcher(-1).addURI("com.android.contacts", "phone_lookup/*", 5);
        return;
    }

    public l(ContentResolver p0, Uri p1) {
        new j(p0, p1);
        return;
    }

    private InputStream i(Uri p0, ContentResolver p1) {
        int var1 = l.Z.match(p0);
        if (var1 == 1) {
            // jump to target [offset 18]
        }
        if (var1 == 3) {
            // jump to target [offset 10]
        }
        if (var1 == 5) {
            // jump to target [offset 12]
        }
        InputStream var11 = p1.openInputStream(p0);
        return var11;
        InputStream var13 = this.j(p1, var11);
        return var13;
        Uri var15 = ContactsContract$Contacts.lookupContact(p1, var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 7]
        }
        InputStream var19 = this.j(p1, var15);
        return var19;
        new FileNotFoundException("Contact cannot be found");
        throw new FileNotFoundException("Contact cannot be found");
    }

    private InputStream j(ContentResolver p0, Uri p1) {
        InputStream var1 = ContactsContract$Contacts.openContactPhotoInputStream(p0, p1, 1);
        return var1;
    }

    public Class a() {
        return InputStream.class;
    }

    public void c(Object p0) {
        this.g(p0);
        return;
    }

    public Object f(Uri p0, ContentResolver p1) {
        InputStream var1 = this.h(p0, p1);
        return var1;
    }

    public void g(InputStream p0) {
        p0.close();
        return;
    }

    public InputStream h(Uri p0, ContentResolver p1) {
        InputStream var1 = this.i(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        l.h(p0, "InputStream is null for ");
        return 0;
    }
}
