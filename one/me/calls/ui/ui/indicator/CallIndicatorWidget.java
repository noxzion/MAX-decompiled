package one.me.calls.ui.ui.indicator;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bh1;
import defpackage.ck5;
import defpackage.d81;
import defpackage.ez3;
import defpackage.i81;
import defpackage.j81;
import defpackage.k77;
import defpackage.k81;
import defpackage.khb;
import defpackage.m7c;
import defpackage.nl0;
import defpackage.s;
import defpackage.s16;
import defpackage.t97;
import defpackage.wn6;
import defpackage.z71;
import kotlin.Metadata;
import one.me.calls.ui.ui.indicator.CallIndicatorWidget;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/calls/ui/ui/indicator/CallIndicatorWidget;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallIndicatorWidget extends Widget {
    public static final /* synthetic */ k77[] X = {new khb(CallIndicatorWidget.class, "indicatorView", "getIndicatorView()Lone/me/calls/ui/view/indicator/CallIndicatorView;", 0), wn6.e(m7c.a, CallIndicatorWidget.class, "fakeIndicatorView", "getFakeIndicatorView()Landroid/view/View;", 0)};
    public final t97 a;
    public final nl0 b;
    public final nl0 c;
    public final t97 o;

    public CallIndicatorWidget() {
        super(null, 0, 3, 0 == true ? 1 : 0);
        this.a = bh1.a.c();
        final int i = 0;
        this.b = binding(new s16(this) { // from class: g81
            public final /* synthetic */ CallIndicatorWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                CallIndicatorWidget callIndicatorWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = CallIndicatorWidget.X;
                        z71 z71Var = new z71(callIndicatorWidget.getContext(), null);
                        z71Var.setId(o1a.M);
                        z71Var.setLayoutParams(new ViewGroup.LayoutParams(-1, a24.X(100 * dh4.c().getDisplayMetrics().density)));
                        a24.Z(z71Var, 300L, new d5(9, callIndicatorWidget));
                        ek8.g(z71Var, new sy6(3, null, 2), null);
                        return z71Var;
                    case 1:
                        k77[] k77VarArr2 = CallIndicatorWidget.X;
                        View view = new View(callIndicatorWidget.getContext());
                        view.setId(o1a.O);
                        view.setLayoutParams(new ViewGroup.LayoutParams(-1, me4.p(15, dh4.c().getDisplayMetrics().density, a24.X(100 * dh4.c().getDisplayMetrics().density))));
                        view.setBackground(new ColorDrawable(-15263716));
                        return view;
                    default:
                        k77[] k77VarArr3 = CallIndicatorWidget.X;
                        z11 z11Var = z11.a;
                        return new d81((dq4) z11Var.getAccessor().c(dq4.class), (n11) z11Var.getAccessor().c(n11.class), z11Var.c(), new xk1(callIndicatorWidget.getContext()), (aka) z11Var.getAccessor().c(aka.class), (pae) bh1.a.getAccessor().c(pae.class));
                }
            }
        });
        final int i2 = 1;
        this.c = binding(new s16(this) { // from class: g81
            public final /* synthetic */ CallIndicatorWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                CallIndicatorWidget callIndicatorWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = CallIndicatorWidget.X;
                        z71 z71Var = new z71(callIndicatorWidget.getContext(), null);
                        z71Var.setId(o1a.M);
                        z71Var.setLayoutParams(new ViewGroup.LayoutParams(-1, a24.X(100 * dh4.c().getDisplayMetrics().density)));
                        a24.Z(z71Var, 300L, new d5(9, callIndicatorWidget));
                        ek8.g(z71Var, new sy6(3, null, 2), null);
                        return z71Var;
                    case 1:
                        k77[] k77VarArr2 = CallIndicatorWidget.X;
                        View view = new View(callIndicatorWidget.getContext());
                        view.setId(o1a.O);
                        view.setLayoutParams(new ViewGroup.LayoutParams(-1, me4.p(15, dh4.c().getDisplayMetrics().density, a24.X(100 * dh4.c().getDisplayMetrics().density))));
                        view.setBackground(new ColorDrawable(-15263716));
                        return view;
                    default:
                        k77[] k77VarArr3 = CallIndicatorWidget.X;
                        z11 z11Var = z11.a;
                        return new d81((dq4) z11Var.getAccessor().c(dq4.class), (n11) z11Var.getAccessor().c(n11.class), z11Var.c(), new xk1(callIndicatorWidget.getContext()), (aka) z11Var.getAccessor().c(aka.class), (pae) bh1.a.getAccessor().c(pae.class));
                }
            }
        });
        final int i3 = 2;
        this.o = createViewModelLazy(d81.class, new s(12, new s16(this) { // from class: g81
            public final /* synthetic */ CallIndicatorWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                CallIndicatorWidget callIndicatorWidget = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = CallIndicatorWidget.X;
                        z71 z71Var = new z71(callIndicatorWidget.getContext(), null);
                        z71Var.setId(o1a.M);
                        z71Var.setLayoutParams(new ViewGroup.LayoutParams(-1, a24.X(100 * dh4.c().getDisplayMetrics().density)));
                        a24.Z(z71Var, 300L, new d5(9, callIndicatorWidget));
                        ek8.g(z71Var, new sy6(3, null, 2), null);
                        return z71Var;
                    case 1:
                        k77[] k77VarArr2 = CallIndicatorWidget.X;
                        View view = new View(callIndicatorWidget.getContext());
                        view.setId(o1a.O);
                        view.setLayoutParams(new ViewGroup.LayoutParams(-1, me4.p(15, dh4.c().getDisplayMetrics().density, a24.X(100 * dh4.c().getDisplayMetrics().density))));
                        view.setBackground(new ColorDrawable(-15263716));
                        return view;
                    default:
                        k77[] k77VarArr3 = CallIndicatorWidget.X;
                        z11 z11Var = z11.a;
                        return new d81((dq4) z11Var.getAccessor().c(dq4.class), (n11) z11Var.getAccessor().c(n11.class), z11Var.c(), new xk1(callIndicatorWidget.getContext()), (aka) z11Var.getAccessor().c(aka.class), (pae) bh1.a.getAccessor().c(pae.class));
                }
            }
        }));
    }

    public static final z71 l0(CallIndicatorWidget callIndicatorWidget) {
        callIndicatorWidget.getClass();
        k77 k77Var = X[0];
        return (z71) callIndicatorWidget.b.getValue();
    }

    public static final void m0(CallIndicatorWidget callIndicatorWidget, boolean z) {
        int i;
        if (z) {
            callIndicatorWidget.getClass();
            i = -15263716;
        } else {
            i = 0;
        }
        callIndicatorWidget.getClass();
        k77 k77Var = X[1];
        Drawable background = ((View) callIndicatorWidget.c.getValue()).getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            ColorDrawable colorDrawable2 = colorDrawable.getColor() != i ? colorDrawable : null;
            if (colorDrawable2 != null) {
                colorDrawable2.setColor(i);
            }
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return new i81(this, getContext());
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        t97 t97Var = this.o;
        ez3.N(new ck5(((d81) t97Var.getValue()).Y, new j81(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(((d81) t97Var.getValue()).w0, new k81(this, null), 5), getViewLifecycleScope());
    }
}
