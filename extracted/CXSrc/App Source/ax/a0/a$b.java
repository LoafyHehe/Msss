# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 3 annotations • max 3 registers

.class public final Lax/a0/a$b;
.super Lax/a0/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/a0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/a0/e<",
        "TK;>;"
    }
.end annotation


# instance fields
.field public final synthetic Z:Lax/a0/a;


# direct methods
.method public constructor <init>(Lax/a0/a;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/a0/a$b;->Z:Lax/a0/a;

    .line 2
    #@2
    .line 3
    iget p1, p1, Lax/a0/s;->Y:I

    .line 4
    #@4
    .line 5
    invoke-direct {p0, p1}, Lax/a0/e;-><init>(I)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TK;"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$b;->Z:Lax/a0/a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Lax/a0/s;->g(I)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    return-object p1
.end method

.method public final b(I)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$b;->Z:Lax/a0/a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Lax/a0/s;->i(I)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method
