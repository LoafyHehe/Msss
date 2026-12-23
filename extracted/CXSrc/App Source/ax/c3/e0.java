# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/c3/e0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/m2/j;


# instance fields
.field public final synthetic X:Lax/c3/y;

.field public final synthetic Y:Lax/c3/b0;

.field public final synthetic Z:I

.field public final synthetic q:Lax/c3/l0$a;


# direct methods
.method public synthetic constructor <init>(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;I)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/c3/e0;->q:Lax/c3/l0$a;

    #@5
    iput-object p2, p0, Lax/c3/e0;->X:Lax/c3/y;

    #@7
    iput-object p3, p0, Lax/c3/e0;->Y:Lax/c3/b0;

    #@9
    iput p4, p0, Lax/c3/e0;->Z:I

    #@b
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    #@0
    .line 1
    iget v0, p0, Lax/c3/e0;->Z:I

    #@2
    check-cast p1, Lax/c3/l0;

    #@4
    iget-object v1, p0, Lax/c3/e0;->q:Lax/c3/l0$a;

    #@6
    iget-object v2, p0, Lax/c3/e0;->X:Lax/c3/y;

    #@8
    iget-object v3, p0, Lax/c3/e0;->Y:Lax/c3/b0;

    #@a
    invoke-static {v1, v2, v3, v0, p1}, Lax/c3/l0$a;->c(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;ILax/c3/l0;)V

    #@d
    return-void
.end method
