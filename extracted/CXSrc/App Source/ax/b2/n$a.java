# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 3 annotations • max 2 registers

.class public final Lax/b2/n$a;
.super Lax/xp/k;
.source "SourceFile"

# interfaces
.implements Lax/wp/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lax/b2/n;-><init>(Landroidx/savedstate/a;Lax/b2/s;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/xp/k;",
        "Lax/wp/a<",
        "Lax/b2/o;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic q:Lax/b2/s;


# direct methods
.method public constructor <init>(Lax/b2/s;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/b2/n$a;->q:Lax/b2/s;

    .line 2
    #@2
    .line 3
    const/4 p1, 0x0

    #@3
    .line 4
    invoke-direct {p0, p1}, Lax/xp/k;-><init>(I)V

    .line 5
    .line 6
    #@6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/b2/n$a;->q:Lax/b2/s;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Landroidx/lifecycle/n;->c(Lax/b2/s;)Lax/b2/o;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    return-object v0
.end method
