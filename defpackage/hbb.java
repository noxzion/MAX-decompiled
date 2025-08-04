package defpackage;

import android.view.ViewGroup;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import one.me.profile.screens.invite.ProfileInviteScreen;

/* loaded from: classes2.dex */
public final class hbb extends jgd {
    public final gbb X;

    public hbb(ExecutorService executorService, gbb gbbVar) {
        super(executorService);
        this.X = gbbVar;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void r(ifb ifbVar, int i) {
        b7c b7cVar;
        ncb ncbVar = (ncb) ((pg7) C(i));
        ifbVar.A(ncbVar);
        if (ncbVar instanceof jcb) {
            b7cVar = ifbVar instanceof r07 ? (r07) ifbVar : null;
            if (b7cVar != null) {
                a24.Z(b7cVar.a, 300L, new q6(13, new nya(this, 6, ncbVar)));
                return;
            }
            return;
        }
        if (ncbVar instanceof ccb) {
            boolean z = ifbVar instanceof da2;
            da2 da2Var = z ? (da2) ifbVar : null;
            if (da2Var != null) {
                final int i2 = 0;
                a24.Z(da2Var.a, 300L, new q6(4, new s16(this) { // from class: fbb
                    public final /* synthetic */ hbb b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i2) {
                            case 0:
                                ubb ubbVarL0 = ((ProfileInviteScreen) this.b.X).l0();
                                String strS = ubbVarL0.s();
                                if (strS != null) {
                                    wab wabVar = new wab(strS);
                                    l05 l05Var = ubbVarL0.G0;
                                    taf.o(l05Var, wabVar);
                                    if (hhd.y()) {
                                        i22 i22VarR = ubbVarL0.r();
                                        l05Var.b.g(new zab(phc.s, new hge((i22VarR == null || !i22VarR.G()) ? l8a.Q0 : l8a.O0)));
                                    }
                                }
                                break;
                            default:
                                ubb ubbVarL02 = ((ProfileInviteScreen) this.b.X).l0();
                                ubbVarL02.getClass();
                                taf.o(ubbVarL02.G0, new yab(Collections.singletonList(new pq3(j8a.K, new hge(l8a.T0), Integer.valueOf(j9a.J), Integer.valueOf(phc.N1), Integer.valueOf(j9a.F)))));
                                break;
                        }
                        return jue.a;
                    }
                }));
            }
            b7cVar = z ? (da2) ifbVar : null;
            if (b7cVar != null) {
                final int i3 = 1;
                ((z92) b7cVar.a).setOnMoreActionsClickListener(new s16(this) { // from class: fbb
                    public final /* synthetic */ hbb b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i3) {
                            case 0:
                                ubb ubbVarL0 = ((ProfileInviteScreen) this.b.X).l0();
                                String strS = ubbVarL0.s();
                                if (strS != null) {
                                    wab wabVar = new wab(strS);
                                    l05 l05Var = ubbVarL0.G0;
                                    taf.o(l05Var, wabVar);
                                    if (hhd.y()) {
                                        i22 i22VarR = ubbVarL0.r();
                                        l05Var.b.g(new zab(phc.s, new hge((i22VarR == null || !i22VarR.G()) ? l8a.Q0 : l8a.O0)));
                                    }
                                }
                                break;
                            default:
                                ubb ubbVarL02 = ((ProfileInviteScreen) this.b.X).l0();
                                ubbVarL02.getClass();
                                taf.o(ubbVarL02.G0, new yab(Collections.singletonList(new pq3(j8a.K, new hge(l8a.T0), Integer.valueOf(j9a.J), Integer.valueOf(phc.N1), Integer.valueOf(j9a.F)))));
                                break;
                        }
                        return jue.a;
                    }
                });
            }
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public final int l(int i) {
        return ((ncb) ((pg7) C(i))).getL0();
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int i2 = 536870911 & i;
        if (kjd.p(i2, 8192)) {
            return new r07(new n7d(viewGroup.getContext(), null));
        }
        if (kjd.p(i2, 4)) {
            return new s10(viewGroup.getContext());
        }
        if (kjd.p(i2, 16384)) {
            return new da2(new z92(viewGroup.getContext(), null));
        }
        throw new IllegalStateException(("unknown item viewType: " + i).toString());
    }
}
