# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 2 annotations • max 3 registers

.class public final Lax/c0/a$h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "h"
.end annotation


# static fields
.field public static final c:Lax/c0/a$h;


# instance fields
.field public volatile a:Ljava/lang/Thread;

.field public volatile b:Lax/c0/a$h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/c0/a$h;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/c0/a$h;->c:Lax/c0/a$h;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    sget-object v0, Lax/c0/a;->o0:Lax/c0/a$a;

    .line 5
    #@5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    invoke-virtual {v0, p0, v1}, Lax/c0/a$a;->e(Lax/c0/a$h;Ljava/lang/Thread;)V

    .line 11
    .line 12
    #@c
    .line 13
    return-void
.end method
