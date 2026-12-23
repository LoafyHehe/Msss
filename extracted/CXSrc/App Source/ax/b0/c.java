# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 1 methods • 1 annotations • max 5 registers

.class public final Lax/b0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 4

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 5
    #@5
    .line 6
    const/4 v1, 0x1

    #@6
    .line 7
    const/4 v2, 0x0

    #@7
    .line 8
    const/high16 v3, 0x3f400000    # 0.75f

    .line 9
    #@9
    .line 10
    invoke-direct {v0, v2, v3, v1}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    .line 11
    .line 12
    #@c
    .line 13
    iput-object v0, p0, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 14
    #@e
    .line 15
    return-void
.end method
