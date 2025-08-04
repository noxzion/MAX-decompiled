package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class q65 {
    public final tt0 a;
    public final hcd b = icd.b(0, 0, 0, 7);
    public final ContextScope c;
    public final Long d;

    public q65(pae paeVar, tt0 tt0Var, long j, s62 s62Var, t97 t97Var) {
        int i;
        t0c t0cVarM;
        this.a = tt0Var;
        this.c = n1g.a(((n3a) paeVar).c());
        tt0Var.d(this);
        int iOrdinal = s62Var.ordinal();
        if (iOrdinal == 0) {
            i = 1;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = 2;
        }
        bv2 bv2Var = (bv2) t97Var.getValue();
        bv2Var.getClass();
        int iT = hr1.t(i);
        if (iT == 0) {
            t0cVarM = ((aw2) bv2Var).m(j);
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            t0cVarM = ((aw2) bv2Var).n(j);
        }
        i22 i22Var = (i22) t0cVarM.a.getValue();
        this.d = i22Var != null ? Long.valueOf(i22Var.a) : null;
    }

    @a1e
    public final void onEvent(w8c w8cVar) {
        Long l = this.d;
        if (l == null) {
            return;
        }
        if (w8cVar.b != l.longValue()) {
            return;
        }
        xs7.E(this.c, null, null, new p65(this, null), 3);
    }
}
