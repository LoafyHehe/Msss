# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 6 methods • 0 annotations • max 5 registers

.class public Lax/b2/h;
.super Landroid/app/Service;
.source "SourceFile"

# interfaces
.implements Lax/b2/f;


# instance fields
.field public final q:Landroidx/lifecycle/p;


# direct methods
.method public constructor <init>()V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Landroidx/lifecycle/p;

    .line 5
    #@5
    .line 6
    invoke-direct {v0, p0}, Landroidx/lifecycle/p;-><init>(Lax/b2/h;)V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/b2/h;->q:Landroidx/lifecycle/p;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final getLifecycle()Landroidx/lifecycle/e;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/b2/h;->q:Landroidx/lifecycle/p;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Landroidx/lifecycle/p;->a:Landroidx/lifecycle/h;

    .line 4
    #@4
    .line 5
    return-object v0
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    iget-object p1, p0, Lax/b2/h;->q:Landroidx/lifecycle/p;

    .line 5
    #@5
    .line 6
    sget-object v0, Landroidx/lifecycle/e$a;->ON_START:Landroidx/lifecycle/e$a;

    .line 7
    #@7
    .line 8
    invoke-virtual {p1, v0}, Landroidx/lifecycle/p;->a(Landroidx/lifecycle/e$a;)V

    .line 9
    .line 10
    #@a
    .line 11
    const/4 p1, 0x0

    #@b
    .line 12
    return-object p1
.end method

.method public onCreate()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/b2/h;->q:Landroidx/lifecycle/p;

    .line 2
    #@2
    .line 3
    sget-object v1, Landroidx/lifecycle/e$a;->ON_CREATE:Landroidx/lifecycle/e$a;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/p;->a(Landroidx/lifecycle/e$a;)V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public onDestroy()V
    .locals 2

    #@0
    .line 1
    sget-object v0, Landroidx/lifecycle/e$a;->ON_STOP:Landroidx/lifecycle/e$a;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/b2/h;->q:Landroidx/lifecycle/p;

    .line 4
    #@4
    .line 5
    invoke-virtual {v1, v0}, Landroidx/lifecycle/p;->a(Landroidx/lifecycle/e$a;)V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v0, Landroidx/lifecycle/e$a;->ON_DESTROY:Landroidx/lifecycle/e$a;

    .line 9
    #@9
    .line 10
    invoke-virtual {v1, v0}, Landroidx/lifecycle/p;->a(Landroidx/lifecycle/e$a;)V

    .line 11
    .line 12
    #@c
    .line 13
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 14
    .line 15
    #@f
    .line 16
    return-void
.end method

.method public final onStart(Landroid/content/Intent;I)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/b2/h;->q:Landroidx/lifecycle/p;

    .line 2
    #@2
    .line 3
    sget-object v1, Landroidx/lifecycle/e$a;->ON_START:Landroidx/lifecycle/e$a;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/p;->a(Landroidx/lifecycle/e$a;)V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-super {p0, p1, p2}, Landroid/app/Service;->onStart(Landroid/content/Intent;I)V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method
