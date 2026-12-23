# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 1 annotations • max 5 registers

.class public final Lax/a4/f;
.super Lax/a4/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/a4/f$c;,
        Lax/a4/f$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lax/a4/f$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lax/a4/f$c;",
            ">;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Lax/a4/b;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    iput-object p1, p0, Lax/a4/f;->a:Ljava/util/List;

    .line 9
    #@9
    .line 10
    return-void
.end method

.method public static d(Lax/m2/a0;)Lax/a4/f;
    .locals 4

    #@0
    .line 1
    invoke-virtual {p0}, Lax/m2/a0;->M()I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    #@6
    .line 7
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    #@9
    .line 10
    const/4 v2, 0x0

    #@a
    .line 11
    :goto_0
    if-ge v2, v0, :cond_0

    .line 12
    #@c
    .line 13
    invoke-static {p0}, Lax/a4/f$c;->a(Lax/m2/a0;)Lax/a4/f$c;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v3

    #@10
    .line 17
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    #@13
    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :cond_0
    new-instance p0, Lax/a4/f;

    .line 24
    #@18
    .line 25
    invoke-direct {p0, v1}, Lax/a4/f;-><init>(Ljava/util/List;)V

    .line 26
    .line 27
    #@1b
    .line 28
    return-object p0
.end method
