# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 2 annotations • max 5 registers

.class public final Lax/a4/f$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/a4/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:I

.field public final b:J


# direct methods
.method private constructor <init>(IJ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput p1, p0, Lax/a4/f$b;->a:I

    .line 5
    #@5
    .line 6
    iput-wide p2, p0, Lax/a4/f$b;->b:J

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public synthetic constructor <init>(IJLax/a4/f$a;)V
    .locals 0

    #@0
    .line 9
    invoke-direct {p0, p1, p2, p3}, Lax/a4/f$b;-><init>(IJ)V

    #@3
    return-void
.end method
