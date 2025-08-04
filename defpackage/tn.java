package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import androidx.mediarouter.app.d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class tn implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tn(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.a) {
            case 0:
                co coVar = (co) this.b;
                if (!coVar.getInternalPopup().a()) {
                    coVar.x0.m(coVar.getTextDirection(), coVar.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = coVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            case 1:
                zn znVar = (zn) this.b;
                co coVar2 = znVar.T0;
                znVar.getClass();
                if (!coVar2.isAttachedToWindow() || !coVar2.getGlobalVisibleRect(znVar.R0)) {
                    znVar.dismiss();
                    break;
                } else {
                    znVar.r();
                    znVar.g();
                    break;
                }
                break;
            case 2:
                dx1 dx1Var = (dx1) this.b;
                if (dx1Var.a()) {
                    ArrayList arrayList = dx1Var.x0;
                    if (arrayList.size() > 0 && !((cx1) arrayList.get(0)).a.N0) {
                        View view = dx1Var.E0;
                        if (view == null || !view.isShown()) {
                            dx1Var.dismiss();
                            break;
                        } else {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((cx1) it.next()).a.g();
                            }
                            break;
                        }
                    }
                }
                break;
            case 3:
                d dVar = (d) this.b;
                dVar.S0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = dVar.V0;
                if (hashSet != null && hashSet.size() != 0) {
                    la8 la8Var = new la8(0, dVar);
                    int firstVisiblePosition = dVar.S0.getFirstVisiblePosition();
                    boolean z = false;
                    for (int i = 0; i < dVar.S0.getChildCount(); i++) {
                        View childAt = dVar.S0.getChildAt(i);
                        if (dVar.V0.contains((xb8) dVar.T0.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(dVar.w1);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(la8Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                    }
                    break;
                } else {
                    dVar.k(true);
                    break;
                }
                break;
            default:
                tod todVar = (tod) this.b;
                if (todVar.a() && !todVar.x0.N0) {
                    View view2 = todVar.C0;
                    if (view2 == null || !view2.isShown()) {
                        todVar.dismiss();
                        break;
                    } else {
                        todVar.x0.g();
                        break;
                    }
                }
                break;
        }
    }
}
