package defpackage;

import android.app.Application;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class qf0 {
    public final Application a;
    public final ContextScope c;
    public final hcd b = icd.b(0, 0, 0, 7);
    public final pna d = new pna(qna.f);
    public final pna e = new pna(qna.k);
    public final hf0 f = new hf0(0, this);

    public qf0(Application application, tt0 tt0Var, pae paeVar) {
        this.a = application;
        this.c = n1g.a(((n3a) paeVar).c().getImmediate());
        tt0Var.d(this);
    }

    @a1e
    public final void onEvent(to7 to7Var) {
        xs7.E(this.c, null, null, new if0(this, null), 3);
    }

    @a1e
    public final void onEvent(epa epaVar) {
        xs7.E(this.c, null, null, new jf0(this, null), 3);
    }

    @a1e
    public final void onEvent(lp3 lp3Var) {
        xs7.E(this.c, null, null, new kf0(this, null), 3);
    }

    @a1e
    public final void onEvent(fve fveVar) {
        xs7.E(this.c, null, null, new lf0(this, null), 3);
    }
}
