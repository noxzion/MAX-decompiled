package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class rs3 implements ns3 {
    public AnimatorSet b;
    public View c;
    public View d;
    public final t97 e;
    public final t97 f;
    public u16 h;
    public u16 i;
    public ls3 j;
    public ls3 k;
    public final LinkedHashSet a = new LinkedHashSet();
    public boolean g = true;

    public rs3() {
        final int i = 0;
        this.e = ez3.O(3, new s16(this) { // from class: os3
            public final /* synthetic */ rs3 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        final rs3 rs3Var = this.b;
                        final int i2 = 1;
                        return new View.OnLayoutChangeListener() { // from class: ps3
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                                switch (i2) {
                                    case 0:
                                        int measuredHeight = view.getMeasuredHeight();
                                        rs3 rs3Var2 = rs3Var;
                                        ls3 ls3Var = rs3Var2.k;
                                        if (measuredHeight != ls3Var.a) {
                                            rs3Var2.k = ls3.a(ls3Var, measuredHeight, Build.VERSION.SDK_INT >= 30 ? view.getRootWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).bottom : view.getRootWindowInsets().getStableInsetBottom(), false, 4);
                                            Iterator it = rs3Var2.a.iterator();
                                            while (it.hasNext()) {
                                                ((ms3) it.next()).u(rs3Var2.k);
                                            }
                                            break;
                                        }
                                        break;
                                    default:
                                        int measuredHeight2 = view.getMeasuredHeight();
                                        int measuredHeight3 = view.getMeasuredHeight();
                                        rs3 rs3Var3 = rs3Var;
                                        ls3 ls3Var2 = rs3Var3.j;
                                        if (measuredHeight3 != ls3Var2.a) {
                                            rs3Var3.j = ls3.a(ls3Var2, measuredHeight2, Build.VERSION.SDK_INT >= 30 ? view.getRootWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).top : view.getRootWindowInsets().getStableInsetTop(), false, 4);
                                            Iterator it2 = rs3Var3.a.iterator();
                                            while (it2.hasNext()) {
                                                ((ms3) it2.next()).D(rs3Var3.j);
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                    default:
                        final rs3 rs3Var2 = this.b;
                        final int i3 = 0;
                        return new View.OnLayoutChangeListener() { // from class: ps3
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i32, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                                switch (i3) {
                                    case 0:
                                        int measuredHeight = view.getMeasuredHeight();
                                        rs3 rs3Var22 = rs3Var2;
                                        ls3 ls3Var = rs3Var22.k;
                                        if (measuredHeight != ls3Var.a) {
                                            rs3Var22.k = ls3.a(ls3Var, measuredHeight, Build.VERSION.SDK_INT >= 30 ? view.getRootWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).bottom : view.getRootWindowInsets().getStableInsetBottom(), false, 4);
                                            Iterator it = rs3Var22.a.iterator();
                                            while (it.hasNext()) {
                                                ((ms3) it.next()).u(rs3Var22.k);
                                            }
                                            break;
                                        }
                                        break;
                                    default:
                                        int measuredHeight2 = view.getMeasuredHeight();
                                        int measuredHeight3 = view.getMeasuredHeight();
                                        rs3 rs3Var3 = rs3Var2;
                                        ls3 ls3Var2 = rs3Var3.j;
                                        if (measuredHeight3 != ls3Var2.a) {
                                            rs3Var3.j = ls3.a(ls3Var2, measuredHeight2, Build.VERSION.SDK_INT >= 30 ? view.getRootWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).top : view.getRootWindowInsets().getStableInsetTop(), false, 4);
                                            Iterator it2 = rs3Var3.a.iterator();
                                            while (it2.hasNext()) {
                                                ((ms3) it2.next()).D(rs3Var3.j);
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                }
            }
        });
        final int i2 = 1;
        this.f = ez3.O(3, new s16(this) { // from class: os3
            public final /* synthetic */ rs3 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        final rs3 rs3Var = this.b;
                        final int i22 = 1;
                        return new View.OnLayoutChangeListener() { // from class: ps3
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i32, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                                switch (i22) {
                                    case 0:
                                        int measuredHeight = view.getMeasuredHeight();
                                        rs3 rs3Var22 = rs3Var;
                                        ls3 ls3Var = rs3Var22.k;
                                        if (measuredHeight != ls3Var.a) {
                                            rs3Var22.k = ls3.a(ls3Var, measuredHeight, Build.VERSION.SDK_INT >= 30 ? view.getRootWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).bottom : view.getRootWindowInsets().getStableInsetBottom(), false, 4);
                                            Iterator it = rs3Var22.a.iterator();
                                            while (it.hasNext()) {
                                                ((ms3) it.next()).u(rs3Var22.k);
                                            }
                                            break;
                                        }
                                        break;
                                    default:
                                        int measuredHeight2 = view.getMeasuredHeight();
                                        int measuredHeight3 = view.getMeasuredHeight();
                                        rs3 rs3Var3 = rs3Var;
                                        ls3 ls3Var2 = rs3Var3.j;
                                        if (measuredHeight3 != ls3Var2.a) {
                                            rs3Var3.j = ls3.a(ls3Var2, measuredHeight2, Build.VERSION.SDK_INT >= 30 ? view.getRootWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).top : view.getRootWindowInsets().getStableInsetTop(), false, 4);
                                            Iterator it2 = rs3Var3.a.iterator();
                                            while (it2.hasNext()) {
                                                ((ms3) it2.next()).D(rs3Var3.j);
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                    default:
                        final rs3 rs3Var2 = this.b;
                        final int i3 = 0;
                        return new View.OnLayoutChangeListener() { // from class: ps3
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i32, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                                switch (i3) {
                                    case 0:
                                        int measuredHeight = view.getMeasuredHeight();
                                        rs3 rs3Var22 = rs3Var2;
                                        ls3 ls3Var = rs3Var22.k;
                                        if (measuredHeight != ls3Var.a) {
                                            rs3Var22.k = ls3.a(ls3Var, measuredHeight, Build.VERSION.SDK_INT >= 30 ? view.getRootWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).bottom : view.getRootWindowInsets().getStableInsetBottom(), false, 4);
                                            Iterator it = rs3Var22.a.iterator();
                                            while (it.hasNext()) {
                                                ((ms3) it.next()).u(rs3Var22.k);
                                            }
                                            break;
                                        }
                                        break;
                                    default:
                                        int measuredHeight2 = view.getMeasuredHeight();
                                        int measuredHeight3 = view.getMeasuredHeight();
                                        rs3 rs3Var3 = rs3Var2;
                                        ls3 ls3Var2 = rs3Var3.j;
                                        if (measuredHeight3 != ls3Var2.a) {
                                            rs3Var3.j = ls3.a(ls3Var2, measuredHeight2, Build.VERSION.SDK_INT >= 30 ? view.getRootWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).top : view.getRootWindowInsets().getStableInsetTop(), false, 4);
                                            Iterator it2 = rs3Var3.a.iterator();
                                            while (it2.hasNext()) {
                                                ((ms3) it2.next()).D(rs3Var3.j);
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                }
            }
        });
        t13 t13Var = new t13(10);
        this.h = t13Var;
        this.i = new t13(10);
        this.j = new ls3();
        this.k = new ls3();
        t13Var.invoke(true);
    }

    public final void a(boolean z) {
        View view;
        int i = 0;
        boolean z2 = this.g;
        if (z2 == z || this.b != null) {
            this.h.invoke(Boolean.valueOf(z2));
            return;
        }
        this.j = ls3.a(this.j, 0, 0, z, 3);
        ls3 ls3VarA = ls3.a(this.k, 0, 0, z, 3);
        this.k = ls3VarA;
        this.g = z;
        View view2 = this.c;
        if (view2 == null || (view = this.d) == null) {
            return;
        }
        boolean z3 = this.j.c;
        int i2 = z3 ? 1 : -1;
        boolean z4 = ls3VarA.c;
        int i3 = !z4 ? 1 : -1;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        int iB = this.j.b();
        float f = iB * i2;
        ks3 ks3Var = new ks3(z3, iB, i2, f, view2.getY(), this.j.b);
        int iB2 = this.k.b();
        float f2 = iB2 * i3;
        ks3 ks3Var2 = new ks3(z4, iB2, i3, f2, view.getY(), this.k.b);
        Property property = View.ALPHA;
        Float fValueOf = Float.valueOf(0.0f);
        if (!z3) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
        Float fValueOf2 = Float.valueOf(1.0f);
        if (!z3) {
            fValueOf2 = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fFloatValue, fValueOf2 != null ? fValueOf2.floatValue() : 0.0f);
        Property property2 = View.Y;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property2, view2.getY(), view2.getY() + f);
        Float fValueOf3 = Float.valueOf(0.0f);
        if (!z4) {
            fValueOf3 = null;
        }
        float fFloatValue2 = fValueOf3 != null ? fValueOf3.floatValue() : 1.0f;
        Float fValueOf4 = Float.valueOf(1.0f);
        if (!z4) {
            fValueOf4 = null;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fFloatValue2, fValueOf4 != null ? fValueOf4.floatValue() : 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, view.getY(), view.getY() + f2);
        LinkedHashSet linkedHashSet = this.a;
        ArrayList arrayList = new ArrayList(q23.H(linkedHashSet, 10));
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((ms3) it.next()).H(ks3Var, ks3Var2));
        }
        ArrayList arrayListI = q23.I(arrayList);
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(objectAnimatorOfFloat);
        lg7VarC.add(objectAnimatorOfFloat2);
        lg7VarC.add(objectAnimatorOfFloat3);
        lg7VarC.add(objectAnimatorOfFloat4);
        lg7VarC.addAll(arrayListI);
        animatorSet.playTogether(hwf.a(lg7VarC));
        animatorSet.addListener(new qs3(this, this.g, i));
        animatorSet.start();
        this.b = animatorSet;
    }
}
