# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 8 registers

.class public final synthetic Lax/c3/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/m2/j;


# instance fields
.field public final synthetic X:Lax/c3/y;

.field public final synthetic Y:Lax/c3/b0;

.field public final synthetic Z:Ljava/io/IOException;

.field public final synthetic n0:Z

.field public final synthetic q:Lax/c3/l0$a;


# direct methods
.method public synthetic constructor <init>(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;Z)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/c3/g0;->q:Lax/c3/l0$a;

    #@5
    iput-object p2, p0, Lax/c3/g0;->X:Lax/c3/y;

    #@7
    iput-object p3, p0, Lax/c3/g0;->Y:Lax/c3/b0;

    #@9
    iput-object p4, p0, Lax/c3/g0;->Z:Ljava/io/IOException;

    #@b
    iput-boolean p5, p0, Lax/c3/g0;->n0:Z

    #@d
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 6

    #@0
    .line 1
    iget-boolean v4, p0, Lax/c3/g0;->n0:Z

    #@2
    move-object v5, p1

    #@3
    check-cast v5, Lax/c3/l0;

    #@5
    iget-object v0, p0, Lax/c3/g0;->q:Lax/c3/l0$a;

    #@7
    iget-object v1, p0, Lax/c3/g0;->X:Lax/c3/y;

    #@9
    iget-object v2, p0, Lax/c3/g0;->Y:Lax/c3/b0;

    #@b
    iget-object v3, p0, Lax/c3/g0;->Z:Ljava/io/IOException;

    #@d
    invoke-static/range {v0 .. v5}, Lax/c3/l0$a;->b(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;ZLax/c3/l0;)V

    #@10
    return-void
.end method
