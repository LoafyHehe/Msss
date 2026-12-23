# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 13 registers

.class public final Lax/bd/r8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/y1;


# instance fields
.field public final synthetic X:Ljava/util/ArrayList;

.field public final synthetic Y:Lax/bd/b9;

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/b9;Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/r8;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/r8;->X:Ljava/util/ArrayList;

    .line 7
    #@7
    .line 8
    iput-object p1, p0, Lax/bd/r8;->Y:Lax/bd/b9;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/String;ILjava/lang/Throwable;[BLjava/util/Map;)V
    .locals 7

    #@0
    .line 1
    iget-object v5, p0, Lax/bd/r8;->q:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    iget-object v6, p0, Lax/bd/r8;->X:Ljava/util/ArrayList;

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/bd/r8;->Y:Lax/bd/b9;

    .line 6
    #@6
    .line 7
    const/4 v1, 0x1

    #@7
    .line 8
    move v2, p2

    #@8
    .line 9
    move-object v3, p3

    #@9
    .line 10
    move-object v4, p4

    #@a
    .line 11
    invoke-virtual/range {v0 .. v6}, Lax/bd/b9;->x(ZILjava/lang/Throwable;[BLjava/lang/String;Ljava/util/List;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method
