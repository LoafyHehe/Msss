# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 8 registers

.class public final synthetic Lax/bd/c6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:I

.field public final synthetic Y:Ljava/lang/Exception;

.field public final synthetic Z:[B

.field public final synthetic n0:Ljava/util/Map;

.field public final synthetic q:Lax/bd/d6;


# direct methods
.method public synthetic constructor <init>(Lax/bd/d6;ILjava/lang/Exception;[BLjava/util/Map;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/c6;->q:Lax/bd/d6;

    .line 5
    #@5
    .line 6
    iput p2, p0, Lax/bd/c6;->X:I

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/bd/c6;->Y:Ljava/lang/Exception;

    .line 9
    #@9
    .line 10
    iput-object p4, p0, Lax/bd/c6;->Z:[B

    .line 11
    #@b
    .line 12
    iput-object p5, p0, Lax/bd/c6;->n0:Ljava/util/Map;

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public final synthetic run()V
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/c6;->q:Lax/bd/d6;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/d6;->Y:Lax/bd/b6;

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/bd/d6;->Z:Ljava/lang/String;

    .line 6
    #@6
    .line 7
    iget v3, p0, Lax/bd/c6;->X:I

    .line 8
    #@8
    .line 9
    iget-object v4, p0, Lax/bd/c6;->Y:Ljava/lang/Exception;

    .line 10
    #@a
    .line 11
    iget-object v5, p0, Lax/bd/c6;->Z:[B

    .line 12
    #@c
    .line 13
    iget-object v6, p0, Lax/bd/c6;->n0:Ljava/util/Map;

    .line 14
    #@e
    .line 15
    invoke-interface/range {v1 .. v6}, Lax/bd/b6;->b(Ljava/lang/String;ILjava/lang/Throwable;[BLjava/util/Map;)V

    .line 16
    .line 17
    #@11
    .line 18
    return-void
.end method
