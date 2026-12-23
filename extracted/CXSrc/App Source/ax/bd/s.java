# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 1 methods • 0 annotations • max 7 registers

.class public final Lax/bd/s;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:J

.field public final b:J

.field public final c:Z

.field public final d:Lax/xc/k5;


# direct methods
.method public constructor <init>(JJZLax/xc/k5;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-wide p1, p0, Lax/bd/s;->a:J

    .line 5
    #@5
    .line 6
    iput-wide p3, p0, Lax/bd/s;->b:J

    .line 7
    #@7
    .line 8
    iput-boolean p5, p0, Lax/bd/s;->c:Z

    .line 9
    #@9
    .line 10
    iput-object p6, p0, Lax/bd/s;->d:Lax/xc/k5;

    .line 11
    #@b
    .line 12
    return-void
.end method
