# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 1 methods • 2 annotations • max 3 registers

.class final Lax/c3/l0$a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/l0$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Landroid/os/Handler;

.field public b:Lax/c3/l0;


# direct methods
.method public constructor <init>(Landroid/os/Handler;Lax/c3/l0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/l0$a$a;->a:Landroid/os/Handler;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/c3/l0$a$a;->b:Lax/c3/l0;

    .line 7
    #@7
    .line 8
    return-void
.end method
