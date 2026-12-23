# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 2 methods • 0 annotations • max 13 registers

.class public final Lax/bd/j6;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:J

.field public d:Z

.field public final e:Z

.field public final f:J


# direct methods
.method public constructor <init>(JLjava/lang/String;Ljava/lang/String;)V
    .locals 8

    #@0
    const/4 v7, 0x0

    #@1
    const-wide/16 v5, 0x0

    #@3
    move-object v0, p0

    #@4
    move-wide v2, p1

    #@5
    move-object v1, p3

    #@6
    move-object v4, p4

    #@7
    .line 18
    invoke-direct/range {v0 .. v7}, Lax/bd/j6;-><init>(Ljava/lang/String;JLjava/lang/String;JZ)V

    #@a
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;JLjava/lang/String;JZ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/j6;->a:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p4, p0, Lax/bd/j6;->b:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-wide p2, p0, Lax/bd/j6;->c:J

    .line 9
    #@9
    .line 10
    const/4 p1, 0x0

    #@a
    .line 11
    iput-boolean p1, p0, Lax/bd/j6;->d:Z

    .line 12
    #@c
    .line 13
    iput-boolean p7, p0, Lax/bd/j6;->e:Z

    .line 14
    #@e
    .line 15
    iput-wide p5, p0, Lax/bd/j6;->f:J

    .line 16
    #@10
    .line 17
    return-void
.end method
