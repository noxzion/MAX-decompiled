package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import one.me.calls.ui.ui.call.CallScreen;

/* loaded from: classes.dex */
public final class qg1 extends ConstraintLayout implements bi1, zh1 {
    public final /* synthetic */ CallScreen K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg1(CallScreen callScreen, Context context) {
        super(context);
        this.K0 = callScreen;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackgroundColor(-15263716);
        setId(uob.call_screen_container_id);
        ViewGroup az1Var = new az1(getContext());
        az1Var.setId(uob.call_bottom_control_container);
        re3 re3Var = new re3(-2, -2);
        re3Var.P = a24.X(348 * dh4.c().getDisplayMetrics().density);
        az1Var.setLayoutParams(re3Var);
        float f = 12;
        az1Var.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(0 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(24 * dh4.c().getDisplayMetrics().density));
        ek8.g(az1Var, new sy6(0, new up0(5, 1, false), 1), null);
        dwa dwaVar = callScreen.B0;
        cwa cwaVar = cwa.b;
        dwaVar.a(az1Var, cwaVar);
        boolean zIsLaidOut = az1Var.isLaidOut();
        dwa dwaVar2 = callScreen.B0;
        if (!zIsLaidOut || az1Var.isLayoutRequested()) {
            az1Var.addOnLayoutChangeListener(new ng1(callScreen, 1));
        } else {
            dwaVar2.c();
        }
        az1 az1Var2 = new az1(getContext());
        az1Var2.setId(uob.call_top_control_container);
        ek8.g(az1Var2, new sy6(5, null, 2), null);
        dwaVar2.a(az1Var2, cwa.a);
        if (!az1Var2.isLaidOut() || az1Var2.isLayoutRequested()) {
            az1Var2.addOnLayoutChangeListener(new ng1(callScreen, 2));
        } else {
            dwaVar2.c();
        }
        rs3 rs3VarU0 = callScreen.u0();
        az1Var2.addOnLayoutChangeListener((View.OnLayoutChangeListener) rs3VarU0.e.getValue());
        rs3VarU0.c = az1Var2;
        az1Var.addOnLayoutChangeListener((View.OnLayoutChangeListener) rs3VarU0.f.getValue());
        rs3VarU0.d = az1Var;
        az1 az1Var3 = new az1(getContext());
        az1Var3.setId(uob.call_events_view);
        az1Var3.setLayoutParams(new re3(-2, -2));
        az1Var3.setPadding(az1Var3.getPaddingLeft(), az1Var3.getPaddingTop(), az1Var3.getPaddingRight(), a24.X(16 * dh4.c().getDisplayMetrics().density));
        dwaVar2.a(az1Var3, cwaVar);
        addView(callScreen.A0());
        addView(callScreen.y0());
        addView(callScreen.x0());
        addView(az1Var);
        addView(callScreen.w0());
        addView(az1Var2, 0, -2);
        addView(az1Var3, -1, -2);
        bf3 bf3VarP = a06.p(this);
        int id = callScreen.A0().getId();
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 7, 0, 7);
        bf3VarP.d(id, 4, 0, 4);
        int id2 = az1Var2.getId();
        bf3VarP.d(id2, 3, 0, 3);
        bf3VarP.d(id2, 6, 0, 6);
        bf3VarP.d(id2, 7, 0, 7);
        int id3 = callScreen.y0().getId();
        bf3VarP.d(id3, 3, az1Var2.getId(), 4);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id3, 4));
        bf3VarP.d(id3, 6, 0, 6);
        bf3VarP.d(id3, 7, 0, 7);
        int id4 = callScreen.x0().getId();
        bf3VarP.d(id4, 3, 0, 3);
        bf3VarP.d(id4, 6, 0, 6);
        bf3VarP.d(id4, 7, 0, 7);
        int id5 = az1Var.getId();
        bf3VarP.d(id5, 4, 0, 4);
        bf3VarP.d(id5, 6, 0, 6);
        bf3VarP.d(id5, 7, 0, 7);
        int id6 = callScreen.w0().getId();
        bf3VarP.d(id6, 3, 0, 3);
        bf3VarP.d(id6, 4, 0, 4);
        bf3VarP.d(id6, 6, 0, 6);
        bf3VarP.d(id6, 7, 0, 7);
        int id7 = az1Var3.getId();
        bf3VarP.d(id7, 4, az1Var.getId(), 3);
        bf3VarP.d(id7, 6, 0, 6);
        bf3VarP.d(id7, 7, 0, 7);
        bf3VarP.a(this);
    }

    @Override // defpackage.bi1
    public final void a(boolean z) {
        if (z) {
            CallScreen callScreen = this.K0;
            ik1 ik1VarM0 = CallScreen.m0(callScreen);
            if (ik1VarM0 != null) {
                ik1VarM0.a(true);
            }
            callScreen.n0(true);
        }
    }

    @Override // defpackage.bi1
    public final void b(boolean z) {
        if (z) {
            return;
        }
        smc smcVar = CallScreen.T0;
        this.K0.n0(false);
    }

    @Override // defpackage.zh1
    public final void d(RectF rectF, boolean z) {
        ik1 ik1VarM0 = CallScreen.m0(this.K0);
        if (ik1VarM0 != null) {
            ik1VarM0.d(rectF, z);
        }
    }

    @Override // defpackage.zh1
    public final void e(boolean z) {
        smc smcVar = CallScreen.T0;
        CallScreen callScreen = this.K0;
        callScreen.n0(false);
        ik1 ik1VarM0 = CallScreen.m0(callScreen);
        if (ik1VarM0 != null) {
            ik1VarM0.e(z);
        }
    }

    @Override // defpackage.zh1
    public final void f(lg7 lg7Var, boolean z, long j) {
        CallScreen callScreen = this.K0;
        ik1 ik1VarM0 = CallScreen.m0(callScreen);
        if (ik1VarM0 != null) {
            ik1VarM0.f(lg7Var, z, j);
        }
        if (ek8.K(callScreen.y0())) {
            callScreen.r0().f(lg7Var, z, j);
        }
    }

    public boolean getShouldScaleMainOpponent() {
        ik1 ik1VarM0 = CallScreen.m0(this.K0);
        if (ik1VarM0 != null) {
            return ik1VarM0.getShouldScaleMainOpponent();
        }
        return false;
    }

    @Override // defpackage.bi1
    public final void h(lg7 lg7Var, boolean z, long j) {
        ik1 ik1VarM0 = CallScreen.m0(this.K0);
        if (ik1VarM0 != null) {
            ik1VarM0.h(lg7Var, z, j);
        }
    }

    @Override // defpackage.zh1
    public final void o(boolean z) {
        if (z) {
            smc smcVar = CallScreen.T0;
            CallScreen callScreen = this.K0;
            if (ek8.K(callScreen.y0())) {
                zj1 zj1VarR0 = callScreen.r0();
                zj1VarR0.getClass();
                zj1VarR0.setAlpha(1.0f);
            }
            callScreen.n0(true);
            ik1 ik1VarM0 = CallScreen.m0(callScreen);
            if (ik1VarM0 != null) {
                ik1VarM0.o(true);
            }
        }
    }
}
