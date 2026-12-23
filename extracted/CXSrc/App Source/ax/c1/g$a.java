# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 7 methods • 2 annotations • max 5 registers

.class public final Lax/c1/g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c1/g$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c1/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/view/inputmethod/InputContentInfo;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Landroid/view/inputmethod/InputContentInfo;

    .line 5
    #@5
    .line 6
    invoke-direct {v0, p1, p2, p3}, Landroid/view/inputmethod/InputContentInfo;-><init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/c1/g$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 10
    #@a
    .line 11
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    .line 13
    check-cast p1, Landroid/view/inputmethod/InputContentInfo;

    #@5
    iput-object p1, p0, Lax/c1/g$a;->a:Landroid/view/inputmethod/InputContentInfo;

    #@7
    return-void
.end method


# virtual methods
.method public final a()Landroid/net/Uri;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c1/g$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Landroid/view/inputmethod/InputContentInfo;->getContentUri()Landroid/net/Uri;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    return-object v0
.end method

.method public final b()V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c1/g$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Landroid/view/inputmethod/InputContentInfo;->requestPermission()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public final c()Landroid/content/ClipDescription;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c1/g$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Landroid/view/inputmethod/InputContentInfo;->getDescription()Landroid/content/ClipDescription;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    return-object v0
.end method

.method public final d()Landroid/net/Uri;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c1/g$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Landroid/view/inputmethod/InputContentInfo;->getLinkUri()Landroid/net/Uri;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    return-object v0
.end method

.method public final e()Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c1/g$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 2
    #@2
    .line 3
    return-object v0
.end method
