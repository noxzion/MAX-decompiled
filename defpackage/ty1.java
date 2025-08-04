package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class ty1 extends cre {
    public static final String[] V0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final py1 W0 = new py1(0, PointF.class, "topLeft");
    public static final py1 X0 = new py1(1, PointF.class, "bottomRight");
    public static final py1 Y0 = new py1(2, PointF.class, "bottomRight");
    public static final py1 Z0 = new py1(3, PointF.class, "topLeft");
    public static final py1 a1 = new py1(4, PointF.class, "position");

    public static void R(mre mreVar) {
        View view = mreVar.b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = mreVar.a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", mreVar.b.getParent());
    }

    @Override // defpackage.cre
    public final void f(mre mreVar) {
        R(mreVar);
    }

    @Override // defpackage.cre
    public final void i(mre mreVar) {
        R(mreVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cre
    public final Animator m(ViewGroup viewGroup, mre mreVar, mre mreVar2) {
        int i;
        ObjectAnimator objectAnimatorA;
        if (mreVar == null || mreVar2 == null) {
            return null;
        }
        HashMap map = mreVar.a;
        HashMap map2 = mreVar2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        if (i <= 0) {
            return null;
        }
        py1 py1Var = ocf.a;
        View view = mreVar2.b;
        view.setLeftTopRightBottom(i2, i4, i6, i8);
        if (i == 2) {
            if (i10 == i12 && i11 == i13) {
                this.O0.getClass();
                objectAnimatorA = hs9.a(view, a1, hk9.i(i2, i4, i3, i5));
            } else {
                sy1 sy1Var = new sy1(view);
                this.O0.getClass();
                ObjectAnimator objectAnimatorA2 = hs9.a(sy1Var, W0, hk9.i(i2, i4, i3, i5));
                this.O0.getClass();
                ObjectAnimator objectAnimatorA3 = hs9.a(sy1Var, X0, hk9.i(i6, i8, i7, i9));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new qy1(sy1Var));
                objectAnimatorA = animatorSet;
            }
        } else if (i2 == i3 && i4 == i5) {
            this.O0.getClass();
            objectAnimatorA = hs9.a(view, Y0, hk9.i(i6, i8, i7, i9));
        } else {
            this.O0.getClass();
            objectAnimatorA = hs9.a(view, Z0, hk9.i(i2, i4, i3, i5));
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            kaf.b(viewGroup4, true);
            t().a(new ry1(viewGroup4));
        }
        return objectAnimatorA;
    }

    @Override // defpackage.cre
    public final String[] v() {
        return V0;
    }
}
