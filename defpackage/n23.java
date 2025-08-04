package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class n23 extends FrameLayout {
    public static final int X0 = kvb.Widget_Design_CollapsingToolbar;
    public int A0;
    public final Rect B0;
    public final j23 C0;
    public final zs4 D0;
    public boolean E0;
    public boolean F0;
    public Drawable G0;
    public Drawable H0;
    public int I0;
    public boolean J0;
    public ValueAnimator K0;
    public long L0;
    public final TimeInterpolator M0;
    public final TimeInterpolator N0;
    public int O0;
    public l23 P0;
    public int Q0;
    public int R0;
    public nsf S0;
    public int T0;
    public boolean U0;
    public int V0;
    public boolean W0;
    public boolean a;
    public final int b;
    public ViewGroup c;
    public View o;
    public View w0;
    public int x0;
    public int y0;
    public int z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public n23(Context context) {
        int i;
        ColorStateList colorStateListI;
        ColorStateList colorStateListI2;
        int i2 = wlb.collapsingToolbarLayoutStyle;
        int i3 = X0;
        super(tw7.a(context, null, i2, i3), null, i2);
        this.a = true;
        this.B0 = new Rect();
        this.O0 = -1;
        this.T0 = 0;
        this.V0 = 0;
        Context context2 = getContext();
        j23 j23Var = new j23(this);
        this.C0 = j23Var;
        j23Var.W = og.e;
        j23Var.i(false);
        j23Var.J = false;
        this.D0 = new zs4(context2);
        int[] iArr = xvb.CollapsingToolbarLayout;
        she.a(context2, null, i2, i3);
        she.b(context2, null, iArr, i2, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, iArr, i2, i3);
        int i4 = typedArrayObtainStyledAttributes.getInt(xvb.CollapsingToolbarLayout_expandedTitleGravity, 8388691);
        if (j23Var.j != i4) {
            j23Var.j = i4;
            j23Var.i(false);
        }
        j23Var.l(typedArrayObtainStyledAttributes.getInt(xvb.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.A0 = dimensionPixelSize;
        this.z0 = dimensionPixelSize;
        this.y0 = dimensionPixelSize;
        this.x0 = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.z0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.E0 = typedArrayObtainStyledAttributes.getBoolean(xvb.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayObtainStyledAttributes.getText(xvb.CollapsingToolbarLayout_title));
        j23Var.n(kvb.TextAppearance_Design_CollapsingToolbar_Expanded);
        j23Var.k(qvb.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            j23Var.n(typedArrayObtainStyledAttributes.getResourceId(xvb.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            j23Var.k(typedArrayObtainStyledAttributes.getResourceId(xvb.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_titleTextEllipsize)) {
            int i5 = typedArrayObtainStyledAttributes.getInt(xvb.CollapsingToolbarLayout_titleTextEllipsize, -1);
            setTitleEllipsize(i5 != 0 ? i5 != 1 ? i5 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START);
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_expandedTitleTextColor) && j23Var.n != (colorStateListI2 = wx3.i(context2, typedArrayObtainStyledAttributes, xvb.CollapsingToolbarLayout_expandedTitleTextColor))) {
            j23Var.n = colorStateListI2;
            j23Var.i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_collapsedTitleTextColor) && j23Var.o != (colorStateListI = wx3.i(context2, typedArrayObtainStyledAttributes, xvb.CollapsingToolbarLayout_collapsedTitleTextColor))) {
            j23Var.o = colorStateListI;
            j23Var.i(false);
        }
        this.O0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_maxLines) && (i = typedArrayObtainStyledAttributes.getInt(xvb.CollapsingToolbarLayout_maxLines, 1)) != j23Var.n0) {
            j23Var.n0 = i;
            Bitmap bitmap = j23Var.K;
            if (bitmap != null) {
                bitmap.recycle();
                j23Var.K = null;
            }
            j23Var.i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.CollapsingToolbarLayout_titlePositionInterpolator)) {
            j23Var.V = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(xvb.CollapsingToolbarLayout_titlePositionInterpolator, 0));
            j23Var.i(false);
        }
        this.L0 = typedArrayObtainStyledAttributes.getInt(xvb.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        this.M0 = ct0.I(context2, wlb.motionEasingStandardInterpolator, og.c);
        this.N0 = ct0.I(context2, wlb.motionEasingStandardInterpolator, og.d);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(xvb.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(xvb.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(xvb.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.b = typedArrayObtainStyledAttributes.getResourceId(xvb.CollapsingToolbarLayout_toolbarId, -1);
        this.U0 = typedArrayObtainStyledAttributes.getBoolean(xvb.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.W0 = typedArrayObtainStyledAttributes.getBoolean(xvb.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        e3 e3Var = new e3(this);
        WeakHashMap weakHashMap = eaf.a;
        t9f.u(this, e3Var);
    }

    public static gbf b(View view) {
        gbf gbfVar = (gbf) view.getTag(lob.view_offset_helper);
        if (gbfVar != null) {
            return gbfVar;
        }
        gbf gbfVar2 = new gbf(view);
        view.setTag(lob.view_offset_helper, gbfVar2);
        return gbfVar2;
    }

    private int getDefaultContentScrimColorForTitleCollapseFadeMode() throws Resources.NotFoundException {
        Context context = getContext();
        TypedValue typedValueD = bm3.D(context, wlb.colorSurfaceContainer);
        ColorStateList colorStateListValueOf = null;
        if (typedValueD != null) {
            int i = typedValueD.resourceId;
            if (i != 0) {
                colorStateListValueOf = d8.r(context, i);
            } else {
                int i2 = typedValueD.data;
                if (i2 != 0) {
                    colorStateListValueOf = ColorStateList.valueOf(i2);
                }
            }
        }
        if (colorStateListValueOf != null) {
            return colorStateListValueOf.getDefaultColor();
        }
        float dimension = getResources().getDimension(vmb.design_appbar_elevation);
        zs4 zs4Var = this.D0;
        return zs4Var.a(zs4Var.d, dimension);
    }

    public final void a() {
        if (this.a) {
            ViewGroup viewGroup = null;
            this.c = null;
            this.o = null;
            int i = this.b;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.c = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.o = view;
                }
            }
            if (this.c == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.c = viewGroup;
            }
            c();
            this.a = false;
        }
    }

    public final void c() {
        View view;
        if (!this.E0 && (view = this.w0) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.w0);
            }
        }
        if (!this.E0 || this.c == null) {
            return;
        }
        if (this.w0 == null) {
            this.w0 = new View(getContext());
        }
        if (this.w0.getParent() == null) {
            this.c.addView(this.w0, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof k23;
    }

    public final void d() {
        if (this.G0 == null && this.H0 == null) {
            return;
        }
        setScrimsShown(getHeight() + this.Q0 < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.c == null && (drawable = this.G0) != null && this.I0 > 0) {
            drawable.mutate().setAlpha(this.I0);
            this.G0.draw(canvas);
        }
        if (this.E0 && this.F0) {
            ViewGroup viewGroup = this.c;
            j23 j23Var = this.C0;
            if (viewGroup == null || this.G0 == null || this.I0 <= 0 || this.R0 != 1 || j23Var.b >= j23Var.e) {
                j23Var.d(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.G0.getBounds(), Region.Op.DIFFERENCE);
                j23Var.d(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.H0 == null || this.I0 <= 0) {
            return;
        }
        nsf nsfVar = this.S0;
        int iD = nsfVar != null ? nsfVar.d() : 0;
        if (iD > 0) {
            this.H0.setBounds(0, -this.Q0, getWidth(), iD - this.Q0);
            this.H0.mutate().setAlpha(this.I0);
            this.H0.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        View view2;
        Drawable drawable = this.G0;
        if (drawable == null || this.I0 <= 0 || ((view2 = this.o) == null || view2 == this ? view != this.c : view != view2)) {
            z = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.R0 == 1 && view != null && this.E0) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.G0.mutate().setAlpha(this.I0);
            this.G0.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.H0;
        boolean z = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.G0;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        j23 j23Var = this.C0;
        if (j23Var != null) {
            j23Var.R = drawableState;
            ColorStateList colorStateList2 = j23Var.o;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = j23Var.n) != null && colorStateList.isStateful())) {
                j23Var.i(false);
                z = true;
            }
            state |= z;
        }
        if (state) {
            invalidate();
        }
    }

    public final void e(boolean z, int i, int i2, int i3, int i4) {
        View view;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.E0 || (view = this.w0) == null) {
            return;
        }
        WeakHashMap weakHashMap = eaf.a;
        int titleMarginStart = 0;
        boolean z2 = view.isAttachedToWindow() && this.w0.getVisibility() == 0;
        this.F0 = z2;
        if (z2 || z) {
            boolean z3 = getLayoutDirection() == 1;
            View view2 = this.o;
            if (view2 == null) {
                view2 = this.c;
            }
            int height = ((getHeight() - b(view2).b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((k23) view2.getLayoutParams())).bottomMargin;
            View view3 = this.w0;
            ThreadLocal threadLocal = ue4.a;
            int width = view3.getWidth();
            int height2 = view3.getHeight();
            Rect rect = this.B0;
            rect.set(0, 0, width, height2);
            ue4.b(this, view3, rect);
            ViewGroup viewGroup = this.c;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                titleMarginStart = toolbar.getTitleMarginStart();
                titleMarginEnd = toolbar.getTitleMarginEnd();
                titleMarginTop = toolbar.getTitleMarginTop();
                titleMarginBottom = toolbar.getTitleMarginBottom();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                titleMarginStart = toolbar2.getTitleMarginStart();
                titleMarginEnd = toolbar2.getTitleMarginEnd();
                titleMarginTop = toolbar2.getTitleMarginTop();
                titleMarginBottom = toolbar2.getTitleMarginBottom();
            } else {
                titleMarginBottom = 0;
                titleMarginEnd = 0;
                titleMarginTop = 0;
            }
            int i5 = rect.left + (z3 ? titleMarginEnd : titleMarginStart);
            int i6 = rect.top + height + titleMarginTop;
            int i7 = rect.right;
            if (!z3) {
                titleMarginStart = titleMarginEnd;
            }
            int i8 = i7 - titleMarginStart;
            int i9 = (rect.bottom + height) - titleMarginBottom;
            j23 j23Var = this.C0;
            Rect rect2 = j23Var.h;
            if (rect2.left != i5 || rect2.top != i6 || rect2.right != i8 || rect2.bottom != i9) {
                rect2.set(i5, i6, i8, i9);
                j23Var.S = true;
            }
            int i10 = z3 ? this.z0 : this.x0;
            int i11 = rect.top + this.y0;
            int i12 = (i3 - i) - (z3 ? this.x0 : this.z0);
            int i13 = (i4 - i2) - this.A0;
            Rect rect3 = j23Var.g;
            if (rect3.left != i10 || rect3.top != i11 || rect3.right != i12 || rect3.bottom != i13) {
                rect3.set(i10, i11, i12, i13);
                j23Var.S = true;
            }
            j23Var.i(z);
        }
    }

    public final void f() {
        if (this.c != null && this.E0 && TextUtils.isEmpty(this.C0.G)) {
            ViewGroup viewGroup = this.c;
            setTitle(viewGroup instanceof Toolbar ? ((Toolbar) viewGroup).getTitle() : viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new k23(-1, -1);
    }

    public int getCollapsedTitleGravity() {
        return this.C0.k;
    }

    public float getCollapsedTitleTextSize() {
        return this.C0.m;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.C0.w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.G0;
    }

    public int getExpandedTitleGravity() {
        return this.C0.j;
    }

    public int getExpandedTitleMarginBottom() {
        return this.A0;
    }

    public int getExpandedTitleMarginEnd() {
        return this.z0;
    }

    public int getExpandedTitleMarginStart() {
        return this.x0;
    }

    public int getExpandedTitleMarginTop() {
        return this.y0;
    }

    public float getExpandedTitleTextSize() {
        return this.C0.l;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.C0.z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getHyphenationFrequency() {
        return this.C0.q0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.C0.i0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.C0.i0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.C0.i0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.C0.n0;
    }

    public int getScrimAlpha() {
        return this.I0;
    }

    public long getScrimAnimationDuration() {
        return this.L0;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.O0;
        if (i >= 0) {
            return i + this.T0 + this.V0;
        }
        nsf nsfVar = this.S0;
        int iD = nsfVar != null ? nsfVar.d() : 0;
        WeakHashMap weakHashMap = eaf.a;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iD, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.H0;
    }

    public CharSequence getTitle() {
        if (this.E0) {
            return this.C0.G;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.R0;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.C0.V;
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.C0.F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof fm) {
            fm fmVar = (fm) parent;
            if (this.R0 == 1) {
                fmVar.setLiftOnScroll(false);
            }
            WeakHashMap weakHashMap = eaf.a;
            setFitsSystemWindows(fmVar.getFitsSystemWindows());
            if (this.P0 == null) {
                this.P0 = new l23(this);
            }
            fmVar.a(this.P0);
            r9f.c(this);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.C0.h(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        l23 l23Var = this.P0;
        if (l23Var != null && (parent instanceof fm) && (arrayList = ((fm) parent).z0) != null) {
            arrayList.remove(l23Var);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        nsf nsfVar = this.S0;
        if (nsfVar != null) {
            int iD = nsfVar.d();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                WeakHashMap weakHashMap = eaf.a;
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iD) {
                    childAt.offsetTopAndBottom(iD);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            gbf gbfVarB = b(getChildAt(i6));
            View view = gbfVarB.a;
            gbfVarB.b = view.getTop();
            gbfVarB.c = view.getLeft();
        }
        e(false, i, i2, i3, i4);
        f();
        d();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            b(getChildAt(i7)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        int measuredHeight2;
        a();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        nsf nsfVar = this.S0;
        int iD = nsfVar != null ? nsfVar.d() : 0;
        if ((mode == 0 || this.U0) && iD > 0) {
            this.T0 = iD;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, 1073741824));
        }
        if (this.W0) {
            j23 j23Var = this.C0;
            if (j23Var.n0 > 1) {
                f();
                e(true, 0, 0, getMeasuredWidth(), getMeasuredHeight());
                int i3 = j23Var.p;
                if (i3 > 1) {
                    TextPaint textPaint = j23Var.U;
                    textPaint.setTextSize(j23Var.l);
                    textPaint.setTypeface(j23Var.z);
                    textPaint.setLetterSpacing(j23Var.g0);
                    this.V0 = (i3 - 1) * Math.round(textPaint.descent() + (-textPaint.ascent()));
                    super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.V0, 1073741824));
                }
            }
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            View view = this.o;
            if (view == null || view == this) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                setMinimumHeight(measuredHeight);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                measuredHeight2 = view.getMeasuredHeight();
            }
            setMinimumHeight(measuredHeight2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.G0;
        if (drawable != null) {
            ViewGroup viewGroup = this.c;
            if (this.R0 == 1 && viewGroup != null && this.E0) {
                i2 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i, i2);
        }
    }

    public void setCollapsedTitleGravity(int i) {
        this.C0.l(i);
    }

    public void setCollapsedTitleTextAppearance(int i) {
        this.C0.k(i);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        j23 j23Var = this.C0;
        if (j23Var.o != colorStateList) {
            j23Var.o = colorStateList;
            j23Var.i(false);
        }
    }

    public void setCollapsedTitleTextSize(float f) {
        j23 j23Var = this.C0;
        if (j23Var.m != f) {
            j23Var.m = f;
            j23Var.i(false);
        }
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        j23 j23Var = this.C0;
        if (j23Var.m(typeface)) {
            j23Var.i(false);
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.G0;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.G0 = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.c;
                if (this.R0 == 1 && viewGroup != null && this.E0) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.G0.setCallback(this);
                this.G0.setAlpha(this.I0);
            }
            WeakHashMap weakHashMap = eaf.a;
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(gq3.b(getContext(), i));
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        j23 j23Var = this.C0;
        if (j23Var.j != i) {
            j23Var.j = i;
            j23Var.i(false);
        }
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.A0 = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.z0 = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.x0 = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.y0 = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.C0.n(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        j23 j23Var = this.C0;
        if (j23Var.n != colorStateList) {
            j23Var.n = colorStateList;
            j23Var.i(false);
        }
    }

    public void setExpandedTitleTextSize(float f) {
        j23 j23Var = this.C0;
        if (j23Var.l != f) {
            j23Var.l = f;
            j23Var.i(false);
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        j23 j23Var = this.C0;
        if (j23Var.o(typeface)) {
            j23Var.i(false);
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z) {
        this.W0 = z;
    }

    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.U0 = z;
    }

    public void setHyphenationFrequency(int i) {
        this.C0.q0 = i;
    }

    public void setLineSpacingAdd(float f) {
        this.C0.o0 = f;
    }

    public void setLineSpacingMultiplier(float f) {
        this.C0.p0 = f;
    }

    public void setMaxLines(int i) {
        j23 j23Var = this.C0;
        if (i != j23Var.n0) {
            j23Var.n0 = i;
            Bitmap bitmap = j23Var.K;
            if (bitmap != null) {
                bitmap.recycle();
                j23Var.K = null;
            }
            j23Var.i(false);
        }
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.C0.J = z;
    }

    public void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.I0) {
            if (this.G0 != null && (viewGroup = this.c) != null) {
                WeakHashMap weakHashMap = eaf.a;
                viewGroup.postInvalidateOnAnimation();
            }
            this.I0 = i;
            WeakHashMap weakHashMap2 = eaf.a;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.L0 = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.O0 != i) {
            this.O0 = i;
            d();
        }
    }

    public void setScrimsShown(boolean z) {
        WeakHashMap weakHashMap = eaf.a;
        boolean z2 = isLaidOut() && !isInEditMode();
        if (this.J0 != z) {
            if (z2) {
                int i = z ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.K0;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.K0 = valueAnimator2;
                    valueAnimator2.setInterpolator(i > this.I0 ? this.M0 : this.N0);
                    this.K0.addUpdateListener(new ti0(2, this));
                } else if (valueAnimator.isRunning()) {
                    this.K0.cancel();
                }
                this.K0.setDuration(this.L0);
                this.K0.setIntValues(this.I0, i);
                this.K0.start();
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.J0 = z;
        }
    }

    public void setStaticLayoutBuilderConfigurer(m23 m23Var) {
        j23 j23Var = this.C0;
        if (m23Var != null) {
            j23Var.i(true);
        } else {
            j23Var.getClass();
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.H0;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.H0 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.H0.setState(getDrawableState());
                }
                Drawable drawable3 = this.H0;
                WeakHashMap weakHashMap = eaf.a;
                vm4.b(drawable3, getLayoutDirection());
                this.H0.setVisible(getVisibility() == 0, false);
                this.H0.setCallback(this);
                this.H0.setAlpha(this.I0);
            }
            WeakHashMap weakHashMap2 = eaf.a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(gq3.b(getContext(), i));
    }

    public void setTitle(CharSequence charSequence) {
        j23 j23Var = this.C0;
        if (charSequence == null || !TextUtils.equals(j23Var.G, charSequence)) {
            j23Var.G = charSequence;
            j23Var.H = null;
            Bitmap bitmap = j23Var.K;
            if (bitmap != null) {
                bitmap.recycle();
                j23Var.K = null;
            }
            j23Var.i(false);
        }
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i) {
        this.R0 = i;
        boolean z = i == 1;
        this.C0.c = z;
        ViewParent parent = getParent();
        if (parent instanceof fm) {
            fm fmVar = (fm) parent;
            if (this.R0 == 1) {
                fmVar.setLiftOnScroll(false);
            }
        }
        if (z && this.G0 == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        j23 j23Var = this.C0;
        j23Var.F = truncateAt;
        j23Var.i(false);
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.E0) {
            this.E0 = z;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        j23 j23Var = this.C0;
        j23Var.V = timeInterpolator;
        j23Var.i(false);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.H0;
        if (drawable != null && drawable.isVisible() != z) {
            this.H0.setVisible(z, false);
        }
        Drawable drawable2 = this.G0;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.G0.setVisible(z, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.G0 || drawable == this.H0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new k23(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        k23 k23Var = new k23(context, attributeSet);
        k23Var.a = 0;
        k23Var.b = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xvb.CollapsingToolbarLayout_Layout);
        k23Var.a = typedArrayObtainStyledAttributes.getInt(xvb.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
        k23Var.b = typedArrayObtainStyledAttributes.getFloat(xvb.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f);
        typedArrayObtainStyledAttributes.recycle();
        return k23Var;
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        k23 k23Var = new k23(layoutParams);
        k23Var.a = 0;
        k23Var.b = 0.5f;
        return k23Var;
    }
}
