# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 1 methods • 0 annotations • max 4 registers

.class public final Lax/a5/l;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:[B

.field public final c:Z


# direct methods
.method public constructor <init>(I[BZ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput p1, p0, Lax/a5/l;->a:I

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/a5/l;->b:[B

    .line 7
    #@7
    .line 8
    iput-boolean p3, p0, Lax/a5/l;->c:Z

    .line 9
    #@9
    .line 10
    return-void
.end method
