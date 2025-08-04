package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import defpackage.am7;
import defpackage.bm3;
import defpackage.ct0;
import defpackage.cx3;
import defpackage.d8;
import defpackage.eaf;
import defpackage.ez3;
import defpackage.f9e;
import defpackage.g9e;
import defpackage.gwf;
import defpackage.h9e;
import defpackage.hbf;
import defpackage.i9e;
import defpackage.j06;
import defpackage.j9e;
import defpackage.js;
import defpackage.jt5;
import defpackage.k9e;
import defpackage.kvb;
import defpackage.l9e;
import defpackage.lw7;
import defpackage.nwb;
import defpackage.o0b;
import defpackage.og;
import defpackage.p0b;
import defpackage.she;
import defpackage.t9f;
import defpackage.ti0;
import defpackage.tia;
import defpackage.tw7;
import defpackage.um4;
import defpackage.vmb;
import defpackage.vs4;
import defpackage.wlb;
import defpackage.wx3;
import defpackage.x3a;
import defpackage.xvb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.apache.http.HttpStatus;

@hbf
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {
    public static final int o1 = kvb.Widget_Design_TabLayout;
    public static final p0b p1 = new p0b(16);
    public final int A0;
    public final int B0;
    public final int C0;
    public ColorStateList D0;
    public ColorStateList E0;
    public ColorStateList F0;
    public Drawable G0;
    public int H0;
    public final PorterDuff.Mode I0;
    public final float J0;
    public final float K0;
    public final int L0;
    public int M0;
    public final int N0;
    public final int O0;
    public final int P0;
    public final int Q0;
    public int R0;
    public final int S0;
    public int T0;
    public int U0;
    public boolean V0;
    public boolean W0;
    public int X0;
    public int Y0;
    public boolean Z0;
    public int a;
    public j06 a1;
    public final ArrayList b;
    public final TimeInterpolator b1;
    public j9e c;
    public g9e c1;
    public final ArrayList d1;
    public jt5 e1;
    public ValueAnimator f1;
    public ViewPager g1;
    public tia h1;
    public cx3 i1;
    public k9e j1;
    public f9e k1;
    public boolean l1;
    public int m1;
    public final o0b n1;
    public final i9e o;
    public final int w0;
    public final int x0;
    public final int y0;
    public final int z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int i = wlb.tabStyle;
        int i2 = o1;
        super(tw7.a(context, attributeSet, i, i2), attributeSet, i);
        this.a = -1;
        this.b = new ArrayList();
        this.C0 = -1;
        this.H0 = 0;
        this.M0 = Integer.MAX_VALUE;
        this.X0 = -1;
        this.d1 = new ArrayList();
        this.n1 = new o0b(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        i9e i9eVar = new i9e(this, context2);
        this.o = i9eVar;
        super.addView(i9eVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayD = she.d(context2, attributeSet, xvb.TabLayout, i, i2, xvb.TabLayout_tabTextAppearance);
        ColorStateList colorStateListN = js.n(getBackground());
        if (colorStateListN != null) {
            lw7 lw7Var = new lw7();
            lw7Var.l(colorStateListN);
            lw7Var.j(context2);
            WeakHashMap weakHashMap = eaf.a;
            lw7Var.k(t9f.i(this));
            setBackground(lw7Var);
        }
        setSelectedTabIndicator(wx3.k(context2, typedArrayD, xvb.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayD.getColor(xvb.TabLayout_tabIndicatorColor, 0));
        i9eVar.b(typedArrayD.getDimensionPixelSize(xvb.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(typedArrayD.getInt(xvb.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorAnimationMode(typedArrayD.getInt(xvb.TabLayout_tabIndicatorAnimationMode, 0));
        setTabIndicatorFullWidth(typedArrayD.getBoolean(xvb.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(xvb.TabLayout_tabPadding, 0);
        this.z0 = dimensionPixelSize;
        this.y0 = dimensionPixelSize;
        this.x0 = dimensionPixelSize;
        this.w0 = dimensionPixelSize;
        this.w0 = typedArrayD.getDimensionPixelSize(xvb.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.x0 = typedArrayD.getDimensionPixelSize(xvb.TabLayout_tabPaddingTop, dimensionPixelSize);
        this.y0 = typedArrayD.getDimensionPixelSize(xvb.TabLayout_tabPaddingEnd, dimensionPixelSize);
        this.z0 = typedArrayD.getDimensionPixelSize(xvb.TabLayout_tabPaddingBottom, dimensionPixelSize);
        if (bm3.E(wlb.isMaterial3Theme, context2, false)) {
            this.A0 = wlb.textAppearanceTitleSmall;
        } else {
            this.A0 = wlb.textAppearanceButton;
        }
        int resourceId = typedArrayD.getResourceId(xvb.TabLayout_tabTextAppearance, kvb.TextAppearance_Design_Tab);
        this.B0 = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, nwb.TextAppearance);
        try {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(nwb.TextAppearance_android_textSize, 0);
            this.J0 = dimensionPixelSize2;
            this.D0 = wx3.i(context2, typedArrayObtainStyledAttributes, nwb.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayD.hasValue(xvb.TabLayout_tabSelectedTextAppearance)) {
                this.C0 = typedArrayD.getResourceId(xvb.TabLayout_tabSelectedTextAppearance, resourceId);
            }
            int i3 = this.C0;
            if (i3 != -1) {
                typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(i3, nwb.TextAppearance);
                try {
                    typedArrayObtainStyledAttributes.getDimensionPixelSize(nwb.TextAppearance_android_textSize, (int) dimensionPixelSize2);
                    ColorStateList colorStateListI = wx3.i(context2, typedArrayObtainStyledAttributes, nwb.TextAppearance_android_textColor);
                    if (colorStateListI != null) {
                        this.D0 = f(this.D0.getDefaultColor(), colorStateListI.getColorForState(new int[]{R.attr.state_selected}, colorStateListI.getDefaultColor()));
                    }
                } finally {
                }
            }
            if (typedArrayD.hasValue(xvb.TabLayout_tabTextColor)) {
                this.D0 = wx3.i(context2, typedArrayD, xvb.TabLayout_tabTextColor);
            }
            if (typedArrayD.hasValue(xvb.TabLayout_tabSelectedTextColor)) {
                this.D0 = f(this.D0.getDefaultColor(), typedArrayD.getColor(xvb.TabLayout_tabSelectedTextColor, 0));
            }
            this.E0 = wx3.i(context2, typedArrayD, xvb.TabLayout_tabIconTint);
            this.I0 = gwf.F(typedArrayD.getInt(xvb.TabLayout_tabIconTintMode, -1), null);
            this.F0 = wx3.i(context2, typedArrayD, xvb.TabLayout_tabRippleColor);
            this.S0 = typedArrayD.getInt(xvb.TabLayout_tabIndicatorAnimationDuration, HttpStatus.SC_MULTIPLE_CHOICES);
            this.b1 = ct0.I(context2, wlb.motionEasingEmphasizedInterpolator, og.b);
            this.N0 = typedArrayD.getDimensionPixelSize(xvb.TabLayout_tabMinWidth, -1);
            this.O0 = typedArrayD.getDimensionPixelSize(xvb.TabLayout_tabMaxWidth, -1);
            this.L0 = typedArrayD.getResourceId(xvb.TabLayout_tabBackground, 0);
            this.Q0 = typedArrayD.getDimensionPixelSize(xvb.TabLayout_tabContentStart, 0);
            this.U0 = typedArrayD.getInt(xvb.TabLayout_tabMode, 1);
            this.R0 = typedArrayD.getInt(xvb.TabLayout_tabGravity, 0);
            this.V0 = typedArrayD.getBoolean(xvb.TabLayout_tabInlineLabel, false);
            this.Z0 = typedArrayD.getBoolean(xvb.TabLayout_tabUnboundedRipple, false);
            typedArrayD.recycle();
            Resources resources = getResources();
            this.K0 = resources.getDimensionPixelSize(vmb.design_tab_text_size_2line);
            this.P0 = resources.getDimensionPixelSize(vmb.design_tab_scrollable_min_width);
            d();
        } finally {
        }
    }

    public static ColorStateList f(int i, int i2) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i});
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            j9e j9eVar = (j9e) arrayList.get(i);
            if (j9eVar == null || j9eVar.a == null || TextUtils.isEmpty(j9eVar.b)) {
                i++;
            } else if (!this.V0) {
                return 72;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i = this.N0;
        if (i != -1) {
            return i;
        }
        int i2 = this.U0;
        if (i2 == 0 || i2 == 2) {
            return this.P0;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.o.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        i9e i9eVar = this.o;
        int childCount = i9eVar.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = i9eVar.getChildAt(i2);
                if ((i2 != i || childAt.isSelected()) && (i2 == i || !childAt.isSelected())) {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                } else {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                    if (childAt instanceof l9e) {
                        ((l9e) childAt).g();
                    }
                }
                i2++;
            }
        }
    }

    public final void a(g9e g9eVar) {
        ArrayList arrayList = this.d1;
        if (arrayList.contains(g9eVar)) {
            return;
        }
        arrayList.add(g9eVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void b(j9e j9eVar, int i, boolean z) {
        if (j9eVar.f != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        j9eVar.d = i;
        ArrayList arrayList = this.b;
        arrayList.add(i, j9eVar);
        int size = arrayList.size();
        int i2 = -1;
        for (int i3 = i + 1; i3 < size; i3++) {
            if (((j9e) arrayList.get(i3)).d == this.a) {
                i2 = i3;
            }
            ((j9e) arrayList.get(i3)).d = i3;
        }
        this.a = i2;
        l9e l9eVar = j9eVar.g;
        l9eVar.setSelected(false);
        l9eVar.setActivated(false);
        int i4 = j9eVar.d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.U0 == 1 && this.R0 == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.o.addView(l9eVar, i4, layoutParams);
        if (z) {
            TabLayout tabLayout = j9eVar.f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.o(j9eVar, true);
        }
    }

    public final void c(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = eaf.a;
            if (isLaidOut()) {
                i9e i9eVar = this.o;
                int childCount = i9eVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    if (i9eVar.getChildAt(i2).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iE = e(i, 0.0f);
                if (scrollX != iE) {
                    g();
                    this.f1.setIntValues(scrollX, iE);
                    this.f1.start();
                }
                ValueAnimator valueAnimator = i9eVar.a;
                if (valueAnimator != null && valueAnimator.isRunning() && i9eVar.b.a != i) {
                    i9eVar.a.cancel();
                }
                i9eVar.d(i, this.S0, true);
                return;
            }
        }
        q(i, 0.0f, true, true, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r4 = this;
            int r0 = r4.U0
            r1 = 2
            r2 = 0
            if (r0 == 0) goto Lb
            if (r0 != r1) goto L9
            goto Lb
        L9:
            r0 = r2
            goto L14
        Lb:
            int r0 = r4.Q0
            int r3 = r4.w0
            int r0 = r0 - r3
            int r0 = java.lang.Math.max(r2, r0)
        L14:
            java.util.WeakHashMap r3 = defpackage.eaf.a
            i9e r3 = r4.o
            r3.setPaddingRelative(r0, r2, r2, r2)
            int r0 = r4.U0
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 == r2) goto L25
            if (r0 == r1) goto L25
            goto L3c
        L25:
            r3.setGravity(r2)
            goto L3c
        L29:
            int r0 = r4.R0
            if (r0 == 0) goto L36
            if (r0 == r2) goto L32
            if (r0 == r1) goto L36
            goto L3c
        L32:
            r3.setGravity(r2)
            goto L3c
        L36:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            r3.setGravity(r0)
        L3c:
            r4.s(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.d():void");
    }

    public final int e(int i, float f) {
        i9e i9eVar;
        View childAt;
        int i2 = this.U0;
        if ((i2 != 0 && i2 != 2) || (childAt = (i9eVar = this.o).getChildAt(i)) == null) {
            return 0;
        }
        int i3 = i + 1;
        View childAt2 = i3 < i9eVar.getChildCount() ? i9eVar.getChildAt(i3) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i4 = (int) ((width + width2) * 0.5f * f);
        WeakHashMap weakHashMap = eaf.a;
        return getLayoutDirection() == 0 ? left + i4 : left - i4;
    }

    public final void g() {
        if (this.f1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f1 = valueAnimator;
            valueAnimator.setInterpolator(this.b1);
            this.f1.setDuration(this.S0);
            this.f1.addUpdateListener(new ti0(7, this));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        j9e j9eVar = this.c;
        if (j9eVar != null) {
            return j9eVar.d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.b.size();
    }

    public int getTabGravity() {
        return this.R0;
    }

    public ColorStateList getTabIconTint() {
        return this.E0;
    }

    public int getTabIndicatorAnimationMode() {
        return this.Y0;
    }

    public int getTabIndicatorGravity() {
        return this.T0;
    }

    public int getTabMaxWidth() {
        return this.M0;
    }

    public int getTabMode() {
        return this.U0;
    }

    public ColorStateList getTabRippleColor() {
        return this.F0;
    }

    public Drawable getTabSelectedIndicator() {
        return this.G0;
    }

    public ColorStateList getTabTextColors() {
        return this.D0;
    }

    public final j9e h(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return (j9e) this.b.get(i);
    }

    public final j9e i() {
        j9e j9eVar = (j9e) p1.h();
        if (j9eVar == null) {
            j9eVar = new j9e();
            j9eVar.d = -1;
            j9eVar.h = -1;
        }
        j9eVar.f = this;
        o0b o0bVar = this.n1;
        l9e l9eVar = o0bVar != null ? (l9e) o0bVar.h() : null;
        if (l9eVar == null) {
            l9eVar = new l9e(this, getContext());
        }
        l9eVar.setTab(j9eVar);
        l9eVar.setFocusable(true);
        l9eVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(j9eVar.c)) {
            l9eVar.setContentDescription(j9eVar.b);
        } else {
            l9eVar.setContentDescription(j9eVar.c);
        }
        j9eVar.g = l9eVar;
        int i = j9eVar.h;
        if (i != -1) {
            l9eVar.setId(i);
        }
        return j9eVar;
    }

    public final void j() {
        int currentItem;
        k();
        tia tiaVar = this.h1;
        if (tiaVar != null) {
            int iB = tiaVar.b();
            for (int i = 0; i < iB; i++) {
                j9e j9eVarI = i();
                this.h1.getClass();
                if (TextUtils.isEmpty(j9eVarI.c) && !TextUtils.isEmpty(null)) {
                    j9eVarI.g.setContentDescription(null);
                }
                j9eVarI.b = null;
                l9e l9eVar = j9eVarI.g;
                if (l9eVar != null) {
                    l9eVar.e();
                }
                b(j9eVarI, this.b.size(), false);
            }
            ViewPager viewPager = this.g1;
            if (viewPager == null || iB <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            o(h(currentItem), true);
        }
    }

    public final void k() {
        for (int childCount = this.o.getChildCount() - 1; childCount >= 0; childCount--) {
            n(childCount);
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            j9e j9eVar = (j9e) it.next();
            it.remove();
            j9eVar.f = null;
            j9eVar.g = null;
            j9eVar.a = null;
            j9eVar.h = -1;
            j9eVar.b = null;
            j9eVar.c = null;
            j9eVar.d = -1;
            j9eVar.e = null;
            p1.g(j9eVar);
        }
        this.c = null;
    }

    public final void l(g9e g9eVar) {
        this.d1.remove(g9eVar);
    }

    public final void m(int i) {
        j9e j9eVar = this.c;
        int i2 = j9eVar != null ? j9eVar.d : 0;
        n(i);
        ArrayList arrayList = this.b;
        j9e j9eVar2 = (j9e) arrayList.remove(i);
        int i3 = -1;
        if (j9eVar2 != null) {
            j9eVar2.f = null;
            j9eVar2.g = null;
            j9eVar2.a = null;
            j9eVar2.h = -1;
            j9eVar2.b = null;
            j9eVar2.c = null;
            j9eVar2.d = -1;
            j9eVar2.e = null;
            p1.g(j9eVar2);
        }
        int size = arrayList.size();
        for (int i4 = i; i4 < size; i4++) {
            if (((j9e) arrayList.get(i4)).d == this.a) {
                i3 = i4;
            }
            ((j9e) arrayList.get(i4)).d = i4;
        }
        this.a = i3;
        if (i2 == i) {
            o(arrayList.isEmpty() ? null : (j9e) arrayList.get(Math.max(0, i - 1)), true);
        }
    }

    public final void n(int i) {
        i9e i9eVar = this.o;
        l9e l9eVar = (l9e) i9eVar.getChildAt(i);
        i9eVar.removeViewAt(i);
        if (l9eVar != null) {
            l9eVar.setTab(null);
            l9eVar.setSelected(false);
            this.n1.g(l9eVar);
        }
        requestLayout();
    }

    public final void o(j9e j9eVar, boolean z) {
        j9e j9eVar2 = this.c;
        ArrayList arrayList = this.d1;
        if (j9eVar2 == j9eVar) {
            if (j9eVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((g9e) arrayList.get(size)).getClass();
                }
                c(j9eVar.d);
                return;
            }
            return;
        }
        int i = j9eVar != null ? j9eVar.d : -1;
        if (z) {
            if ((j9eVar2 == null || j9eVar2.d == -1) && i != -1) {
                q(i, 0.0f, true, true, true);
            } else {
                c(i);
            }
            if (i != -1) {
                setSelectedTabView(i);
            }
        }
        this.c = j9eVar;
        if (j9eVar2 != null && j9eVar2.f != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((g9e) arrayList.get(size2)).getClass();
            }
        }
        if (j9eVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((g9e) arrayList.get(size3)).a(j9eVar);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof lw7) {
            ez3.Z(this, (lw7) background);
        }
        if (this.g1 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                r((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.l1) {
            setupWithViewPager(null);
            this.l1 = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        l9e l9eVar;
        Drawable drawable;
        int i = 0;
        while (true) {
            i9e i9eVar = this.o;
            if (i >= i9eVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = i9eVar.getChildAt(i);
            if ((childAt instanceof l9e) && (drawable = (l9eVar = (l9e) childAt).A0) != null) {
                drawable.setBounds(l9eVar.getLeft(), l9eVar.getTop(), l9eVar.getRight(), l9eVar.getBottom());
                l9eVar.A0.draw(canvas);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) x3a.D(1, getTabCount(), 1).b);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = defpackage.gwf.m(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r8 = r8 + r0
            int r0 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r3)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.O0
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = defpackage.gwf.m(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.M0 = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto La9
            android.view.View r7 = r6.getChildAt(r3)
            int r0 = r6.U0
            if (r0 == 0) goto L81
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L81
            goto La9
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto La9
            goto L8b
        L81:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto La9
        L8b:
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r1 = r1 + r0
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            int r0 = r0.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r1, r0)
            int r6 = r6.getMeasuredWidth()
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r4)
            r7.measure(r6, r8)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void p(tia tiaVar, boolean z) {
        cx3 cx3Var;
        tia tiaVar2 = this.h1;
        if (tiaVar2 != null && (cx3Var = this.i1) != null) {
            tiaVar2.a.unregisterObserver(cx3Var);
        }
        this.h1 = tiaVar;
        if (z && tiaVar != null) {
            if (this.i1 == null) {
                this.i1 = new cx3(2, this);
            }
            tiaVar.a.registerObserver(this.i1);
        }
        j();
    }

    public final void q(int i, float f, boolean z, boolean z2, boolean z3) {
        float f2 = i + f;
        int iRound = Math.round(f2);
        if (iRound >= 0) {
            i9e i9eVar = this.o;
            if (iRound >= i9eVar.getChildCount()) {
                return;
            }
            if (z2) {
                i9eVar.b.a = Math.round(f2);
                ValueAnimator valueAnimator = i9eVar.a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    i9eVar.a.cancel();
                }
                i9eVar.c(i9eVar.getChildAt(i), i9eVar.getChildAt(i + 1), f);
            }
            ValueAnimator valueAnimator2 = this.f1;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f1.cancel();
            }
            int iE = e(i, f);
            int scrollX = getScrollX();
            boolean z4 = (i < getSelectedTabPosition() && iE >= scrollX) || (i > getSelectedTabPosition() && iE <= scrollX) || i == getSelectedTabPosition();
            WeakHashMap weakHashMap = eaf.a;
            if (getLayoutDirection() == 1) {
                z4 = (i < getSelectedTabPosition() && iE <= scrollX) || (i > getSelectedTabPosition() && iE >= scrollX) || i == getSelectedTabPosition();
            }
            if (z4 || this.m1 == 1 || z3) {
                if (i < 0) {
                    iE = 0;
                }
                scrollTo(iE, 0);
            }
            if (z) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void r(ViewPager viewPager, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.g1;
        if (viewPager2 != null) {
            k9e k9eVar = this.j1;
            if (k9eVar != null && (arrayList2 = viewPager2.j1) != null) {
                arrayList2.remove(k9eVar);
            }
            f9e f9eVar = this.k1;
            if (f9eVar != null && (arrayList = this.g1.l1) != null) {
                arrayList.remove(f9eVar);
            }
        }
        g9e g9eVar = this.e1;
        if (g9eVar != null) {
            l(g9eVar);
            this.e1 = null;
        }
        if (viewPager != null) {
            this.g1 = viewPager;
            if (this.j1 == null) {
                this.j1 = new k9e(this);
            }
            k9e k9eVar2 = this.j1;
            k9eVar2.c = 0;
            k9eVar2.b = 0;
            viewPager.b(k9eVar2);
            jt5 jt5Var = new jt5(2, viewPager);
            this.e1 = jt5Var;
            a(jt5Var);
            tia adapter = viewPager.getAdapter();
            if (adapter != null) {
                p(adapter, true);
            }
            if (this.k1 == null) {
                this.k1 = new f9e(this);
            }
            f9e f9eVar2 = this.k1;
            f9eVar2.a = true;
            if (viewPager.l1 == null) {
                viewPager.l1 = new ArrayList();
            }
            viewPager.l1.add(f9eVar2);
            q(viewPager.getCurrentItem(), 0.0f, true, true, true);
        } else {
            this.g1 = null;
            p(null, false);
        }
        this.l1 = z;
    }

    public final void s(boolean z) {
        int i = 0;
        while (true) {
            i9e i9eVar = this.o;
            if (i >= i9eVar.getChildCount()) {
                return;
            }
            View childAt = i9eVar.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.U0 == 1 && this.R0 == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z) {
                childAt.requestLayout();
            }
            i++;
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof lw7) {
            ((lw7) background).k(f);
        }
    }

    public void setInlineLabel(boolean z) {
        if (this.V0 == z) {
            return;
        }
        this.V0 = z;
        int i = 0;
        while (true) {
            i9e i9eVar = this.o;
            if (i >= i9eVar.getChildCount()) {
                d();
                return;
            }
            View childAt = i9eVar.getChildAt(i);
            if (childAt instanceof l9e) {
                l9e l9eVar = (l9e) childAt;
                l9eVar.setOrientation(!l9eVar.C0.V0 ? 1 : 0);
                TextView textView = l9eVar.y0;
                if (textView == null && l9eVar.z0 == null) {
                    l9eVar.h(l9eVar.b, l9eVar.c, true);
                } else {
                    l9eVar.h(textView, l9eVar.z0, false);
                }
            }
            i++;
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(h9e h9eVar) {
        setOnTabSelectedListener((g9e) h9eVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        g();
        this.f1.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.G0 = drawableMutate;
        int i = this.H0;
        if (i != 0) {
            um4.g(drawableMutate, i);
        } else {
            um4.h(drawableMutate, null);
        }
        int intrinsicHeight = this.X0;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.G0.getIntrinsicHeight();
        }
        this.o.b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.H0 = i;
        Drawable drawable = this.G0;
        if (i != 0) {
            um4.g(drawable, i);
        } else {
            um4.h(drawable, null);
        }
        s(false);
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.T0 != i) {
            this.T0 = i;
            WeakHashMap weakHashMap = eaf.a;
            this.o.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.X0 = i;
        this.o.b(i);
    }

    public void setTabGravity(int i) {
        if (this.R0 != i) {
            this.R0 = i;
            d();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.E0 != colorStateList) {
            this.E0 = colorStateList;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                l9e l9eVar = ((j9e) arrayList.get(i)).g;
                if (l9eVar != null) {
                    l9eVar.e();
                }
            }
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(d8.r(getContext(), i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        this.Y0 = i;
        if (i == 0) {
            this.a1 = new j06();
            return;
        }
        if (i == 1) {
            this.a1 = new vs4(0);
        } else {
            if (i == 2) {
                this.a1 = new vs4(1);
                return;
            }
            throw new IllegalArgumentException(i + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.W0 = z;
        int i = i9e.c;
        i9e i9eVar = this.o;
        i9eVar.a(i9eVar.b.getSelectedTabPosition());
        WeakHashMap weakHashMap = eaf.a;
        i9eVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i) {
        if (i != this.U0) {
            this.U0 = i;
            d();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.F0 == colorStateList) {
            return;
        }
        this.F0 = colorStateList;
        int i = 0;
        while (true) {
            i9e i9eVar = this.o;
            if (i >= i9eVar.getChildCount()) {
                return;
            }
            View childAt = i9eVar.getChildAt(i);
            if (childAt instanceof l9e) {
                Context context = getContext();
                int i2 = l9e.D0;
                ((l9e) childAt).f(context);
            }
            i++;
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(d8.r(getContext(), i));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.D0 != colorStateList) {
            this.D0 = colorStateList;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                l9e l9eVar = ((j9e) arrayList.get(i)).g;
                if (l9eVar != null) {
                    l9eVar.e();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(tia tiaVar) {
        p(tiaVar, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.Z0 == z) {
            return;
        }
        this.Z0 = z;
        int i = 0;
        while (true) {
            i9e i9eVar = this.o;
            if (i >= i9eVar.getChildCount()) {
                return;
            }
            View childAt = i9eVar.getChildAt(i);
            if (childAt instanceof l9e) {
                Context context = getContext();
                int i2 = l9e.D0;
                ((l9e) childAt).f(context);
            }
            i++;
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        r(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(g9e g9eVar) {
        g9e g9eVar2 = this.c1;
        if (g9eVar2 != null) {
            l(g9eVar2);
        }
        this.c1 = g9eVar;
        if (g9eVar != null) {
            a(g9eVar);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public void setSelectedTabIndicator(int i) {
        if (i != 0) {
            setSelectedTabIndicator(am7.n(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
