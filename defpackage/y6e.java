package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class y6e {
    public final s16 a;
    public final View b;
    public final ViewGroup c;
    public final s16 d;
    public final int e;
    public boolean f;
    public float g = -1.0f;
    public float h = -1.0f;
    public float i = -1.0f;
    public float j = -1.0f;
    public final int k;
    public final int l;
    public View m;
    public final p6 n;
    public final ebc o;
    public final t97 p;
    public t6e q;
    public Long r;

    public y6e(Integer num, q6e q6eVar, View view, ViewGroup viewGroup, k61 k61Var, int i) {
        this.a = q6eVar;
        this.b = view;
        this.c = viewGroup;
        this.d = k61Var;
        this.e = i;
        this.k = jjd.o(view.getContext());
        this.l = view.getContext().getResources().getDisplayMetrics().heightPixels;
        p6 p6Var = new p6(view.getContext(), 1);
        p6Var.setId(ypb.swipe_fade);
        p6Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        p6Var.setBackgroundColor(num != null ? num.intValue() : r1g.G(-16777216, 0.5f));
        this.n = p6Var;
        this.o = bm3.C(new opd(10));
        this.p = ez3.O(3, new q6e(1, this));
    }

    public final View a() {
        View view = this.m;
        if (view != null) {
            return view;
        }
        View view2 = (View) this.d.invoke();
        this.m = view2;
        return view2;
    }

    public final boolean b() {
        return this.e == 2;
    }

    public final void c(float f) {
        int i = 0;
        ValueAnimator duration = ValueAnimator.ofFloat(f, 0.0f).setDuration((long) (Math.abs(f) * (this.r != null ? r1.longValue() : 200L)));
        duration.addUpdateListener(new w6e(this, 0));
        duration.addListener(new x6e(this, f, i));
        duration.start();
    }

    public final void d(float f) {
        boolean zB = b();
        p6 p6Var = this.n;
        View view = this.b;
        ViewGroup viewGroup = this.c;
        if (zB) {
            pa2.C(viewGroup, a(), view, p6Var, f);
        } else {
            pa2.E(viewGroup, a(), view, p6Var, f);
        }
    }
}
