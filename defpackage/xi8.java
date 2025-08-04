package defpackage;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class xi8 {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public xi8(tt0 tt0Var, pae paeVar) {
        this.b = n1g.a(((n3a) paeVar).a());
        tt0Var.d(this);
    }

    @a1e
    public final void onChatMembersUpdateEvent(vh2 vh2Var) {
        si8 pi8Var;
        int iT = hr1.t(vh2Var.X);
        List list = vh2Var.b;
        ch2 ch2Var = vh2Var.c;
        long j = vh2Var.o;
        if (iT == 0) {
            pi8Var = new pi8(j, ch2Var, list);
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            pi8Var = new ri8(j, ch2Var, list);
        }
        xs7.E(this.b, null, null, new ui8(this, pi8Var, null), 3);
    }

    @a1e
    public final void onEvent(lp3 lp3Var) {
        xs7.E(this.b, null, null, new vi8(this, lp3Var, null), 3);
    }
}
