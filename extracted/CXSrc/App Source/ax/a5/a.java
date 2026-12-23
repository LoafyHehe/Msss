# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/a5/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:B

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:Landroidx/profileinstaller/b;


# direct methods
.method public synthetic constructor <init>(Landroidx/profileinstaller/b;ILjava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/a5/a;->q:Landroidx/profileinstaller/b;

    #@5
    iput-byte p2, p0, Lax/a5/a;->X:B

    #@7
    iput-object p3, p0, Lax/a5/a;->Y:Ljava/lang/Object;

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/a5/a;->Y:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a5/a;->q:Landroidx/profileinstaller/b;

    .line 4
    #@4
    .line 5
    iget-object v1, v1, Landroidx/profileinstaller/b;->b:Landroidx/profileinstaller/c$c;

    .line 6
    #@6
    .line 7
    iget-byte v2, p0, Lax/a5/a;->X:B

    .line 8
    #@8
    .line 9
    invoke-interface {v1, v2, v0}, Landroidx/profileinstaller/c$c;->b(ILjava/lang/Object;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-void
.end method
