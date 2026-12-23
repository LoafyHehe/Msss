# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 1 methods • 0 annotations • max 5 registers

.class public final Lax/bd/n1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lax/jc/a;

.field public final b:Ljava/lang/String;

.field public final c:J


# direct methods
.method public constructor <init>(Lax/jc/a;Ljava/lang/String;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/n1;->a:Lax/jc/a;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/n1;->b:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-wide p3, p0, Lax/bd/n1;->c:J

    .line 9
    #@9
    .line 10
    return-void
.end method
