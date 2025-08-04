package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class mj7 extends vb9 {
    public final l2g n;
    public nc7 o;
    public nj7 p;
    public final int l = 0;
    public final Bundle m = null;
    public l2g q = null;

    public mj7(l2g l2gVar) {
        this.n = l2gVar;
        if (l2gVar.b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        l2gVar.b = this;
        l2gVar.a = 0;
    }

    @Override // defpackage.yh7
    public final void g() {
        l2g l2gVar = this.n;
        l2gVar.c = true;
        l2gVar.e = false;
        l2gVar.d = false;
        l2gVar.j.drainPermits();
        l2gVar.a();
        l2gVar.h = new ww(l2gVar);
        l2gVar.b();
    }

    @Override // defpackage.yh7
    public final void h() {
        this.n.c = false;
    }

    @Override // defpackage.yh7
    public final void j(cw9 cw9Var) {
        super.j(cw9Var);
        this.o = null;
        this.p = null;
    }

    @Override // defpackage.yh7
    public final void k(Object obj) {
        super.k(obj);
        l2g l2gVar = this.q;
        if (l2gVar != null) {
            l2gVar.e = true;
            l2gVar.c = false;
            l2gVar.d = false;
            l2gVar.f = false;
            this.q = null;
        }
    }

    public final void l() {
        nc7 nc7Var = this.o;
        nj7 nj7Var = this.p;
        if (nc7Var == null || nj7Var == null) {
            return;
        }
        super.j(nj7Var);
        e(nc7Var, nj7Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #");
        sb.append(this.l);
        sb.append(" : ");
        xy6.e(sb, this.n);
        sb.append("}}");
        return sb.toString();
    }
}
