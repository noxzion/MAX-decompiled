package defpackage;

/* loaded from: classes.dex */
public final class ww2 extends t37 implements vw2 {
    public final yw2 b;

    public ww2(yw2 yw2Var) {
        this.b = yw2Var;
    }

    @Override // defpackage.vw2
    public final boolean a(Throwable th) {
        i47 i47Var = this.a;
        if (i47Var == null) {
            i47Var = null;
        }
        return i47Var.childCancelled(th);
    }

    @Override // defpackage.t37
    public final boolean c() {
        return true;
    }

    @Override // defpackage.t37
    public final void d(Throwable th) {
        i47 i47Var = this.a;
        if (i47Var == null) {
            i47Var = null;
        }
        this.b.parentCancelled(i47Var);
    }

    @Override // defpackage.vw2
    public final g37 getParent() {
        i47 i47Var = this.a;
        if (i47Var != null) {
            return i47Var;
        }
        return null;
    }
}
