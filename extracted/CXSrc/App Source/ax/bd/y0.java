# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 2 registers

.class public final synthetic Lax/bd/y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final synthetic q:Lax/bd/y0;


# direct methods
.method public static synthetic constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/y0;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/y0;->q:Lax/bd/y0;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/xc/r7;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method
