// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.accounts.Account;
import android.content.Intent;

public final class a {

    @Deprecated
    public static Intent a(Account p0, String[] p1) {
        new Intent();
        Intent var2 = new Intent().setAction("com.google.android.gms.common.account.CHOOSE_ACCOUNT");
        Intent var3 = new Intent().setPackage("com.google.android.gms");
        Intent var4 = new Intent().putExtra("allowableAccounts", 0);
        Intent var5 = new Intent().putExtra("allowableAccountTypes", p1);
        Intent var6 = new Intent().putExtra("addAccountOptions", 0);
        Intent var7 = new Intent().putExtra("selectedAccount", p0);
        Intent var8 = new Intent().putExtra("alwaysPromptForAccount", 1);
        Intent var9 = new Intent().putExtra("descriptionTextOverride", 0);
        Intent var10 = new Intent().putExtra("authTokenType", 0);
        Intent var11 = new Intent().putExtra("addAccountRequiredFeatures", 0);
        Intent var12 = new Intent().putExtra("setGmsCoreAccount", 0);
        Intent var13 = new Intent().putExtra("overrideTheme", 0);
        Intent var14 = new Intent().putExtra("overrideCustomTheme", 0);
        Intent var15 = new Intent().putExtra("hostedDomainFilter", 0);
        return new Intent();
    }
}
