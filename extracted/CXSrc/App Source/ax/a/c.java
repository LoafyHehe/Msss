# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 5 registers

.class public final Lax/a/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ljava/lang/String; = "_COROUTINE"


# direct methods
.method public static final synthetic a(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/lang/StackTraceElement;
    .locals 0

    #@0
    .line 1
    invoke-static {p0, p1}, Lax/a/c;->b(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/lang/StackTraceElement;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    return-object p0
.end method

.method private static final b(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/lang/StackTraceElement;
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    const/4 v0, 0x0

    #@5
    .line 6
    aget-object p0, p0, v0

    .line 7
    #@7
    .line 8
    new-instance v0, Ljava/lang/StackTraceElement;

    .line 9
    #@9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    #@b
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    #@e
    .line 15
    sget-object v2, Lax/a/c;->a:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    #@13
    .line 20
    const/16 v2, 0x2e

    .line 21
    #@15
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    #@18
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    #@1b
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object p1

    #@1f
    .line 32
    invoke-virtual {p0}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v1

    #@23
    .line 36
    invoke-virtual {p0}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 37
    .line 38
    #@26
    .line 39
    move-result p0

    #@27
    .line 40
    const-string v2, "_"

    .line 41
    #@29
    .line 42
    invoke-direct {v0, p1, v2, v1, p0}, Ljava/lang/StackTraceElement;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 43
    .line 44
    #@2c
    .line 45
    return-object v0
.end method
