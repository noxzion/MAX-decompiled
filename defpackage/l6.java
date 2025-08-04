package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewOverlay;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class l6 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.b;
                actionBarOverlayLayout.O0 = null;
                actionBarOverlayLayout.B0 = false;
                break;
            case 11:
                ((bcf) this.b).a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.b;
                actionBarOverlayLayout.O0 = null;
                actionBarOverlayLayout.B0 = false;
                break;
            case 1:
                sf sfVar = (sf) this.b;
                ArrayList arrayList = new ArrayList(sfVar.X);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((ne) arrayList.get(i)).a(sfVar);
                }
                break;
            case 2:
                super.onAnimationEnd(animator);
                xi0 xi0Var = (xi0) this.b;
                vbe vbeVarR = gwf.r(xi0Var);
                Iterator it = xi0Var.D0.iterator();
                while (it.hasNext()) {
                    ((ViewOverlay) vbeVarR.a).remove((fme) it.next());
                }
                break;
            case 3:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.b;
                bottomSheetBehavior.L(5);
                WeakReference weakReference = bottomSheetBehavior.U;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.U.get()).requestLayout();
                    break;
                }
                break;
            case 4:
                kp4 kp4Var = (kp4) this.b;
                kp4Var.q();
                kp4Var.r.start();
                break;
            case 5:
                lj5 lj5Var = ((mj5) this.b).y0;
                if (lj5Var != null) {
                    lj5Var.a();
                    break;
                }
                break;
            case 6:
                ((HideBottomViewOnScrollBehavior) this.b).h = null;
                break;
            case 7:
            default:
                super.onAnimationEnd(animator);
                break;
            case 8:
                wv7 wv7Var = (wv7) this.b;
                wv7Var.b.setTranslationY(0.0f);
                wv7Var.b(0.0f);
                break;
            case 9:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.b;
                sideSheetBehavior.y(5);
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.p.get()).requestLayout();
                    break;
                }
                break;
            case 10:
                ((cre) this.b).o();
                animator.removeListener(this);
                break;
            case 11:
                ((bcf) this.b).c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 7:
                super.onAnimationRepeat(animator);
                xc7 xc7Var = (xc7) this.b;
                xc7Var.Z = (xc7Var.Z + 1) % xc7Var.Y.c.length;
                xc7Var.w0 = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                sf sfVar = (sf) this.b;
                ArrayList arrayList = new ArrayList(sfVar.X);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((ne) arrayList.get(i)).b(sfVar);
                }
                break;
            case 11:
                ((bcf) this.b).b();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public l6(bcf bcfVar, View view) {
        this.a = 11;
        this.b = bcfVar;
    }
}
