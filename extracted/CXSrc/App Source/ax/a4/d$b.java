# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 2 annotations • max 7 registers

.class public final Lax/a4/d$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/a4/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:I

.field public final b:J

.field public final c:J


# direct methods
.method private constructor <init>(IJJ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput p1, p0, Lax/a4/d$b;->a:I

    .line 5
    #@5
    .line 6
    iput-wide p2, p0, Lax/a4/d$b;->b:J

    .line 7
    #@7
    .line 8
    iput-wide p4, p0, Lax/a4/d$b;->c:J

    .line 9
    #@9
    .line 10
    return-void
.end method

.method public synthetic constructor <init>(IJJLax/a4/d$a;)V
    .locals 0

    #@0
    .line 11
    invoke-direct/range {p0 .. p5}, Lax/a4/d$b;-><init>(IJJ)V

    #@3
    return-void
.end method
