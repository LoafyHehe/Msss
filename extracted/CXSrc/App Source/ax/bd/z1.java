# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 2 methods • 0 annotations • max 7 registers

.class public final Lax/bd/z1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final X:I

.field public final Y:Ljava/lang/Throwable;

.field public final Z:[B

.field public final n0:Ljava/lang/String;

.field public final o0:Ljava/util/Map;

.field public final q:Lax/bd/y1;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lax/bd/y1;ILjava/io/IOException;[BLjava/util/Map;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/z1;->q:Lax/bd/y1;

    .line 5
    #@5
    .line 6
    iput p3, p0, Lax/bd/z1;->X:I

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/z1;->Y:Ljava/lang/Throwable;

    .line 9
    #@9
    .line 10
    iput-object p5, p0, Lax/bd/z1;->Z:[B

    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/z1;->n0:Ljava/lang/String;

    .line 13
    #@d
    .line 14
    iput-object p6, p0, Lax/bd/z1;->o0:Ljava/util/Map;

    .line 15
    #@f
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    #@0
    .line 1
    iget-object v4, p0, Lax/bd/z1;->Z:[B

    .line 2
    #@2
    .line 3
    iget-object v5, p0, Lax/bd/z1;->o0:Ljava/util/Map;

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/bd/z1;->q:Lax/bd/y1;

    .line 6
    #@6
    .line 7
    iget-object v1, p0, Lax/bd/z1;->n0:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    iget v2, p0, Lax/bd/z1;->X:I

    .line 10
    #@a
    .line 11
    iget-object v3, p0, Lax/bd/z1;->Y:Ljava/lang/Throwable;

    .line 12
    #@c
    .line 13
    invoke-interface/range {v0 .. v5}, Lax/bd/y1;->b(Ljava/lang/String;ILjava/lang/Throwable;[BLjava/util/Map;)V

    .line 14
    .line 15
    #@f
    .line 16
    return-void
.end method
