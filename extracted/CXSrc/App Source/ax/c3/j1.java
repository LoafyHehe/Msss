# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 5 registers

.class public final Lax/c3/j1;
.super Lax/c3/w;
.source "SourceFile"


# instance fields
.field private final f:Lax/j2/v;


# direct methods
.method public constructor <init>(Lax/j2/i0;Lax/j2/v;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/c3/w;-><init>(Lax/j2/i0;)V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/c3/j1;->f:Lax/j2/v;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public o(ILax/j2/i0$c;J)Lax/j2/i0$c;
    .locals 0

    #@0
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lax/c3/w;->o(ILax/j2/i0$c;J)Lax/j2/i0$c;

    .line 2
    .line 3
    #@3
    .line 4
    iget-object p1, p0, Lax/c3/j1;->f:Lax/j2/v;

    .line 5
    #@5
    .line 6
    iput-object p1, p2, Lax/j2/i0$c;->c:Lax/j2/v;

    .line 7
    #@7
    .line 8
    iget-object p1, p1, Lax/j2/v;->b:Lax/j2/v$h;

    .line 9
    #@9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    #@b
    .line 12
    iget-object p1, p1, Lax/j2/v$h;->h:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :cond_0
    const/4 p1, 0x0

    #@f
    .line 16
    :goto_0
    iput-object p1, p2, Lax/j2/i0$c;->b:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    return-object p2
.end method
