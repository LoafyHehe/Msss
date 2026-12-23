# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 1 annotations • max 6 registers

.class public final Lax/c1/g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c1/g$a;,
        Lax/c1/g$c;,
        Lax/c1/g$b;
    }
.end annotation


# instance fields
.field public final a:Lax/c1/g$c;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    #@5
    .line 6
    const/16 v1, 0x19

    .line 7
    #@7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    #@9
    .line 10
    new-instance v0, Lax/c1/g$a;

    .line 11
    #@b
    .line 12
    invoke-direct {v0, p1, p2, p3}, Lax/c1/g$a;-><init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V

    .line 13
    .line 14
    #@e
    .line 15
    iput-object v0, p0, Lax/c1/g;->a:Lax/c1/g$c;

    .line 16
    #@10
    .line 17
    return-void

    #@11
    .line 18
    :cond_0
    new-instance v0, Lax/c1/g$b;

    .line 19
    #@13
    .line 20
    invoke-direct {v0, p1, p2, p3}, Lax/c1/g$b;-><init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V

    .line 21
    .line 22
    #@16
    .line 23
    iput-object v0, p0, Lax/c1/g;->a:Lax/c1/g$c;

    .line 24
    #@18
    .line 25
    return-void
.end method

.method public constructor <init>(Lax/c1/g$a;)V
    .locals 0

    #@0
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    .line 27
    iput-object p1, p0, Lax/c1/g;->a:Lax/c1/g$c;

    #@5
    return-void
.end method
