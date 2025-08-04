package defpackage;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ti0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ti0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi0 xi0Var = (xi0) obj;
                Iterator it = xi0Var.D0.iterator();
                while (it.hasNext()) {
                    fme fmeVar = (fme) it.next();
                    fmeVar.c1 = 1.2f;
                    fmeVar.a1 = fFloatValue;
                    fmeVar.b1 = fFloatValue;
                    fmeVar.d1 = og.b(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue);
                    fmeVar.invalidateSelf();
                }
                WeakHashMap weakHashMap = eaf.a;
                xi0Var.postInvalidateOnAnimation();
                break;
            case 1:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lw7 lw7Var = ((BottomSheetBehavior) obj).i;
                if (lw7Var != null) {
                    kw7 kw7Var = lw7Var.a;
                    if (kw7Var.j != fFloatValue2) {
                        kw7Var.j = fFloatValue2;
                        lw7Var.X = true;
                        lw7Var.invalidateSelf();
                        break;
                    }
                }
                break;
            case 2:
                ((n23) obj).setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 3:
                ((hlc) obj).j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 4:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                s85 s85Var = (s85) obj;
                s85Var.c.setAlpha(iFloatValue);
                s85Var.o.setAlpha(iFloatValue);
                s85Var.H0.invalidate();
                break;
            case 5:
                ((k27) obj).m = valueAnimator.getAnimatedFraction();
                break;
            case 6:
                jfd jfdVar = (jfd) obj;
                jfdVar.j1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jfdVar.o = (((jfdVar.j1 - jfdVar.p1) * jfdVar.h1) / jfdVar.k1) + jfdVar.b;
                jfdVar.invalidate();
                jfdVar.getClass();
                break;
            case 7:
                ((TabLayout) obj).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            default:
                ((TextInputLayout) obj).K1.p(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
