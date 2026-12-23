# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/m5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:J

.field public final synthetic Y:Z

.field public final synthetic Z:Lax/bd/z5;

.field public final synthetic q:Lax/bd/l4;


# direct methods
.method public constructor <init>(Lax/bd/z5;Lax/bd/l4;JZ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/m5;->q:Lax/bd/l4;

    .line 5
    #@5
    .line 6
    iput-wide p3, p0, Lax/bd/m5;->X:J

    .line 7
    #@7
    .line 8
    iput-boolean p5, p0, Lax/bd/m5;->Y:Z

    .line 9
    #@9
    .line 10
    iput-object p1, p0, Lax/bd/m5;->Z:Lax/bd/z5;

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/m5;->Z:Lax/bd/z5;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/m5;->q:Lax/bd/l4;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0, v1}, Lax/bd/z5;->m(Lax/bd/l4;)V

    .line 6
    .line 7
    #@7
    .line 8
    iget-boolean v2, p0, Lax/bd/m5;->Y:Z

    .line 9
    #@9
    .line 10
    iget-wide v3, p0, Lax/bd/m5;->X:J

    .line 11
    #@b
    .line 12
    invoke-virtual {v0, v1, v3, v4, v2}, Lax/bd/z5;->x(Lax/bd/l4;JZ)V

    .line 13
    .line 14
    #@e
    .line 15
    return-void
.end method
