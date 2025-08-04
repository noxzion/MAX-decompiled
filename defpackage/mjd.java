package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes.dex */
public final class mjd extends fdf {
    public static final DecelerateInterpolator Y0 = new DecelerateInterpolator();
    public static final AccelerateInterpolator Z0 = new AccelerateInterpolator();
    public static final kjd a1 = new kjd();
    public ljd X0;

    @Override // defpackage.fdf
    public final ObjectAnimator T(ViewGroup viewGroup, View view, mre mreVar, mre mreVar2) {
        if (mreVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) mreVar2.a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return oyb.s(view, mreVar2, iArr[0], iArr[1], this.X0.a(view, viewGroup), this.X0.b(view, viewGroup), translationX, translationY, Y0, this);
    }

    @Override // defpackage.fdf
    public final ObjectAnimator U(ViewGroup viewGroup, View view, mre mreVar, mre mreVar2) {
        if (mreVar == null) {
            return null;
        }
        int[] iArr = (int[]) mreVar.a.get("android:slide:screenPosition");
        return oyb.s(view, mreVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.X0.a(view, viewGroup), this.X0.b(view, viewGroup), Z0, this);
    }

    @Override // defpackage.fdf, defpackage.cre
    public final void f(mre mreVar) {
        fdf.R(mreVar);
        int[] iArr = new int[2];
        mreVar.b.getLocationOnScreen(iArr);
        mreVar.a.put("android:slide:screenPosition", iArr);
    }

    @Override // defpackage.cre
    public final void i(mre mreVar) {
        fdf.R(mreVar);
        int[] iArr = new int[2];
        mreVar.b.getLocationOnScreen(iArr);
        mreVar.a.put("android:slide:screenPosition", iArr);
    }
}
