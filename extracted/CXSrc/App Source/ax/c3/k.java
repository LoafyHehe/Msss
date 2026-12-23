# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 3 methods • 0 annotations • max 4 registers

.class public final Lax/c3/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/j;


# direct methods
.method public constructor <init>()V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;Ljava/util/List;)Lax/c3/c1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lax/c3/c1;",
            ">;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;>;)",
            "Lax/c3/c1;"
        }
    .end annotation

    #@0
    .line 1
    new-instance v0, Lax/c3/i;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p1, p2}, Lax/c3/i;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-object v0
.end method

.method public empty()Lax/c3/c1;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lax/c3/i;

    .line 2
    #@2
    .line 3
    invoke-static {}, Lax/nf/x;->z()Lax/nf/x;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    invoke-static {}, Lax/nf/x;->z()Lax/nf/x;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v2

    #@a
    .line 11
    invoke-direct {v0, v1, v2}, Lax/c3/i;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-object v0
.end method
