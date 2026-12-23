# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 4 registers

.class public final Lax/bd/s3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Lax/bd/e4;

.field public final synthetic q:Lax/bd/h0;


# direct methods
.method public constructor <init>(Lax/bd/e4;Lax/bd/h0;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/s3;->q:Lax/bd/h0;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/s3;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p1, p0, Lax/bd/s3;->Y:Lax/bd/e4;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/s3;->Y:Lax/bd/e4;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v1, p0, Lax/bd/s3;->q:Lax/bd/h0;

    .line 9
    #@9
    .line 10
    iget-object v2, p0, Lax/bd/s3;->X:Ljava/lang/String;

    .line 11
    #@b
    .line 12
    invoke-virtual {v0, v1, v2}, Lax/bd/b9;->h(Lax/bd/h0;Ljava/lang/String;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-void
.end method
