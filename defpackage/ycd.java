package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class ycd extends FrameLayout implements mhe {
    public static final /* synthetic */ k77[] x0;
    public final FrameLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final add o;
    public final yj w0;

    static {
        hc9 hc9Var = new hc9(ycd.class, "shimmerBackground", "getShimmerBackground()Lone/me/sdk/uikit/common/shimmers/ShimmerContactCell$Companion$Background;");
        m7c.a.getClass();
        x0 = new k77[]{hc9Var};
    }

    public ycd(Context context) {
        super(context, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(qhc.G);
        float f = 40;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        this.a = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setId(qhc.K);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(a24.X(169 * dh4.c().getDisplayMetrics().density), a24.X(20 * dh4.c().getDisplayMetrics().density)));
        this.b = frameLayout2;
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setId(qhc.J);
        float f2 = 12;
        frameLayout3.setLayoutParams(new FrameLayout.LayoutParams(a24.X(90 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f2)));
        this.c = frameLayout3;
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        constraintLayout.setId(qhc.I);
        constraintLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        add addVar = new add(context);
        addVar.setId(qhc.H);
        addVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.o = addVar;
        this.w0 = new yj(this);
        setId(qhc.F);
        setLayoutParams(new FrameLayout.LayoutParams(-1, a24.X(62 * dh4.c().getDisplayMetrics().density)));
        constraintLayout.addView(frameLayout);
        constraintLayout.addView(frameLayout2);
        constraintLayout.addView(frameLayout3);
        addVar.addView(constraintLayout);
        addView(addVar);
        onThemeChanged(km4.y0.r(this));
        bf3 bf3VarP = a06.p(constraintLayout);
        int id = frameLayout.getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 4, 0, 4);
        bf3VarP.d(id, 6, 0, 6);
        new hw9(bf3VarP, 6, id, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        int id2 = frameLayout2.getId();
        bf3VarP.d(id2, 3, frameLayout.getId(), 3);
        bf3VarP.d(id2, 6, frameLayout.getId(), 7);
        new hw9(bf3VarP, 6, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        int id3 = frameLayout3.getId();
        bf3VarP.d(id3, 4, frameLayout.getId(), 4);
        bf3VarP.d(id3, 6, frameLayout.getId(), 7);
        new hw9(bf3VarP, 6, id3, 4).e(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(constraintLayout);
    }

    public final void a(pda pdaVar) {
        int iOrdinal = getShimmerBackground().ordinal();
        if (iOrdinal == 0) {
            pdaVar.b();
            setBackgroundColor(0);
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            setBackgroundColor(pdaVar.b().i);
        }
    }

    public final xcd getShimmerBackground() {
        k77 k77Var = x0[0];
        return (xcd) this.w0.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        a(pdaVar);
        this.a.setBackground(swb.H(Integer.valueOf(pdaVar.c().a.c), null, null));
        float f = 4;
        this.b.setBackground(swb.L(Integer.valueOf(pdaVar.c().a.c), null, null, a24.X(dh4.c().getDisplayMetrics().density * f)));
        this.c.setBackground(swb.L(Integer.valueOf(pdaVar.c().a.c), null, null, a24.X(f * dh4.c().getDisplayMetrics().density)));
        c9 c9Var = new c9(21);
        wcd wcdVar = (wcd) c9Var.b;
        wcdVar.k = false;
        wcdVar.i = 0.0f;
        c9Var.u(1200L);
        c9Var.s(pdaVar.c().a.c);
        wcdVar.d = pdaVar.b().i;
        c9Var.r();
        this.o.a(c9Var.i());
    }

    public final void setShimmerBackground(xcd xcdVar) {
        this.w0.o1(this, x0[0], xcdVar);
    }
}
