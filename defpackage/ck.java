package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import java.util.WeakHashMap;
import one.me.chats.tab.ChatsTabWidget;
import one.me.rlottie.RLottieDrawable;
import one.me.sdk.arch.Widget;

/* loaded from: classes2.dex */
public final class ck implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ck(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) throws InterruptedException {
        hj hjVar;
        zj zjVar;
        AccessibilityManager accessibilityManager;
        switch (this.a) {
            case 0:
                dk dkVar = (dk) this.b;
                if (((hj) dkVar.Z) == null && dkVar.c) {
                    hj hjVar2 = new hj((View) dkVar.o);
                    dkVar.Z = hjVar2;
                    hjVar2.a();
                }
                hj hjVar3 = (hj) dkVar.Z;
                if (hjVar3 != null && hjVar3.c && (hjVar = (hj) dkVar.Z) != null) {
                    hjVar.a();
                    break;
                }
                break;
            case 2:
                ChatsTabWidget chatsTabWidget = (ChatsTabWidget) this.b;
                String str = chatsTabWidget.b;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, us8.k("ONEME-6453|chats_list_lf | tabs view attached to window. Scope isActive: ", n1g.A(chatsTabWidget.getLifecycleScope())), null);
                }
                ChatsTabWidget chatsTabWidget2 = (ChatsTabWidget) this.b;
                chatsTabWidget2.E0 = ez3.N(new ck5(chatsTabWidget2.o0().A0, new kw2(null, (ChatsTabWidget) this.b), 5), ((ChatsTabWidget) this.b).getViewLifecycleScope());
                ChatsTabWidget chatsTabWidget3 = (ChatsTabWidget) this.b;
                int iIntValue = ((Number) chatsTabWidget3.o0().z0.a.getValue()).intValue();
                chatsTabWidget3.m0().e(iIntValue, false);
                chatsTabWidget3.l0().q(iIntValue, 0.0f, true, true, true);
                break;
            case 3:
                ((v13) this.b).e.r();
                break;
            case 4:
                ht4 ht4Var = (ht4) this.b;
                Drawable drawable = ((ImageView) ht4Var.a).getDrawable();
                zjVar = drawable instanceof zj ? (zj) drawable : null;
                if (zjVar != null) {
                    Drawable drawableB = zjVar.b();
                    RLottieDrawable rLottieDrawable = zjVar.B0;
                    if (drawableB == rLottieDrawable && rLottieDrawable != null) {
                        rLottieDrawable.addParentView(ht4Var.K0);
                    }
                    zjVar.start();
                    break;
                }
                break;
            case 5:
                gy4 gy4Var = (gy4) this.b;
                if (gy4Var.M0 != null && (accessibilityManager = gy4Var.L0) != null) {
                    WeakHashMap weakHashMap = eaf.a;
                    if (gy4Var.isAttachedToWindow()) {
                        accessibilityManager.addTouchExplorationStateChangeListener(new c4(gy4Var.M0));
                        break;
                    }
                }
                break;
            case 7:
                ImageView imageView = (ImageView) this.b;
                Object drawable2 = imageView.getDrawable();
                Animatable animatable = drawable2 instanceof Animatable ? (Animatable) drawable2 : null;
                if (animatable != null) {
                    animatable.start();
                }
                Drawable drawable3 = imageView.getDrawable();
                zjVar = drawable3 instanceof zj ? (zj) drawable3 : null;
                if (zjVar != null) {
                    Drawable drawableB2 = zjVar.b();
                    RLottieDrawable rLottieDrawable2 = zjVar.B0;
                    if (drawableB2 == rLottieDrawable2) {
                        if (rLottieDrawable2 != null) {
                            rLottieDrawable2.setMasterParent(imageView);
                        }
                        RLottieDrawable rLottieDrawable3 = zjVar.B0;
                        if (rLottieDrawable3 != null) {
                            rLottieDrawable3.setAllowDecodeSingleFrame(true);
                            break;
                        }
                    }
                }
                break;
            case 9:
                WeakHashMap weakHashMap2 = eaf.a;
                r9f.c(view);
                ty6.a.a((rrd) this.b);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) throws InterruptedException {
        AccessibilityManager accessibilityManager;
        switch (this.a) {
            case 0:
                dk dkVar = (dk) this.b;
                hj hjVar = (hj) dkVar.Z;
                if (hjVar != null) {
                    hjVar.c = true;
                    hj.o.removeCallbacks(hjVar);
                }
                dkVar.Z = null;
                break;
            case 1:
                dx1 dx1Var = (dx1) this.b;
                ViewTreeObserver viewTreeObserver = dx1Var.N0;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        dx1Var.N0 = view.getViewTreeObserver();
                    }
                    dx1Var.N0.removeGlobalOnLayoutListener(dx1Var.y0);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                ChatsTabWidget chatsTabWidget = (ChatsTabWidget) this.b;
                String str = chatsTabWidget.b;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, us8.k("ONEME-6453|chats_list_lf | tabs view detached from window. Scope isActive: ", n1g.A(chatsTabWidget.getLifecycleScope())), null);
                }
                g37 g37Var = ((ChatsTabWidget) this.b).E0;
                if (g37Var != null) {
                    g37Var.cancel(null);
                }
                ((ChatsTabWidget) this.b).E0 = null;
                break;
            case 3:
                ((v13) this.b).e.t();
                break;
            case 4:
                ((ht4) this.b).F(false);
                break;
            case 5:
                gy4 gy4Var = (gy4) this.b;
                r34 r34Var = gy4Var.M0;
                if (r34Var != null && (accessibilityManager = gy4Var.L0) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new c4(r34Var));
                    break;
                }
                break;
            case 6:
                Handler handler = nba.a;
                nba.b((kba) ((k40) this.b).w0, jba.o);
                break;
            case 7:
                ImageView imageView = (ImageView) this.b;
                Object drawable = imageView.getDrawable();
                Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
                if (animatable != null) {
                    animatable.stop();
                }
                Drawable drawable2 = imageView.getDrawable();
                zj zjVar = drawable2 instanceof zj ? (zj) drawable2 : null;
                if (zjVar != null) {
                    Drawable drawableB = zjVar.b();
                    RLottieDrawable rLottieDrawable = zjVar.B0;
                    if (drawableB == rLottieDrawable) {
                        if (rLottieDrawable != null) {
                            rLottieDrawable.setMasterParent(null);
                        }
                        RLottieDrawable rLottieDrawable2 = zjVar.B0;
                        if (rLottieDrawable2 != null) {
                            rLottieDrawable2.setAllowDecodeSingleFrame(true);
                            break;
                        }
                    }
                }
                break;
            case 8:
                tod todVar = (tod) this.b;
                ViewTreeObserver viewTreeObserver2 = todVar.E0;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        todVar.E0 = view.getViewTreeObserver();
                    }
                    todVar.E0.removeGlobalOnLayoutListener(todVar.y0);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 9:
                ty6.a.f((rrd) this.b);
                break;
            default:
                Widget widget = (Widget) this.b;
                udd.q(xie.w(widget), "lifecycle: preAttach invoke onViewDetachedFromWindow");
                view.removeOnAttachStateChangeListener(this);
                widget.finalizeCleanActions(widget);
                break;
        }
    }
}
