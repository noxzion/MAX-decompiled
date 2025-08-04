package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import one.me.calls.ui.ui.indicator.CallIndicatorWidget;

/* loaded from: classes.dex */
public final class i81 extends FrameLayout implements bi1 {
    public final /* synthetic */ CallIndicatorWidget a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i81(CallIndicatorWidget callIndicatorWidget, Context context) {
        super(context);
        this.a = callIndicatorWidget;
        setId(o1a.N);
        setBackground(new ColorDrawable(0));
        k77[] k77VarArr = CallIndicatorWidget.X;
        callIndicatorWidget.getClass();
        k77 k77Var = CallIndicatorWidget.X[1];
        addView((View) callIndicatorWidget.c.getValue());
        addView(CallIndicatorWidget.l0(callIndicatorWidget));
    }

    @Override // defpackage.bi1
    public final void a(boolean z) {
        CallIndicatorWidget callIndicatorWidget = this.a;
        CallIndicatorWidget.m0(callIndicatorWidget, true);
        float f = 100;
        if (CallIndicatorWidget.l0(callIndicatorWidget).getHeight() != a24.X(dh4.c().getDisplayMetrics().density * f)) {
            z71 z71VarL0 = CallIndicatorWidget.l0(callIndicatorWidget);
            ViewGroup.LayoutParams layoutParams = z71VarL0.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = a24.X(f * dh4.c().getDisplayMetrics().density);
            z71VarL0.setLayoutParams(marginLayoutParams);
        }
        CallIndicatorWidget.l0(callIndicatorWidget).a(true);
    }

    @Override // defpackage.bi1
    public final void b(boolean z) {
        CallIndicatorWidget callIndicatorWidget = this.a;
        CallIndicatorWidget.m0(callIndicatorWidget, true);
        CallIndicatorWidget.l0(callIndicatorWidget).b(z);
    }

    @Override // defpackage.bi1
    public final void h(lg7 lg7Var, final boolean z, long j) {
        final CallIndicatorWidget callIndicatorWidget = this.a;
        CallIndicatorWidget.l0(callIndicatorWidget).h(lg7Var, z, j);
        float f = 100;
        int iP = me4.p(f, dh4.c().getDisplayMetrics().density, ((ync) ((m81) ((l81) callIndicatorWidget.a.getValue())).c.getValue()).a);
        int iX = z ? iP : a24.X(dh4.c().getDisplayMetrics().density * f);
        if (z) {
            iP = a24.X(f * dh4.c().getDisplayMetrics().density);
        }
        z71 z71VarL0 = CallIndicatorWidget.l0(callIndicatorWidget);
        hg hgVar = new hg("height", iX);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((Object) null, hgVar, iX, iP);
        objectAnimatorOfInt.setDuration(j);
        objectAnimatorOfInt.addUpdateListener(new pg(z71VarL0, hgVar, 1));
        lg7Var.add(objectAnimatorOfInt);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt((Object) null, new hg("backgroundChange", 0), 0);
        objectAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h81
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CallIndicatorWidget.m0(callIndicatorWidget, z);
            }
        });
        lg7Var.add(objectAnimatorOfInt2);
    }
}
