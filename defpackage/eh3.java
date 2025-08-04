package defpackage;

import android.view.View;
import one.me.calllist.ui.page.CallHistoryPageScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class eh3 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ fh3 b;

    public /* synthetic */ eh3(fh3 fh3Var, int i) {
        this.a = i;
        this.b = fh3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fh3 fh3Var = this.b;
        switch (this.a) {
            case 0:
                mod modVar = fh3Var.T0;
                if (modVar != null) {
                    long j = fh3Var.V0;
                    kk9 kk9Var = CallHistoryPageScreen.y0;
                    CallHistoryPageScreen callHistoryPageScreen = (CallHistoryPageScreen) modVar.b;
                    if (!((c71) callHistoryPageScreen.n0().w0.getValue()).a) {
                        wg6 wg6VarQ = callHistoryPageScreen.o0().q(j);
                        if (wg6VarQ != null) {
                            if (!(wg6VarQ instanceof ug6)) {
                                if (!((Boolean) callHistoryPageScreen.n0().Y.getValue()).booleanValue()) {
                                    hge hgeVar = new hge(j1a.p);
                                    hba hbaVar = new hba(callHistoryPageScreen);
                                    hbaVar.h(hgeVar);
                                    hbaVar.j();
                                    break;
                                } else if (!(wg6VarQ instanceof sg6)) {
                                    if (wg6VarQ instanceof tg6) {
                                        tg6 tg6Var = (tg6) wg6VarQ;
                                        j61.c.Z1(Long.valueOf(tg6Var.b), tg6Var.a, tg6Var.c);
                                        break;
                                    }
                                } else {
                                    sg6 sg6Var = (sg6) wg6VarQ;
                                    j61.c.a2(sg6Var.b, ((Number) o23.V(sg6Var.d)).longValue());
                                    break;
                                }
                            } else {
                                ug6 ug6Var = (ug6) wg6VarQ;
                                j61.c.a2(ug6Var.b, ((Number) o23.V(ug6Var.c)).longValue());
                                break;
                            }
                        }
                    } else {
                        wg6 wg6VarQ2 = callHistoryPageScreen.o0().q(j);
                        if (wg6VarQ2 != null) {
                            callHistoryPageScreen.n0().q(j, wg6VarQ2);
                            break;
                        }
                    }
                }
                break;
            case 1:
                mod modVar2 = fh3Var.T0;
                if (modVar2 != null) {
                    modVar2.O(fh3Var.V0, false);
                    break;
                }
                break;
            default:
                mod modVar3 = fh3Var.T0;
                if (modVar3 != null) {
                    modVar3.O(fh3Var.V0, true);
                    break;
                }
                break;
        }
    }
}
