# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 2 annotations • max 4 registers

.class final Lax/c3/a1$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/a1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:Lax/j2/s;

.field public final b:Lax/v2/l$b;


# direct methods
.method private constructor <init>(Lax/j2/s;Lax/v2/l$b;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/a1$c;->a:Lax/j2/s;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/c3/a1$c;->b:Lax/v2/l$b;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public synthetic constructor <init>(Lax/j2/s;Lax/v2/l$b;Lax/c3/a1$a;)V
    .locals 0

    #@0
    .line 9
    invoke-direct {p0, p1, p2}, Lax/c3/a1$c;-><init>(Lax/j2/s;Lax/v2/l$b;)V

    #@3
    return-void
.end method
