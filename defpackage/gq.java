package defpackage;

import android.view.View;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class gq extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(dq dqVar) {
        int i;
        int iOrdinal = dqVar.a.ordinal();
        if (iOrdinal == 0) {
            i = ky9.i;
        } else if (iOrdinal == 1) {
            i = ky9.e;
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = ky9.b;
        }
        View view = this.a;
        eq eqVar = (eq) view;
        eqVar.setTitle(d8.u(eqVar.getContext(), i));
        eq eqVar2 = (eq) view;
        Boolean bool = dqVar.b;
        eqVar2.setSelected(bool != null ? bool.booleanValue() : false);
    }
}
