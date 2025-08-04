package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class kc2 {
    public final long a;
    public final hcd b = icd.b(0, 0, 0, 7);
    public final ContextScope c;

    public kc2(long j, tt0 tt0Var, pae paeVar) {
        this.a = j;
        this.c = n1g.a(((n3a) paeVar).a());
        tt0Var.d(this);
    }

    public final void a(ic2 ic2Var) {
        xs7.E(this.c, null, null, new jc2(this, ic2Var, null), 3);
    }

    @a1e
    public final void onEvent(bk4 bk4Var) {
        a(new dc2(bk4Var.X, bk4Var.o));
    }

    @a1e
    public final void onEvent(dk4 dk4Var) {
        a(new ec2(dk4Var.o));
    }

    @a1e
    public final void onEvent(ove oveVar) {
        if (oveVar.b != this.a) {
            return;
        }
        a(new gc2(oveVar.c));
    }

    @a1e
    public final void onEvent(gv6 gv6Var) {
        if (gv6Var.b != this.a || gv6Var.Y) {
            return;
        }
        a(new cc2(gv6Var.c));
    }

    @a1e
    public final void onEvent(yga ygaVar) {
        if (ygaVar.b != this.a) {
            return;
        }
        a(new cc2(ygaVar.o));
    }

    @a1e
    public final void onEvent(l89 l89Var) {
        if (l89Var.b != this.a) {
            return;
        }
        a(new fc2(l89Var.X));
    }
}
