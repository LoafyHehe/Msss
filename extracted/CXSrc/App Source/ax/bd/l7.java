# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 1 methods • 0 annotations • max 5 registers

.class public final Lax/bd/l7;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Z

.field public final c:J


# direct methods
.method public constructor <init>(Ljava/lang/String;JZ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/l7;->a:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-boolean p4, p0, Lax/bd/l7;->b:Z

    .line 7
    #@7
    .line 8
    iput-wide p2, p0, Lax/bd/l7;->c:J

    .line 9
    #@9
    .line 10
    return-void
.end method
