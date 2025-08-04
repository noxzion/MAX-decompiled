package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import one.me.sdk.conductor.changehandlers.swipe.SwipeWidget;

/* loaded from: classes2.dex */
public final class x6e implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ y6e b;

    public /* synthetic */ x6e(y6e y6eVar, float f, int i) {
        this.a = i;
        this.b = y6eVar;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        rr3 rr3VarL0;
        switch (this.a) {
            case 0:
                y6e y6eVar = this.b;
                boolean zB = y6eVar.b();
                ViewGroup viewGroup = y6eVar.c;
                if (zB) {
                    pa2.C(viewGroup, y6eVar.a(), null, null, 1.0f);
                } else {
                    pa2.E(viewGroup, y6eVar.a(), null, null, 1.0f);
                }
                y6e y6eVar2 = this.b;
                y6eVar2.m = null;
                ViewGroup viewGroup2 = y6eVar2.c;
                viewGroup2.removeView(viewGroup2.findViewById(ypb.swipe_fade));
                t6e t6eVar = this.b.q;
                if (t6eVar != null) {
                    SwipeWidget swipeWidget = (SwipeWidget) t6eVar;
                    swipeWidget.b = false;
                    vgc vgcVar = (vgc) o23.f0(swipeWidget.getRouter().e());
                    if (vgcVar != null && (rr3VarL0 = swipeWidget.l0()) != null) {
                        SwipeWidget.q0(rr3VarL0);
                        View view = rr3VarL0.getView();
                        if (view != null) {
                            wr3 wr3VarB = vgcVar.b();
                            if (wr3VarB == null || wr3VarB.d()) {
                                if (view.getParent() != null) {
                                    String str = swipeWidget.a;
                                    fn6 fn6Var = udd.e;
                                    if (fn6Var != null && fn6Var.c()) {
                                        fn6Var.d(tn7.X, str, "clearUnderlyingViewsOnCancel: detaching underlying view", null);
                                    }
                                    ((ViewGroup) view.getParent()).removeView(view);
                                }
                                if (rr3VarL0.getRetainViewMode() != qr3.b) {
                                    String str2 = swipeWidget.a;
                                    fn6 fn6Var2 = udd.e;
                                    if (fn6Var2 != null && fn6Var2.c()) {
                                        fn6Var2.d(tn7.X, str2, "clearUnderlyingViewsOnCancel: destroying underlying view", null);
                                    }
                                    Context context = swipeWidget.getContext();
                                    Method method = (Method) zr3.c.T0(null, zr3.a[1]);
                                    if (method == null) {
                                        throw new IllegalArgumentException("Required value was null.".toString());
                                    }
                                    method.invoke(rr3VarL0, context);
                                }
                            } else {
                                String str3 = swipeWidget.a;
                                fn6 fn6Var3 = udd.e;
                                if (fn6Var3 != null && fn6Var3.c()) {
                                    fn6Var3.d(tn7.X, str3, "clearUnderlyingViewsOnCancel: current controller was pushed with 'removesFromViewOnPush'=false, skip clearing", null);
                                }
                            }
                        }
                    }
                    swipeWidget.n0();
                    return;
                }
                return;
            default:
                y6e y6eVar3 = this.b;
                KeyEvent.Callback callback = y6eVar3.b;
                d7e d7eVar = callback instanceof d7e ? (d7e) callback : null;
                if (d7eVar != null) {
                    d7eVar.setOnTouch(null);
                    d7eVar.setOnRequestInterceptTouchEvent(null);
                }
                ViewGroup viewGroup3 = y6eVar3.c;
                viewGroup3.removeView(y6eVar3.b);
                viewGroup3.removeView(viewGroup3.findViewById(ypb.swipe_fade));
                t6e t6eVar2 = y6eVar3.q;
                if (t6eVar2 != null) {
                    SwipeWidget swipeWidget2 = (SwipeWidget) t6eVar2;
                    swipeWidget2.b = false;
                    swipeWidget2.getRouter().C();
                }
                y6eVar3.q = null;
                return;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
    }
}
