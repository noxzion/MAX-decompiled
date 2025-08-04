package defpackage;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import one.me.calllist.ui.page.CallHistoryPageScreen;

/* loaded from: classes.dex */
public final class p61 extends lx3 {
    public final String A0;
    public List B0;

    public p61(rr3 rr3Var) {
        super(rr3Var, 1);
        this.A0 = p61.class.getName();
        this.B0 = hw4.a;
    }

    @Override // defpackage.lx3
    public final void E(sgc sgcVar, int i) {
        CallHistoryPageScreen callHistoryPageScreen;
        if (sgcVar.n()) {
            return;
        }
        int iOrdinal = ((h71) this.B0.get(i)).c.ordinal();
        if (iOrdinal == 0) {
            kk9 kk9Var = CallHistoryPageScreen.y0;
            g71 g71Var = g71.c;
            kk9Var.getClass();
            callHistoryPageScreen = new CallHistoryPageScreen(g71Var);
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            kk9 kk9Var2 = CallHistoryPageScreen.y0;
            g71 g71Var2 = g71.o;
            kk9Var2.getClass();
            callHistoryPageScreen = new CallHistoryPageScreen(g71Var2);
        }
        CallHistoryPageScreen callHistoryPageScreen2 = callHistoryPageScreen;
        callHistoryPageScreen2.setRetainViewMode(qr3.b);
        sgcVar.R(new vgc(callHistoryPageScreen2, null, null, null, false, -1));
    }

    @Override // defpackage.lx3, defpackage.f6c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void y(xgc xgcVar) {
        xgcVar.K0 = null;
        super.y(xgcVar);
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.B0.size();
    }
}
