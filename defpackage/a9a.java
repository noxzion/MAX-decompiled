package defpackage;

import android.content.Context;
import android.content.res.Resources;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class a9a extends ty2 implements mhe {
    public static final /* synthetic */ k77[] H0 = {new hc9(a9a.class, "appearance", "getAppearance()Lone/me/sdk/uikit/common/progressbar/OneMeProgressBar$Appearance;"), c3d.g(m7c.a, a9a.class, "size", "getSize()Lone/me/sdk/uikit/common/progressbar/OneMeProgressBar$Size;")};
    public final z8a F0;
    public final z8a G0;

    public a9a(Context context) {
        super(context, null, wlb.circularProgressIndicatorStyle, ty2.E0);
        uy2 uy2Var = (uy2) this.a;
        oy2 oy2Var = new oy2(uy2Var);
        Context context2 = getContext();
        pv6 pv6Var = new pv6(context2, uy2Var, oy2Var, new qy2(uy2Var));
        Resources resources = context2.getResources();
        int i = bob.indeterminate_static;
        o0f o0fVar = new o0f();
        ThreadLocal threadLocal = ubc.a;
        o0fVar.a = obc.a(resources, i, null);
        new n0f(o0fVar.a.getConstantState());
        pv6Var.C0 = o0fVar;
        setIndeterminateDrawable(pv6Var);
        setProgressDrawable(new df4(getContext(), uy2Var, oy2Var));
        this.F0 = new z8a(this, 0);
        this.G0 = new z8a(this, 1);
        setIndeterminate(true);
        setTrackCornerRadius(a24.X(20 * dh4.c().getDisplayMetrics().density));
    }

    public static int d(t8a t8aVar, pda pdaVar) {
        if (hhd.f(t8aVar, m8a.a)) {
            return pdaVar.d().f.a;
        }
        if (hhd.f(t8aVar, n8a.a)) {
            pdaVar.d().f.getClass();
            return -1;
        }
        if (hhd.f(t8aVar, o8a.a)) {
            return pdaVar.d().f.c;
        }
        if (hhd.f(t8aVar, p8a.a)) {
            return pdaVar.d().f.g;
        }
        if (hhd.f(t8aVar, q8a.a)) {
            pdaVar.d().f.getClass();
            return -15921907;
        }
        if (hhd.f(t8aVar, s8a.a)) {
            pdaVar.d().f.getClass();
            return -16745729;
        }
        if (hhd.f(t8aVar, r8a.a)) {
            return pdaVar.d().f.e;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final t8a getAppearance() {
        k77 k77Var = H0[0];
        return (t8a) this.F0.b;
    }

    public final y8a getSize() {
        k77 k77Var = H0[1];
        return (y8a) this.G0.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        setIndicatorColor(d(getAppearance(), pdaVar));
    }

    public final void setAppearance(t8a t8aVar) {
        this.F0.o1(this, H0[0], t8aVar);
    }

    public final void setSize(y8a y8aVar) {
        this.G0.o1(this, H0[1], y8aVar);
    }
}
