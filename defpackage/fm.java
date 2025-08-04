package defpackage;

import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.google.android.material.appbar.AppBarLayout$Behavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class fm extends LinearLayout implements jt3 {
    public static final int R0 = kvb.Widget_Design_AppBarLayout;
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public WeakReference F0;
    public final boolean G0;
    public ValueAnimator H0;
    public final ValueAnimator.AnimatorUpdateListener I0;
    public final ArrayList J0;
    public final long K0;
    public final TimeInterpolator L0;
    public int[] M0;
    public Drawable N0;
    public Integer O0;
    public final float P0;
    public AppBarLayout$Behavior Q0;
    public int a;
    public int b;
    public int c;
    public int o;
    public boolean w0;
    public int x0;
    public nsf y0;
    public ArrayList z0;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Illegal instructions before constructor call */
    public fm(Context context) {
        Integer numValueOf;
        int i = 0;
        int i2 = wlb.appBarLayoutStyle;
        int i3 = R0;
        super(tw7.a(context, null, i2, i3), null, i2);
        this.b = -1;
        this.c = -1;
        this.o = -1;
        this.x0 = 0;
        this.J0 = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayD = she.d(context3, null, xs7.x, i2, i3, new int[0]);
        try {
            if (typedArrayD.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayD.getResourceId(0, 0)));
            }
            typedArrayD.recycle();
            TypedArray typedArrayD2 = she.d(context2, null, xvb.AppBarLayout, i2, i3, new int[0]);
            Drawable drawable = typedArrayD2.getDrawable(xvb.AppBarLayout_android_background);
            WeakHashMap weakHashMap = eaf.a;
            setBackground(drawable);
            final ColorStateList colorStateListI = wx3.i(context2, typedArrayD2, xvb.AppBarLayout_liftOnScrollColor);
            this.G0 = colorStateListI != null;
            final ColorStateList colorStateListN = js.n(getBackground());
            if (colorStateListN != null) {
                final lw7 lw7Var = new lw7();
                lw7Var.l(colorStateListN);
                if (colorStateListI != null) {
                    Context context4 = getContext();
                    TypedValue typedValueD = bm3.D(context4, wlb.colorSurface);
                    if (typedValueD != null) {
                        int i4 = typedValueD.resourceId;
                        numValueOf = Integer.valueOf(i4 != 0 ? hq3.a(context4, i4) : typedValueD.data);
                    } else {
                        numValueOf = null;
                    }
                    final Integer num = numValueOf;
                    this.I0 = new ValueAnimator.AnimatorUpdateListener() { // from class: xl
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num2;
                            fm fmVar = this.a;
                            fmVar.getClass();
                            int iC = vx3.C(colorStateListN.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue(), colorStateListI.getDefaultColor());
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iC);
                            lw7 lw7Var2 = lw7Var;
                            lw7Var2.l(colorStateListValueOf);
                            if (fmVar.N0 != null && (num2 = fmVar.O0) != null && num2.equals(num)) {
                                um4.g(fmVar.N0, iC);
                            }
                            ArrayList arrayList = fmVar.J0;
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                hr1.r(it.next());
                                if (lw7Var2.a.c != null) {
                                    throw null;
                                }
                            }
                        }
                    };
                    setBackground(lw7Var);
                } else {
                    lw7Var.j(context2);
                    this.I0 = new yl(this, i, lw7Var);
                    setBackground(lw7Var);
                }
            }
            this.K0 = ct0.H(wlb.motionDurationMedium2, getResources().getInteger(krb.app_bar_elevation_anim_duration), context2);
            this.L0 = ct0.I(context2, wlb.motionEasingStandardInterpolator, og.a);
            if (typedArrayD2.hasValue(xvb.AppBarLayout_expanded)) {
                f(typedArrayD2.getBoolean(xvb.AppBarLayout_expanded, false), false, false);
            }
            if (typedArrayD2.hasValue(xvb.AppBarLayout_elevation)) {
                xs7.O(this, typedArrayD2.getDimensionPixelSize(xvb.AppBarLayout_elevation, 0));
            }
            if (typedArrayD2.hasValue(xvb.AppBarLayout_android_keyboardNavigationCluster)) {
                setKeyboardNavigationCluster(typedArrayD2.getBoolean(xvb.AppBarLayout_android_keyboardNavigationCluster, false));
            }
            if (typedArrayD2.hasValue(xvb.AppBarLayout_android_touchscreenBlocksFocus)) {
                setTouchscreenBlocksFocus(typedArrayD2.getBoolean(xvb.AppBarLayout_android_touchscreenBlocksFocus, false));
            }
            this.P0 = getResources().getDimension(vmb.design_appbar_elevation);
            this.D0 = typedArrayD2.getBoolean(xvb.AppBarLayout_liftOnScroll, false);
            this.E0 = typedArrayD2.getResourceId(xvb.AppBarLayout_liftOnScrollTargetViewId, -1);
            setStatusBarForeground(typedArrayD2.getDrawable(xvb.AppBarLayout_statusBarForeground));
            typedArrayD2.recycle();
            t9f.u(this, new mod(2, this));
        } catch (Throwable th) {
            typedArrayD.recycle();
            throw th;
        }
    }

    public static dm c(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            dm dmVar = new dm((LinearLayout.LayoutParams) layoutParams);
            dmVar.a = 1;
            return dmVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            dm dmVar2 = new dm((ViewGroup.MarginLayoutParams) layoutParams);
            dmVar2.a = 1;
            return dmVar2;
        }
        dm dmVar3 = new dm(layoutParams);
        dmVar3.a = 1;
        return dmVar3;
    }

    public final void a(cm cmVar) {
        if (this.z0 == null) {
            this.z0 = new ArrayList();
        }
        if (cmVar == null || this.z0.contains(cmVar)) {
            return;
        }
        this.z0.add(cmVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dm generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        dm dmVar = new dm(context, attributeSet);
        dmVar.a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xvb.AppBarLayout_Layout);
        dmVar.a = typedArrayObtainStyledAttributes.getInt(xvb.AppBarLayout_Layout_layout_scrollFlags, 0);
        dmVar.b = typedArrayObtainStyledAttributes.getInt(xvb.AppBarLayout_Layout_layout_scrollEffect, 0) != 1 ? null : new mn(1);
        if (typedArrayObtainStyledAttributes.hasValue(xvb.AppBarLayout_Layout_layout_scrollInterpolator)) {
            dmVar.c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(xvb.AppBarLayout_Layout_layout_scrollInterpolator, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return dmVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof dm;
    }

    public final void d() {
        AppBarLayout$Behavior appBarLayout$Behavior = this.Q0;
        bm bmVarI = (appBarLayout$Behavior == null || this.b == -1 || this.x0 != 0) ? null : appBarLayout$Behavior.I(z.b, this);
        this.b = -1;
        this.c = -1;
        this.o = -1;
        if (bmVarI != null) {
            AppBarLayout$Behavior appBarLayout$Behavior2 = this.Q0;
            if (appBarLayout$Behavior2.m != null) {
                return;
            }
            appBarLayout$Behavior2.m = bmVarI;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.N0 == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.a);
        this.N0.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.N0;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final void e(int i) {
        this.a = i;
        if (!willNotDraw()) {
            WeakHashMap weakHashMap = eaf.a;
            postInvalidateOnAnimation();
        }
        ArrayList arrayList = this.z0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                cm cmVar = (cm) this.z0.get(i2);
                if (cmVar != null) {
                    cmVar.U(this, i);
                }
            }
        }
    }

    public final void f(boolean z, boolean z2, boolean z3) {
        this.x0 = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    public final boolean g(boolean z) {
        if (!(!this.A0) || this.C0 == z) {
            return false;
        }
        this.C0 = z;
        refreshDrawableState();
        if (!(getBackground() instanceof lw7)) {
            return true;
        }
        if (this.G0) {
            j(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
            return true;
        }
        if (!this.D0) {
            return true;
        }
        float f = this.P0;
        j(z ? 0.0f : f, z ? f : 0.0f);
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new dm(-1, -2);
    }

    public kt3 getBehavior() {
        AppBarLayout$Behavior appBarLayout$Behavior = new AppBarLayout$Behavior();
        this.Q0 = appBarLayout$Behavior;
        return appBarLayout$Behavior;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getDownNestedPreScrollRange() {
        /*
            r11 = this;
            r0 = 5
            r1 = 8
            int r2 = r11.c
            r3 = -1
            if (r2 == r3) goto L9
            return r2
        L9:
            int r2 = r11.getChildCount()
            int r2 = r2 + (-1)
            r4 = 0
            r5 = r4
        L11:
            if (r2 < 0) goto L68
            android.view.View r6 = r11.getChildAt(r2)
            int r7 = r6.getVisibility()
            if (r7 != r1) goto L1e
            goto L66
        L1e:
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            dm r7 = (defpackage.dm) r7
            int r8 = r6.getMeasuredHeight()
            int r9 = r7.a
            r10 = r9 & 5
            if (r10 != r0) goto L63
            int r10 = r7.topMargin
            int r7 = r7.bottomMargin
            int r10 = r10 + r7
            r7 = r9 & 8
            if (r7 == 0) goto L3f
            java.util.WeakHashMap r7 = defpackage.eaf.a
            int r7 = r6.getMinimumHeight()
        L3d:
            int r7 = r7 + r10
            goto L4e
        L3f:
            r7 = r9 & 2
            if (r7 == 0) goto L4c
            java.util.WeakHashMap r7 = defpackage.eaf.a
            int r7 = r6.getMinimumHeight()
            int r7 = r8 - r7
            goto L3d
        L4c:
            int r7 = r10 + r8
        L4e:
            if (r2 != 0) goto L61
            java.util.WeakHashMap r9 = defpackage.eaf.a
            boolean r6 = r6.getFitsSystemWindows()
            if (r6 == 0) goto L61
            int r6 = r11.getTopInset()
            int r8 = r8 - r6
            int r7 = java.lang.Math.min(r7, r8)
        L61:
            int r5 = r5 + r7
            goto L66
        L63:
            if (r5 <= 0) goto L66
            goto L68
        L66:
            int r2 = r2 + r3
            goto L11
        L68:
            int r0 = java.lang.Math.max(r4, r5)
            r11.c = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm.getDownNestedPreScrollRange():int");
    }

    public int getDownNestedScrollRange() {
        int i = this.o;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                dm dmVar = (dm) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) dmVar).topMargin + ((LinearLayout.LayoutParams) dmVar).bottomMargin + childAt.getMeasuredHeight();
                int i3 = dmVar.a;
                if ((i3 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i3 & 2) != 0) {
                    WeakHashMap weakHashMap = eaf.a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
            i2++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.o = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.E0;
    }

    public lw7 getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof lw7) {
            return (lw7) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = eaf.a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.x0;
    }

    public Drawable getStatusBarForeground() {
        return this.N0;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        nsf nsfVar = this.y0;
        if (nsfVar != null) {
            return nsfVar.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.b;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                dm dmVar = (dm) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = dmVar.a;
                if ((i3 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) dmVar).topMargin + ((LinearLayout.LayoutParams) dmVar).bottomMargin + minimumHeight;
                if (i2 == 0) {
                    WeakHashMap weakHashMap = eaf.a;
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= getTopInset();
                    }
                }
                minimumHeight = topInset;
                if ((i3 & 2) != 0) {
                    WeakHashMap weakHashMap2 = eaf.a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
            i2++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final boolean h(View view) {
        int i;
        if (this.F0 == null && (i = this.E0) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.E0);
            }
            if (viewFindViewById != null) {
                this.F0 = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.F0;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    public final boolean i() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        WeakHashMap weakHashMap = eaf.a;
        return !childAt.getFitsSystemWindows();
    }

    public final void j(float f, float f2) {
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        this.H0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.K0);
        this.H0.setInterpolator(this.L0);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.I0;
        if (animatorUpdateListener != null) {
            this.H0.addUpdateListener(animatorUpdateListener);
        }
        this.H0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof lw7) {
            ez3.Z(this, (lw7) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        if (this.M0 == null) {
            this.M0 = new int[4];
        }
        int[] iArr = this.M0;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.B0;
        int i2 = wlb.state_liftable;
        if (!z) {
            i2 = -i2;
        }
        iArr[0] = i2;
        iArr[1] = (z && this.C0) ? wlb.state_lifted : -wlb.state_lifted;
        int i3 = wlb.state_collapsible;
        if (!z) {
            i3 = -i3;
        }
        iArr[2] = i3;
        iArr[3] = (z && this.C0) ? wlb.state_collapsed : -wlb.state_collapsed;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.F0;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.F0 = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = true;
        super.onLayout(z, i, i2, i3, i4);
        WeakHashMap weakHashMap = eaf.a;
        if (getFitsSystemWindows() && i()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                getChildAt(childCount).offsetTopAndBottom(topInset);
            }
        }
        d();
        this.w0 = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            }
            if (((dm) getChildAt(i5).getLayoutParams()).c != null) {
                this.w0 = true;
                break;
            }
            i5++;
        }
        Drawable drawable = this.N0;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.A0) {
            return;
        }
        if (!this.D0) {
            int childCount3 = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount3) {
                    z2 = false;
                    break;
                }
                int i7 = ((dm) getChildAt(i6).getLayoutParams()).a;
                if ((i7 & 1) == 1 && (i7 & 10) != 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        if (this.B0 != z2) {
            this.B0 = z2;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = eaf.a;
            if (getFitsSystemWindows() && i()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = xy6.j(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i2));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        d();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof lw7) {
            ((lw7) background).k(f);
        }
    }

    public void setExpanded(boolean z) {
        WeakHashMap weakHashMap = eaf.a;
        f(z, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z) {
        this.D0 = z;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.E0 = -1;
        if (view != null) {
            this.F0 = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.F0;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.F0 = null;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.E0 = i;
        WeakReference weakReference = this.F0;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.F0 = null;
    }

    public void setLiftableOverrideEnabled(boolean z) {
        this.A0 = z;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.N0;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.N0 = drawableMutate;
            if (drawableMutate instanceof lw7) {
                numValueOf = Integer.valueOf(((lw7) drawableMutate).J0);
            } else {
                ColorStateList colorStateListN = js.n(drawableMutate);
                if (colorStateListN != null) {
                    numValueOf = Integer.valueOf(colorStateListN.getDefaultColor());
                }
            }
            this.O0 = numValueOf;
            Drawable drawable3 = this.N0;
            boolean z = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.N0.setState(getDrawableState());
                }
                Drawable drawable4 = this.N0;
                WeakHashMap weakHashMap = eaf.a;
                vm4.b(drawable4, getLayoutDirection());
                this.N0.setVisible(getVisibility() == 0, false);
                this.N0.setCallback(this);
            }
            if (this.N0 != null && getTopInset() > 0) {
                z = true;
            }
            setWillNotDraw(!z);
            WeakHashMap weakHashMap2 = eaf.a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(am7.n(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        xs7.O(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.N0;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.N0;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new dm(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }
}
