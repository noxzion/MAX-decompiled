package defpackage;

import androidx.appcompat.widget.AppCompatImageView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.calls.ui.ui.call.panels.CallEventsWidget;

/* loaded from: classes.dex */
public final class rg1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg1(Continuation continuation, CallScreen callScreen) {
        super(2, continuation);
        this.Y = callScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        rg1 rg1Var = (rg1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        rg1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        rg1 rg1Var = new rg1(continuation, this.Y);
        rg1Var.X = obj;
        return rg1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String str;
        le1 le1Var;
        ize izeVar;
        y11 y11Var;
        y11 y11Var2;
        final int i = 1;
        wx3.H(obj);
        u21 u21Var = (u21) this.X;
        boolean zF = hhd.f(u21Var, t21.a);
        CallScreen callScreen = this.Y;
        if (zF) {
            smc smcVar = CallScreen.T0;
            callScreen.p0(false);
        } else {
            if (!(u21Var instanceof s21)) {
                throw new NoWhenBranchMatchedException();
            }
            bn1 bn1Var = ((s21) u21Var).a;
            smc smcVar2 = CallScreen.T0;
            callScreen.getClass();
            bue bueVar = bn1Var.c;
            boolean z = bueVar != null;
            ek8.I(callScreen.w0(), callScreen.q0(), null);
            final c11 c11VarQ0 = callScreen.q0();
            c11VarQ0.setVisibility(z ? 0 : 8);
            mc0 mc0Var = (bueVar == null || (y11Var2 = bueVar.c) == null) ? null : y11Var2.c;
            oc0 oc0Var = (bueVar == null || (y11Var = bueVar.c) == null) ? null : y11Var.d;
            gm1 gm1Var = c11VarQ0.K0;
            if (mc0Var != null) {
                gm1Var.getClass();
                str = mc0Var.b;
            } else {
                str = null;
            }
            mz9 mz9Var = gm1Var.K0;
            mz9Var.setAvatarUrl(str);
            mz9Var.setCustomOverlay(oc0Var);
            mz9Var.g(mc0Var != null ? mc0Var.a : null, true);
            if (c11VarQ0.getVisibility() == 0) {
                c11VarQ0.setName(bueVar != null ? bueVar.a : null);
                c11VarQ0.setStatus(bueVar != null ? bueVar.b : null);
                gm1Var.R(bueVar != null ? bueVar.d : false, bueVar != null ? bueVar.e : false ? n1a.b : n1a.a, ftb.call_cancel, new s16() { // from class: a11
                    @Override // defpackage.s16
                    public final Object invoke() {
                        jue jueVar = jue.a;
                        c11 c11Var = c11VarQ0;
                        switch (i) {
                            case 0:
                                b11 b11Var = c11Var.L0;
                                if (b11Var != null) {
                                    smc smcVar3 = CallScreen.T0;
                                    ((CallScreen) ((x3a) b11Var).b).p0(true);
                                    break;
                                }
                                break;
                            default:
                                b11 b11Var2 = c11Var.L0;
                                if (b11Var2 != null) {
                                    smc smcVar4 = CallScreen.T0;
                                    CallScreen callScreen2 = (CallScreen) ((x3a) b11Var2).b;
                                    callScreen2.t0().e(gq1.RECALL, false);
                                    aj1 aj1VarZ0 = callScreen2.z0();
                                    u81 u81VarS = aj1VarZ0.s();
                                    ete eteVar = u81VarS.c;
                                    hy7 hy7Var = hy7.b;
                                    boolean z2 = u81VarS.q == hy7Var;
                                    boolean z3 = u81VarS.r == hy7Var;
                                    po1 po1Var = aj1VarZ0.c;
                                    po1Var.getClass();
                                    if (eteVar != null) {
                                        ((ep1) po1Var.a).A(new gpd(new epd(eteVar), z2, z3, null));
                                    }
                                    po1Var.k();
                                    po1Var.l();
                                    break;
                                }
                                break;
                        }
                        return jueVar;
                    }
                });
                gm1Var.Q(n1a.c, ftb.call_recall, new s16() { // from class: a11
                    @Override // defpackage.s16
                    public final Object invoke() {
                        jue jueVar = jue.a;
                        c11 c11Var = c11VarQ0;
                        switch (i) {
                            case 0:
                                b11 b11Var = c11Var.L0;
                                if (b11Var != null) {
                                    smc smcVar3 = CallScreen.T0;
                                    ((CallScreen) ((x3a) b11Var).b).p0(true);
                                    break;
                                }
                                break;
                            default:
                                b11 b11Var2 = c11Var.L0;
                                if (b11Var2 != null) {
                                    smc smcVar4 = CallScreen.T0;
                                    CallScreen callScreen2 = (CallScreen) ((x3a) b11Var2).b;
                                    callScreen2.t0().e(gq1.RECALL, false);
                                    aj1 aj1VarZ0 = callScreen2.z0();
                                    u81 u81VarS = aj1VarZ0.s();
                                    ete eteVar = u81VarS.c;
                                    hy7 hy7Var = hy7.b;
                                    boolean z2 = u81VarS.q == hy7Var;
                                    boolean z3 = u81VarS.r == hy7Var;
                                    po1 po1Var = aj1VarZ0.c;
                                    po1Var.getClass();
                                    if (eteVar != null) {
                                        ((ep1) po1Var.a).A(new gpd(new epd(eteVar), z2, z3, null));
                                    }
                                    po1Var.k();
                                    po1Var.l();
                                    break;
                                }
                                break;
                        }
                        return jueVar;
                    }
                });
                gm1Var.N(bueVar != null ? bueVar.f : false);
            }
            a97 a97Var = bn1Var.d;
            boolean z2 = a97Var != null;
            if (ek8.K(callScreen.y0()) || z2) {
                ek8.I(callScreen.y0(), callScreen.r0(), null);
                callScreen.r0().setActive(z2);
                zj1 zj1VarR0 = callScreen.r0();
                if (z2) {
                    if (a97Var == null || (le1Var = a97Var.a) == null) {
                        le1Var = le1.c;
                    }
                    zj1VarR0.setParticipantId(le1Var);
                    if (a97Var == null || (izeVar = a97Var.e) == null) {
                        izeVar = ize.o;
                    }
                    if (zj1VarR0.W0 != izeVar) {
                        zj1VarR0.W0 = izeVar;
                        AppCompatImageView appCompatImageView = zj1VarR0.O0;
                        int iOrdinal = izeVar.ordinal();
                        if (iOrdinal == 0) {
                            appCompatImageView.setVisibility(0);
                            appCompatImageView.setImageResource(n1a.Z);
                            appCompatImageView.setContentDescription(appCompatImageView.getContext().getString(ftb.call_user_item_more));
                            a24.Z(appCompatImageView, 300L, new ub(appCompatImageView, 5, zj1VarR0));
                        } else if (iOrdinal == 1) {
                            appCompatImageView.setVisibility(0);
                            appCompatImageView.setImageResource(n1a.j0);
                            appCompatImageView.setContentDescription(appCompatImageView.getContext().getString(r1a.O1));
                            a24.Z(appCompatImageView, 300L, new xj1(zj1VarR0, i));
                        } else {
                            if (iOrdinal != 2 && iOrdinal != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            appCompatImageView.setVisibility(8);
                            appCompatImageView.setContentDescription(null);
                        }
                    }
                    boolean z3 = a97Var != null ? a97Var.c : false;
                    if (!hhd.f(zj1VarR0.R0, Boolean.valueOf(z3))) {
                        zj1VarR0.R0 = Boolean.valueOf(z3);
                        zj1VarR0.P0.setVisibility(z3 ? 0 : 8);
                    }
                    zj1VarR0.setLabel(a97Var != null ? a97Var.b : null);
                    boolean z4 = a97Var != null ? a97Var.d : false;
                    if (!hhd.f(zj1VarR0.S0, Boolean.valueOf(z4))) {
                        zj1VarR0.S0 = Boolean.valueOf(z4);
                        zj1VarR0.x();
                    }
                }
            }
            bue bueVar2 = bn1Var.c;
            mc0 mc0Var2 = bn1Var.f;
            if (mc0Var2 != null && bueVar2 == null) {
                ek8.I(callScreen.w0(), callScreen.q0(), null);
                gm1 gm1Var2 = callScreen.q0().K0;
                gm1Var2.getClass();
                mz9 mz9Var2 = gm1Var2.K0;
                mz9Var2.setAvatarUrl(mc0Var2.b);
                mz9Var2.setCustomOverlay(null);
                mz9Var2.g(mc0Var2.a, true);
            }
            boolean z5 = bn1Var.e;
            n0c n0cVar = callScreen.A0;
            if (z5) {
                ((ax2) n0cVar.T0(callScreen, CallScreen.U0[2])).a.P(hw4.a, null);
            } else {
                i = bueVar2 == null ? 1 : 0;
                k77[] k77VarArr = CallScreen.U0;
                if (((ax2) n0cVar.T0(callScreen, k77VarArr[2])).a() == null && i != 0) {
                    ax2 ax2Var = (ax2) n0cVar.T0(callScreen, k77VarArr[2]);
                    if (!hhd.f(ax2Var.b(), "call_events_widget_tag")) {
                        CallEventsWidget callEventsWidget = new CallEventsWidget(callScreen.w0, null);
                        callScreen.u0().a.add(callEventsWidget);
                        callEventsWidget.c.add(new kg1(callScreen));
                        vgc vgcVar = new vgc(callEventsWidget, null, null, null, false, -1);
                        vgcVar.d("call_events_widget_tag");
                        ax2Var.a.R(vgcVar);
                    }
                }
            }
        }
        return jue.a;
    }
}
