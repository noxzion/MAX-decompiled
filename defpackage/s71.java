package defpackage;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import one.me.calls.ui.ui.indicator.CallIndicatorWidget;
import one.me.calls.ui.ui.pip.PipScreen;

/* loaded from: classes.dex */
public final class s71 implements vr3 {
    public final /* synthetic */ w71 a;

    public s71(w71 w71Var) {
        this.a = w71Var;
    }

    @Override // defpackage.vr3
    public final void a(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        boolean z2 = false;
        w71 w71Var = this.a;
        if (rr3Var != null) {
            xh1 xh1Var = (xh1) w71Var.Y.getValue();
            boolean z3 = rr3Var instanceof dk9;
            boolean zA = xh1Var.a();
            w71 w71Var2 = xh1Var.a;
            if (z3) {
                w71.e(w71Var2);
                if (zA) {
                    w71Var2.f(true);
                } else {
                    Activity activity = w71Var2.Z;
                    if (activity != null) {
                        boolean zF = o2a.a.o().f().F();
                        udd.q("PipAppController", "try to hide call indicator hasCall=" + w71Var2.b());
                        if (zF) {
                            ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
                            View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
                            kjd.l(activity, childAt != null && km4.y0.r(childAt).getName().equals("one.me.sdk.design.OneMeThemeDark"));
                        }
                    }
                }
            } else if (zA) {
                Activity activity2 = w71Var2.Z;
                if (activity2 != null) {
                    ((v75) w71Var2.b).d(activity2, w71.c());
                }
            } else {
                Activity activity3 = w71Var2.Z;
                if (activity3 != null) {
                    boolean zB = w71Var2.b();
                    vgc vgcVar = (vgc) o23.f0(w71.c().e());
                    rr3 rr3Var3 = vgcVar != null ? vgcVar.a : null;
                    boolean z4 = !((rr3Var3 instanceof dk9) || rr3Var3 == null);
                    udd.q("PipAppController", "try to show call indicator hasCall=" + zB + " canShow=" + z4 + ".");
                    if (z4 && zB && o2a.a.o().f().l(new CallIndicatorWidget())) {
                        kjd.l(activity3, true);
                    }
                    if (!zB) {
                        udd.q("PipAppController", "can't show indicator due to call is absent, try to force close indicator.");
                        w71Var2.f(true);
                    }
                }
            }
        }
        boolean z5 = rr3Var instanceof PipScreen;
        gsd gsdVar = gsd.b;
        if (z5 && !(rr3Var2 instanceof PipScreen)) {
            ye1 ye1Var = (ye1) w71Var.w0.getValue();
            String str = ((ep1) w71Var.a).k().c;
            hsd hsdVar = (hsd) ye1Var;
            grd grdVar = hsdVar.a;
            if (grdVar.getValue() != gsdVar) {
                iq1 iq1Var = (iq1) hsdVar.c.getValue();
                iq1Var.getClass();
                iq1.c(iq1Var, "PIP_ENABLED", str, null, 1, null, null, false, 116);
            }
            grdVar.m(null, gsdVar);
        }
        boolean z6 = rr3Var2 instanceof PipScreen;
        if (z6 && !z5) {
            ye1 ye1Var2 = (ye1) w71Var.w0.getValue();
            String str2 = ((ep1) w71Var.a).k().c;
            hsd hsdVar2 = (hsd) ye1Var2;
            grd grdVar2 = hsdVar2.a;
            if (grdVar2.getValue() == gsdVar) {
                iq1 iq1Var2 = (iq1) hsdVar2.c.getValue();
                iq1Var2.getClass();
                iq1.c(iq1Var2, "PIP_ENABLED", str2, null, 0, null, null, false, 116);
            }
            grdVar2.m(null, gsd.a);
        }
        if (z6 && rr3Var == null) {
            udd.q("PipAppController", "pip screen was hidden quietly, skip hide fake pip.");
            return;
        }
        w71Var.getClass();
        if ((rr3Var2 instanceof dk9) || rr3Var2 == null) {
            if (((ep1) w71Var.a).q() && ((xh1) w71Var.Y.getValue()).a()) {
                z2 = true;
            }
            w71Var.z0 = z2;
        }
    }

    @Override // defpackage.vr3
    public final void b(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        w71 w71Var = this.a;
        if (rr3Var != null) {
            xh1 xh1Var = (xh1) w71Var.Y.getValue();
            boolean z2 = rr3Var instanceof dk9;
            boolean zA = xh1Var.a();
            w71 w71Var2 = xh1Var.a;
            if (z2) {
                w71Var2.f(true);
                w71.e(w71Var2);
            } else {
                w71Var2.g(false);
                if (zA) {
                    Activity activity = w71Var2.Z;
                    g85 g85Var = w71Var2.b;
                    if (activity != null) {
                        ((v75) g85Var).d(activity, w71.c());
                    }
                    Activity activity2 = w71Var2.Z;
                    if (activity2 != null && w71Var2.z0) {
                        sgc sgcVarC = w71.c();
                        v75 v75Var = (v75) g85Var;
                        v75Var.getClass();
                        udd.q("FakePipController", "try to show local pip");
                        cf1 cf1Var = v75Var.g;
                        Float fValueOf = cf1Var != null ? Float.valueOf(cf1Var.getAlpha()) : null;
                        if (fValueOf != null && fValueOf.floatValue() == 1.0f && mt0.s(cf1Var)) {
                            udd.q("FakePipController", "local pip already in show progress");
                        } else {
                            v75Var.d(activity2, sgcVarC);
                            if (cf1Var != null) {
                                cf1Var.setVisibility(8);
                            }
                            ye1 ye1Var = (ye1) v75Var.a.getValue();
                            String str = ((ep1) ((so1) v75Var.e.getValue())).k().c;
                            hsd hsdVar = (hsd) ye1Var;
                            grd grdVar = hsdVar.a;
                            Object value = grdVar.getValue();
                            gsd gsdVar = gsd.b;
                            if (value != gsdVar) {
                                iq1 iq1Var = (iq1) hsdVar.c.getValue();
                                iq1Var.getClass();
                                iq1.c(iq1Var, "PIP_ENABLED", str, null, 1, null, null, false, 116);
                            }
                            grdVar.m(null, gsdVar);
                            if (cf1Var != null) {
                                mt0.k(cf1Var, true, 0L, null, 4);
                            }
                        }
                        w71Var2.C0.f(w71.c().e().size() < 2);
                    }
                } else {
                    w71.e(w71Var2);
                }
            }
        }
        w71Var.j();
    }
}
