package defpackage;

import android.content.Context;
import android.graphics.drawable.Animatable;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class ki9 extends OneMeDraweeView implements mhe {
    public boolean G0;
    public final t97 H0;

    public ki9(Context context) {
        super(context);
        this.G0 = true;
        this.H0 = ez3.O(3, new qk8(9, this));
        setClipToOutline(true);
        z66 z66Var = new z66(getResources());
        z66Var.d = getShimmerDrawable();
        pgc pgcVar = new pgc();
        pgcVar.b = true;
        z66Var.p = pgcVar;
        setHierarchy(z66Var.a());
    }

    private final ji9 getShimmerDrawable() {
        return (ji9) this.H0.getValue();
    }

    public static wcd q(pda pdaVar) {
        c9 c9Var = new c9(21);
        wcd wcdVar = (wcd) c9Var.b;
        wcdVar.k = false;
        wcdVar.i = 0.0f;
        c9Var.s(pdaVar.b().j);
        wcdVar.d = pdaVar.b().i;
        c9Var.r();
        c9Var.v(a24.X(64 * dh4.c().getDisplayMetrics().density));
        return c9Var.i();
    }

    @Override // defpackage.on4, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setClickable(!this.G0);
        if (this.G0) {
            return;
        }
        getShimmerDrawable().c();
    }

    @Override // defpackage.on4, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.G0) {
            return;
        }
        getShimmerDrawable().d();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        getShimmerDrawable().b(q(pdaVar));
    }

    @Override // one.me.sdk.uikit.common.views.OneMeDraweeView
    public final void p(oq6 oq6Var, Animatable animatable) {
        this.G0 = false;
        getShimmerDrawable().d();
        setClickable(!this.G0);
    }
}
