package com.google.android.material.sidesheet;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.a0;
import defpackage.a24;
import defpackage.bfd;
import defpackage.bq0;
import defpackage.buf;
import defpackage.ead;
import defpackage.eaf;
import defpackage.g4;
import defpackage.gd0;
import defpackage.ha7;
import defpackage.hc0;
import defpackage.hr1;
import defpackage.iaf;
import defpackage.kt3;
import defpackage.kvb;
import defpackage.l6;
import defpackage.lw7;
import defpackage.n30;
import defpackage.nt3;
import defpackage.og;
import defpackage.p85;
import defpackage.qw7;
import defpackage.rf0;
import defpackage.rw7;
import defpackage.sv7;
import defpackage.t9f;
import defpackage.wn6;
import defpackage.wsb;
import defpackage.wx3;
import defpackage.xvb;
import defpackage.y9f;
import defpackage.yp0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends kt3 implements sv7 {
    public static final int x = wsb.side_sheet_accessibility_pane_title;
    public static final int y = kvb.Widget_Material3_SideSheet;
    public a24 a;
    public final lw7 b;
    public final ColorStateList c;
    public final ead d;
    public final bq0 e;
    public final float f;
    public final boolean g;
    public int h;
    public iaf i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public WeakReference p;
    public WeakReference q;
    public final int r;
    public VelocityTracker s;
    public rw7 t;
    public int u;
    public final LinkedHashSet v;
    public final yp0 w;

    public SideSheetBehavior() {
        this.e = new bq0(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new yp0(1, this);
    }

    public final void A(int i, View view, boolean z) {
        int iE;
        if (i == 3) {
            iE = this.a.E();
        } else {
            if (i != 5) {
                throw new IllegalArgumentException(wn6.h(i, "Invalid state to get outer edge offset: "));
            }
            iE = this.a.G();
        }
        iaf iafVar = this.i;
        if (iafVar == null || (!z ? iafVar.p(view, iE, view.getTop()) : iafVar.n(iE, view.getTop()))) {
            y(i);
        } else {
            y(2);
            this.e.b(i);
        }
    }

    public final void B() {
        View view;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        eaf.h(view, 262144);
        eaf.e(view, 0);
        eaf.h(view, 1048576);
        eaf.e(view, 0);
        int i = 5;
        if (this.h != 5) {
            eaf.i(view, g4.j, new hc0(i, 9, this));
        }
        int i2 = 3;
        if (this.h != 3) {
            eaf.i(view, g4.h, new hc0(i2, 9, this));
        }
    }

    @Override // defpackage.sv7
    public final void a() {
        int i;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        rw7 rw7Var = this.t;
        if (rw7Var == null) {
            return;
        }
        gd0 gd0Var = rw7Var.f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        rw7Var.f = null;
        int i2 = 5;
        if (gd0Var == null || Build.VERSION.SDK_INT < 34) {
            x(5);
            return;
        }
        a24 a24Var = this.a;
        if (a24Var != null && a24Var.O() != 0) {
            i2 = 3;
        }
        l6 l6Var = new l6(9, this);
        WeakReference weakReference = this.q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iC = this.a.C(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: afd
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.a.a.g0(marginLayoutParams, og.c(iC, valueAnimator.getAnimatedFraction(), 0));
                    view.requestLayout();
                }
            };
        }
        boolean z = gd0Var.d == 0;
        WeakHashMap weakHashMap = eaf.a;
        View view2 = rw7Var.b;
        boolean z2 = (Gravity.getAbsoluteGravity(i2, view2.getLayoutDirection()) & 3) == 3;
        float scaleX = view2.getScaleX() * view2.getWidth();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i = z2 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i = 0;
        }
        float f = scaleX + i;
        Property property = View.TRANSLATION_X;
        if (z2) {
            f = -f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, f);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new p85());
        objectAnimatorOfFloat.setDuration(og.c(rw7Var.c, gd0Var.c, rw7Var.d));
        objectAnimatorOfFloat.addListener(new qw7(rw7Var, z, i2));
        objectAnimatorOfFloat.addListener(l6Var);
        objectAnimatorOfFloat.start();
    }

    @Override // defpackage.sv7
    public final void b(gd0 gd0Var) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        rw7 rw7Var = this.t;
        if (rw7Var == null) {
            return;
        }
        a24 a24Var = this.a;
        int i = 5;
        if (a24Var != null && a24Var.O() != 0) {
            i = 3;
        }
        gd0 gd0Var2 = rw7Var.f;
        rw7Var.f = gd0Var;
        if (gd0Var2 != null) {
            rw7Var.a(gd0Var.c, gd0Var.d == 0, i);
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.p.get();
        WeakReference weakReference2 = this.q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.a.g0(marginLayoutParams, (int) ((view.getScaleX() * this.l) + this.o));
        view2.requestLayout();
    }

    @Override // defpackage.sv7
    public final void c(gd0 gd0Var) {
        rw7 rw7Var = this.t;
        if (rw7Var == null) {
            return;
        }
        rw7Var.f = gd0Var;
    }

    @Override // defpackage.sv7
    public final void d() {
        rw7 rw7Var = this.t;
        if (rw7Var == null) {
            return;
        }
        gd0 gd0Var = rw7Var.f;
        rw7Var.f = null;
        if (gd0Var == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        View view = rw7Var.b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(rw7Var.e);
        animatorSet.start();
    }

    @Override // defpackage.kt3
    public final void g(nt3 nt3Var) {
        this.p = null;
        this.i = null;
        this.t = null;
    }

    @Override // defpackage.kt3
    public final void j() {
        this.p = null;
        this.i = null;
        this.t = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    @Override // defpackage.kt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.MotionEvent r5) {
        /*
            r2 = this;
            boolean r3 = r4.isShown()
            r0 = 1
            r1 = 0
            if (r3 != 0) goto L12
            java.util.WeakHashMap r3 = defpackage.eaf.a
            java.lang.CharSequence r3 = defpackage.y9f.b(r4)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            if (r3 == 0) goto L5c
        L12:
            boolean r3 = r2.g
            if (r3 == 0) goto L5c
            int r3 = r5.getActionMasked()
            if (r3 != 0) goto L26
            android.view.VelocityTracker r4 = r2.s
            if (r4 == 0) goto L26
            r4.recycle()
            r4 = 0
            r2.s = r4
        L26:
            android.view.VelocityTracker r4 = r2.s
            if (r4 != 0) goto L30
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r2.s = r4
        L30:
            android.view.VelocityTracker r4 = r2.s
            r4.addMovement(r5)
            if (r3 == 0) goto L44
            if (r3 == r0) goto L3d
            r4 = 3
            if (r3 == r4) goto L3d
            goto L4b
        L3d:
            boolean r3 = r2.j
            if (r3 == 0) goto L4b
            r2.j = r1
            return r1
        L44:
            float r3 = r5.getX()
            int r3 = (int) r3
            r2.u = r3
        L4b:
            boolean r3 = r2.j
            if (r3 != 0) goto L5a
            iaf r2 = r2.i
            if (r2 == 0) goto L5a
            boolean r2 = r2.o(r5)
            if (r2 == 0) goto L5a
            goto L5b
        L5a:
            r0 = r1
        L5b:
            return r0
        L5c:
            r2.j = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.k(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // defpackage.kt3
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        View view2;
        View view3;
        int i2;
        View viewFindViewById;
        int iJ = 0;
        int i3 = 1;
        lw7 lw7Var = this.b;
        WeakHashMap weakHashMap = eaf.a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.p == null) {
            this.p = new WeakReference(view);
            this.t = new rw7(view);
            if (lw7Var != null) {
                view.setBackground(lw7Var);
                float fI = this.f;
                if (fI == -1.0f) {
                    fI = t9f.i(view);
                }
                lw7Var.k(fI);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    t9f.q(view, colorStateList);
                }
            }
            int i4 = this.h == 5 ? 4 : 0;
            if (view.getVisibility() != i4) {
                view.setVisibility(i4);
            }
            B();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (y9f.b(view) == null) {
                eaf.k(view, view.getResources().getString(x));
            }
        }
        int i5 = Gravity.getAbsoluteGravity(((nt3) view.getLayoutParams()).c, i) == 3 ? 1 : 0;
        a24 a24Var = this.a;
        if (a24Var == null || a24Var.O() != i5) {
            ead eadVar = this.d;
            nt3 nt3Var = null;
            if (i5 == 0) {
                this.a = new ha7(this, i3);
                if (eadVar != null) {
                    WeakReference weakReference = this.p;
                    if (weakReference != null && (view3 = (View) weakReference.get()) != null && (view3.getLayoutParams() instanceof nt3)) {
                        nt3Var = (nt3) view3.getLayoutParams();
                    }
                    if (nt3Var == null || ((ViewGroup.MarginLayoutParams) nt3Var).rightMargin <= 0) {
                        buf bufVarE = eadVar.e();
                        bufVarE.f = new a0(0.0f);
                        bufVarE.g = new a0(0.0f);
                        ead eadVarC = bufVarE.c();
                        if (lw7Var != null) {
                            lw7Var.setShapeAppearanceModel(eadVarC);
                        }
                    }
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalArgumentException(rf0.f(i5, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                }
                this.a = new ha7(this, iJ);
                if (eadVar != null) {
                    WeakReference weakReference2 = this.p;
                    if (weakReference2 != null && (view2 = (View) weakReference2.get()) != null && (view2.getLayoutParams() instanceof nt3)) {
                        nt3Var = (nt3) view2.getLayoutParams();
                    }
                    if (nt3Var == null || ((ViewGroup.MarginLayoutParams) nt3Var).leftMargin <= 0) {
                        buf bufVarE2 = eadVar.e();
                        bufVarE2.e = new a0(0.0f);
                        bufVarE2.h = new a0(0.0f);
                        ead eadVarC2 = bufVarE2.c();
                        if (lw7Var != null) {
                            lw7Var.setShapeAppearanceModel(eadVarC2);
                        }
                    }
                }
            }
        }
        if (this.i == null) {
            this.i = new iaf(coordinatorLayout.getContext(), coordinatorLayout, this.w);
        }
        int iJ2 = this.a.J(view);
        coordinatorLayout.p(view, i);
        this.m = coordinatorLayout.getWidth();
        this.n = this.a.N(coordinatorLayout);
        this.l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.o = marginLayoutParams != null ? this.a.f(marginLayoutParams) : 0;
        int i6 = this.h;
        if (i6 == 1 || i6 == 2) {
            iJ = iJ2 - this.a.J(view);
        } else if (i6 != 3) {
            if (i6 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.h);
            }
            iJ = this.a.G();
        }
        view.offsetLeftAndRight(iJ);
        if (this.q == null && (i2 = this.r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i2)) != null) {
            this.q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            hr1.r(it.next());
        }
        return true;
    }

    @Override // defpackage.kt3
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.kt3
    public final void r(View view, Parcelable parcelable) {
        int i = ((bfd) parcelable).c;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.h = i;
    }

    @Override // defpackage.kt3
    public final Parcelable s(View view) {
        return new bfd(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // defpackage.kt3
    public final boolean w(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (z()) {
            this.i.i(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (z() && actionMasked == 2 && !this.j && z()) {
            float fAbs = Math.abs(this.u - motionEvent.getX());
            iaf iafVar = this.i;
            if (fAbs > iafVar.b) {
                iafVar.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.j;
    }

    public final void x(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(wn6.l(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            y(i);
            return;
        }
        View view = (View) this.p.get();
        n30 n30Var = new n30(i, 16, this);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = eaf.a;
            if (view.isAttachedToWindow()) {
                view.post(n30Var);
                return;
            }
        }
        n30Var.run();
    }

    public final void y(int i) {
        View view;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.h == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.v.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
        B();
    }

    public final boolean z() {
        return this.i != null && (this.g || this.h == 1);
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.e = new bq0(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new yp0(1, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xvb.SideSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(xvb.SideSheetBehavior_Layout_backgroundTint)) {
            this.c = wx3.i(context, typedArrayObtainStyledAttributes, xvb.SideSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.SideSheetBehavior_Layout_shapeAppearance)) {
            this.d = ead.b(context, attributeSet, 0, y).c();
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.SideSheetBehavior_Layout_coplanarSiblingViewId)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(xvb.SideSheetBehavior_Layout_coplanarSiblingViewId, -1);
            this.r = resourceId;
            WeakReference weakReference = this.q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.q = null;
            WeakReference weakReference2 = this.p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = eaf.a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        ead eadVar = this.d;
        if (eadVar != null) {
            lw7 lw7Var = new lw7(eadVar);
            this.b = lw7Var;
            lw7Var.j(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.b.l(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        this.f = typedArrayObtainStyledAttributes.getDimension(xvb.SideSheetBehavior_Layout_android_elevation, -1.0f);
        this.g = typedArrayObtainStyledAttributes.getBoolean(xvb.SideSheetBehavior_Layout_behavior_draggable, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
