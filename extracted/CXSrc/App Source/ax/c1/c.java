# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 4 methods • 1 annotations • max 6 registers

.class public final Lax/c1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c1/c$a;
    }
.end annotation


# static fields
.field public static final a:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    new-array v0, v0, [Ljava/lang/String;

    .line 3
    #@3
    .line 4
    sput-object v0, Lax/c1/c;->a:[Ljava/lang/String;

    .line 5
    #@5
    .line 6
    return-void
.end method

.method public static a(Landroid/view/inputmethod/EditorInfo;)[Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    #@2
    .line 3
    const/16 v1, 0x19

    .line 4
    #@4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p0, p0, Landroid/view/inputmethod/EditorInfo;->contentMimeTypes:[Ljava/lang/String;

    .line 8
    #@8
    .line 9
    if-eqz p0, :cond_3

    .line 10
    #@a
    .line 11
    return-object p0

    #@b
    .line 12
    :cond_0
    iget-object v0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    .line 13
    #@d
    .line 14
    if-nez v0, :cond_1

    .line 15
    #@f
    .line 16
    goto :goto_0

    #@10
    .line 17
    :cond_1
    const-string v1, "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES"

    .line 18
    #@12
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v0

    #@16
    .line 23
    if-nez v0, :cond_2

    .line 24
    #@18
    .line 25
    iget-object p0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    .line 26
    #@1a
    .line 27
    const-string v0, "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES"

    .line 28
    #@1c
    .line 29
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v0

    #@20
    .line 33
    :cond_2
    if-eqz v0, :cond_3

    .line 34
    #@22
    .line 35
    return-object v0

    #@23
    .line 36
    :cond_3
    :goto_0
    sget-object p0, Lax/c1/c;->a:[Ljava/lang/String;

    .line 37
    #@25
    .line 38
    return-object p0
.end method

.method public static b(Landroid/view/inputmethod/EditorInfo;[Ljava/lang/String;)V
    .locals 2

    #@0
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    #@2
    .line 3
    const/16 v1, 0x19

    .line 4
    #@4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    #@6
    .line 7
    iput-object p1, p0, Landroid/view/inputmethod/EditorInfo;->contentMimeTypes:[Ljava/lang/String;

    .line 8
    #@8
    .line 9
    return-void

    #@9
    .line 10
    :cond_0
    iget-object v0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    .line 11
    #@b
    .line 12
    if-nez v0, :cond_1

    .line 13
    #@d
    .line 14
    new-instance v0, Landroid/os/Bundle;

    .line 15
    #@f
    .line 16
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 17
    .line 18
    #@12
    .line 19
    iput-object v0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    .line 20
    #@14
    .line 21
    :cond_1
    const-string v1, "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES"

    .line 22
    #@16
    .line 23
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    .line 24
    .line 25
    #@19
    .line 26
    iget-object p0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    .line 27
    #@1b
    .line 28
    const-string v0, "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES"

    .line 29
    #@1d
    .line 30
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    .line 31
    .line 32
    #@20
    .line 33
    return-void
.end method

.method public static c(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;II)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    new-instance v0, Landroid/os/Bundle;

    .line 6
    #@6
    .line 7
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    #@9
    .line 10
    iput-object v0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    .line 11
    #@b
    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    #@d
    .line 14
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 15
    #@f
    .line 16
    invoke-direct {v0, p1}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_1
    const/4 v0, 0x0

    #@14
    .line 21
    :goto_0
    iget-object p1, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    .line 22
    #@16
    .line 23
    const-string v1, "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT"

    .line 24
    #@18
    .line 25
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    #@1b
    .line 28
    iget-object p1, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    .line 29
    #@1d
    .line 30
    const-string v0, "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD"

    .line 31
    #@1f
    .line 32
    invoke-virtual {p1, v0, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 33
    .line 34
    #@22
    .line 35
    iget-object p0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    .line 36
    #@24
    .line 37
    const-string p1, "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END"

    .line 38
    #@26
    .line 39
    invoke-virtual {p0, p1, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 40
    .line 41
    #@29
    .line 42
    return-void
.end method
