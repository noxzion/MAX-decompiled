package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import defpackage.a4e;
import defpackage.am7;
import defpackage.c9;
import defpackage.cme;
import defpackage.dme;
import defpackage.eaf;
import defpackage.gm8;
import defpackage.i7;
import defpackage.jg8;
import defpackage.jsc;
import defpackage.lde;
import defpackage.mx5;
import defpackage.nl8;
import defpackage.nwb;
import defpackage.ohc;
import defpackage.ole;
import defpackage.pl8;
import defpackage.ple;
import defpackage.qle;
import defpackage.rl8;
import defpackage.rle;
import defpackage.sle;
import defpackage.t24;
import defpackage.tle;
import defpackage.ul8;
import defpackage.ule;
import defpackage.ydc;
import defpackage.ylb;
import defpackage.z9f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements rl8 {
    public View A0;
    public Context B0;
    public int C0;
    public int D0;
    public int E0;
    public final int F0;
    public final int G0;
    public int H0;
    public int I0;
    public int J0;
    public int K0;
    public ohc L0;
    public int M0;
    public int N0;
    public final int O0;
    public CharSequence P0;
    public CharSequence Q0;
    public ColorStateList R0;
    public ColorStateList S0;
    public boolean T0;
    public boolean U0;
    public final ArrayList V0;
    public final ArrayList W0;
    public final int[] X0;
    public final jg8 Y0;
    public ArrayList Z0;
    public ActionMenuView a;
    public tle a1;
    public AppCompatTextView b;
    public final c9 b1;
    public AppCompatTextView c;
    public cme c1;
    public i7 d1;
    public rle e1;
    public gm8 f1;
    public nl8 g1;
    public boolean h1;
    public OnBackInvokedCallback i1;
    public OnBackInvokedDispatcher j1;
    public boolean k1;
    public final lde l1;
    public AppCompatImageButton o;
    public AppCompatImageView w0;
    public Drawable x0;
    public final CharSequence y0;
    public AppCompatImageButton z0;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ylb.toolbarStyle);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new a4e(getContext());
    }

    public static sle h() {
        return new sle(-2);
    }

    public static sle i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof sle;
        if (z) {
            sle sleVar = (sle) layoutParams;
            sle sleVar2 = new sle(sleVar);
            sleVar2.b = 0;
            sleVar2.b = sleVar.b;
            return sleVar2;
        }
        if (z) {
            sle sleVar3 = new sle((sle) layoutParams);
            sleVar3.b = 0;
            return sleVar3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            sle sleVar4 = new sle(layoutParams);
            sleVar4.b = 0;
            return sleVar4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        sle sleVar5 = new sle(marginLayoutParams);
        sleVar5.b = 0;
        ((ViewGroup.MarginLayoutParams) sleVar5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) sleVar5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) sleVar5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) sleVar5).bottomMargin = marginLayoutParams.bottomMargin;
        return sleVar5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                sle sleVar = (sle) childAt.getLayoutParams();
                if (sleVar.b == 0 && v(childAt)) {
                    int i3 = sleVar.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            sle sleVar2 = (sle) childAt2.getLayoutParams();
            if (sleVar2.b == 0 && v(childAt2)) {
                int i5 = sleVar2.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        sle sleVarH = layoutParams == null ? h() : !checkLayoutParams(layoutParams) ? i(layoutParams) : (sle) layoutParams;
        sleVarH.b = 1;
        if (!z || this.A0 == null) {
            addView(view, sleVarH);
        } else {
            view.setLayoutParams(sleVarH);
            this.W0.add(view);
        }
    }

    public final void c() {
        if (this.z0 == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, ylb.toolbarNavigationButtonStyle);
            this.z0 = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.x0);
            this.z0.setContentDescription(this.y0);
            sle sleVarH = h();
            sleVarH.a = (this.F0 & 112) | 8388611;
            sleVarH.b = 2;
            this.z0.setLayoutParams(sleVarH);
            this.z0.setOnClickListener(new jsc(13, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof sle);
    }

    public final void d() {
        if (this.L0 == null) {
            ohc ohcVar = new ohc();
            ohcVar.a = 0;
            ohcVar.b = 0;
            ohcVar.c = Integer.MIN_VALUE;
            ohcVar.d = Integer.MIN_VALUE;
            ohcVar.e = 0;
            ohcVar.f = 0;
            ohcVar.g = false;
            ohcVar.h = false;
            this.L0 = ohcVar;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView.a == null) {
            pl8 pl8Var = (pl8) actionMenuView.getMenu();
            if (this.e1 == null) {
                this.e1 = new rle(this);
            }
            this.a.setExpandedActionViewsExclusive(true);
            pl8Var.b(this.e1, this.B0);
            x();
        }
    }

    public final void f() {
        if (this.a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.a = actionMenuView;
            actionMenuView.setPopupTheme(this.C0);
            this.a.setOnMenuItemClickListener(this.b1);
            ActionMenuView actionMenuView2 = this.a;
            gm8 gm8Var = this.f1;
            ple pleVar = new ple(this);
            actionMenuView2.x0 = gm8Var;
            actionMenuView2.y0 = pleVar;
            sle sleVarH = h();
            sleVarH.a = (this.F0 & 112) | 8388613;
            this.a.setLayoutParams(sleVarH);
            b(this.a, false);
        }
    }

    public final void g() {
        if (this.o == null) {
            this.o = new AppCompatImageButton(getContext(), null, ylb.toolbarNavigationButtonStyle);
            sle sleVarH = h();
            sleVarH.a = (this.F0 & 112) | 8388611;
            this.o.setLayoutParams(sleVarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        AppCompatImageButton appCompatImageButton = this.z0;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        AppCompatImageButton appCompatImageButton = this.z0;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        ohc ohcVar = this.L0;
        if (ohcVar != null) {
            return ohcVar.g ? ohcVar.a : ohcVar.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.N0;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        ohc ohcVar = this.L0;
        if (ohcVar != null) {
            return ohcVar.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        ohc ohcVar = this.L0;
        if (ohcVar != null) {
            return ohcVar.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        ohc ohcVar = this.L0;
        if (ohcVar != null) {
            return ohcVar.g ? ohcVar.b : ohcVar.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.M0;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        pl8 pl8Var;
        ActionMenuView actionMenuView = this.a;
        return (actionMenuView == null || (pl8Var = actionMenuView.a) == null || !pl8Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.N0, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.M0, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.w0;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.w0;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.a.getMenu();
    }

    public View getNavButtonView() {
        return this.o;
    }

    public CharSequence getNavigationContentDescription() {
        AppCompatImageButton appCompatImageButton = this.o;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        AppCompatImageButton appCompatImageButton = this.o;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public i7 getOuterActionMenuPresenter() {
        return this.d1;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.B0;
    }

    public int getPopupTheme() {
        return this.C0;
    }

    public CharSequence getSubtitle() {
        return this.Q0;
    }

    public final TextView getSubtitleTextView() {
        return this.c;
    }

    public CharSequence getTitle() {
        return this.P0;
    }

    public int getTitleMarginBottom() {
        return this.K0;
    }

    public int getTitleMarginEnd() {
        return this.I0;
    }

    public int getTitleMarginStart() {
        return this.H0;
    }

    public int getTitleMarginTop() {
        return this.J0;
    }

    public final TextView getTitleTextView() {
        return this.b;
    }

    public t24 getWrapper() {
        if (this.c1 == null) {
            this.c1 = new cme(this, true);
        }
        return this.c1;
    }

    public final int j(View view, int i) {
        sle sleVar = (sle) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = sleVar.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.O0 & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) sleVar).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) sleVar).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) sleVar).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public void m(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public final void n() {
        Iterator it = this.Z0.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.Y0.b).iterator();
        while (it2.hasNext()) {
            ((mx5) it2.next()).a.k(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.Z0 = currentMenuItems2;
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.W0.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        x();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.l1);
        x();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.U0 = false;
        }
        if (!this.U0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.U0 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.U0 = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0298 A[LOOP:0: B:105:0x0296->B:106:0x0298, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02b5 A[LOOP:1: B:108:0x02b3->B:109:0x02b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d3 A[LOOP:2: B:111:0x02d1->B:112:0x02d3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0321 A[LOOP:3: B:120:0x031f->B:121:0x0321, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0221  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 818
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        char c2;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            c2 = 1;
            c = 0;
        } else {
            c = 1;
            c2 = 0;
        }
        if (v(this.o)) {
            t(this.o, i, 0, i2, this.G0);
            iK = k(this.o) + this.o.getMeasuredWidth();
            iMax = Math.max(0, l(this.o) + this.o.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.o.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (v(this.z0)) {
            t(this.z0, i, 0, i2, this.G0);
            iK = k(this.z0) + this.z0.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.z0) + this.z0.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.z0.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        int[] iArr = this.X0;
        iArr[c2] = iMax4;
        if (v(this.a)) {
            t(this.a, i, iMax3, i2, this.G0);
            iK2 = k(this.a) + this.a.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.a) + this.a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.a.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c] = Math.max(0, currentContentInsetEnd - iK2);
        if (v(this.A0)) {
            iMax5 += s(this.A0, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.A0) + this.A0.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.A0.getMeasuredState());
        }
        if (v(this.w0)) {
            iMax5 += s(this.w0, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.w0) + this.w0.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.w0.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((sle) childAt.getLayoutParams()).b == 0 && v(childAt)) {
                iMax5 += s(childAt, i, iMax5, i2, 0, iArr);
                iMax = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i5 = this.J0 + this.K0;
        int i6 = this.H0 + this.I0;
        if (v(this.b)) {
            s(this.b, i, iMax5 + i6, i2, i5, iArr);
            int iK3 = k(this.b) + this.b.getMeasuredWidth();
            iL = l(this.b) + this.b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.b.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (v(this.c)) {
            iMax2 = Math.max(iMax2, s(this.c, i, iMax5 + i6, i2, iL + i5, iArr));
            iL += l(this.c) + this.c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.c.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.h1) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i7 = 0; i7 < childCount2; i7++) {
            View childAt2 = getChildAt(i7);
            if (v(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof ule)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ule uleVar = (ule) parcelable;
        super.onRestoreInstanceState(uleVar.a);
        ActionMenuView actionMenuView = this.a;
        pl8 pl8Var = actionMenuView != null ? actionMenuView.a : null;
        int i = uleVar.c;
        if (i != 0 && this.e1 != null && pl8Var != null && (menuItemFindItem = pl8Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (uleVar.o) {
            lde ldeVar = this.l1;
            removeCallbacks(ldeVar);
            post(ldeVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        ohc ohcVar = this.L0;
        boolean z = i == 1;
        if (z == ohcVar.g) {
            return;
        }
        ohcVar.g = z;
        if (!ohcVar.h) {
            ohcVar.a = ohcVar.e;
            ohcVar.b = ohcVar.f;
            return;
        }
        if (z) {
            int i2 = ohcVar.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = ohcVar.e;
            }
            ohcVar.a = i2;
            int i3 = ohcVar.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = ohcVar.f;
            }
            ohcVar.b = i3;
            return;
        }
        int i4 = ohcVar.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = ohcVar.e;
        }
        ohcVar.a = i4;
        int i5 = ohcVar.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = ohcVar.f;
        }
        ohcVar.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ul8 ul8Var;
        ule uleVar = new ule(super.onSaveInstanceState());
        rle rleVar = this.e1;
        if (rleVar != null && (ul8Var = rleVar.b) != null) {
            uleVar.c = ul8Var.a;
        }
        uleVar.o = p();
        return uleVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.T0 = false;
        }
        if (!this.T0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.T0 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.T0 = false;
        }
        return true;
    }

    public final boolean p() {
        i7 i7Var;
        ActionMenuView actionMenuView = this.a;
        return (actionMenuView == null || (i7Var = actionMenuView.w0) == null || !i7Var.j()) ? false : true;
    }

    public final int q(View view, int i, int i2, int[] iArr) {
        sle sleVar = (sle) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) sleVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) sleVar).rightMargin + iMax;
    }

    public final int r(View view, int i, int i2, int[] iArr) {
        sle sleVar = (sle) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) sleVar).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) sleVar).leftMargin);
    }

    public final int s(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.k1 != z) {
            this.k1 = z;
            x();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(am7.n(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.h1 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.N0) {
            this.N0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.M0) {
            this.M0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(am7.n(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(am7.n(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.o.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(tle tleVar) {
        this.a1 = tleVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.C0 != i) {
            this.C0 = i;
            if (i == 0) {
                this.B0 = getContext();
            } else {
                this.B0 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.K0 = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.I0 = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.H0 = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.J0 = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public final void t(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final void u(int i, int i2) {
        d();
        this.L0.a(i, i2);
    }

    public final boolean v(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean w() {
        i7 i7Var;
        ActionMenuView actionMenuView = this.a;
        return (actionMenuView == null || (i7Var = actionMenuView.w0) == null || !i7Var.l()) ? false : true;
    }

    public final void x() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = qle.a(this);
            rle rleVar = this.e1;
            boolean z = (rleVar == null || rleVar.b == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.k1) ? false : true;
            if (z && this.j1 == null) {
                if (this.i1 == null) {
                    this.i1 = qle.b(new ole(this, 0));
                }
                qle.c(onBackInvokedDispatcherA, this.i1);
                this.j1 = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.j1) == null) {
                return;
            }
            qle.d(onBackInvokedDispatcher, this.i1);
            this.j1 = null;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.O0 = 8388627;
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        this.X0 = new int[2];
        this.Y0 = new jg8(new ole(this, 1));
        this.Z0 = new ArrayList();
        this.b1 = new c9(24, this);
        this.l1 = new lde(3, this);
        ydc ydcVarD = ydc.D(getContext(), attributeSet, nwb.Toolbar, i, 0);
        int[] iArr = nwb.Toolbar;
        WeakHashMap weakHashMap = eaf.a;
        z9f.d(this, context, iArr, attributeSet, (TypedArray) ydcVarD.c, i, 0);
        int i2 = nwb.Toolbar_titleTextAppearance;
        TypedArray typedArray = (TypedArray) ydcVarD.c;
        this.D0 = typedArray.getResourceId(i2, 0);
        this.E0 = typedArray.getResourceId(nwb.Toolbar_subtitleTextAppearance, 0);
        this.O0 = typedArray.getInteger(nwb.Toolbar_android_gravity, 8388627);
        this.F0 = typedArray.getInteger(nwb.Toolbar_buttonGravity, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(nwb.Toolbar_titleMargin, 0);
        dimensionPixelOffset = typedArray.hasValue(nwb.Toolbar_titleMargins) ? typedArray.getDimensionPixelOffset(nwb.Toolbar_titleMargins, dimensionPixelOffset) : dimensionPixelOffset;
        this.K0 = dimensionPixelOffset;
        this.J0 = dimensionPixelOffset;
        this.I0 = dimensionPixelOffset;
        this.H0 = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(nwb.Toolbar_titleMarginStart, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.H0 = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(nwb.Toolbar_titleMarginEnd, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.I0 = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(nwb.Toolbar_titleMarginTop, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.J0 = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(nwb.Toolbar_titleMarginBottom, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.K0 = dimensionPixelOffset5;
        }
        this.G0 = typedArray.getDimensionPixelSize(nwb.Toolbar_maxButtonHeight, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(nwb.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(nwb.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(nwb.Toolbar_contentInsetLeft, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(nwb.Toolbar_contentInsetRight, 0);
        d();
        ohc ohcVar = this.L0;
        ohcVar.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            ohcVar.e = dimensionPixelSize;
            ohcVar.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            ohcVar.f = dimensionPixelSize2;
            ohcVar.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            ohcVar.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.M0 = typedArray.getDimensionPixelOffset(nwb.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.N0 = typedArray.getDimensionPixelOffset(nwb.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.x0 = ydcVarD.y(nwb.Toolbar_collapseIcon);
        this.y0 = typedArray.getText(nwb.Toolbar_collapseContentDescription);
        CharSequence text = typedArray.getText(nwb.Toolbar_title);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(nwb.Toolbar_subtitle);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.B0 = getContext();
        setPopupTheme(typedArray.getResourceId(nwb.Toolbar_popupTheme, 0));
        Drawable drawableY = ydcVarD.y(nwb.Toolbar_navigationIcon);
        if (drawableY != null) {
            setNavigationIcon(drawableY);
        }
        CharSequence text3 = typedArray.getText(nwb.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableY2 = ydcVarD.y(nwb.Toolbar_logo);
        if (drawableY2 != null) {
            setLogo(drawableY2);
        }
        CharSequence text4 = typedArray.getText(nwb.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(nwb.Toolbar_titleTextColor)) {
            setTitleTextColor(ydcVarD.w(nwb.Toolbar_titleTextColor));
        }
        if (typedArray.hasValue(nwb.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(ydcVarD.w(nwb.Toolbar_subtitleTextColor));
        }
        if (typedArray.hasValue(nwb.Toolbar_menu)) {
            m(typedArray.getResourceId(nwb.Toolbar_menu, 0));
        }
        ydcVarD.E();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        sle sleVar = new sle(context, attributeSet);
        sleVar.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, nwb.ActionBarLayout);
        sleVar.a = typedArrayObtainStyledAttributes.getInt(nwb.ActionBarLayout_android_layout_gravity, 0);
        typedArrayObtainStyledAttributes.recycle();
        sleVar.b = 0;
        return sleVar;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        AppCompatImageButton appCompatImageButton = this.z0;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.z0.setImageDrawable(drawable);
        } else {
            AppCompatImageButton appCompatImageButton = this.z0;
            if (appCompatImageButton != null) {
                appCompatImageButton.setImageDrawable(this.x0);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.w0 == null) {
                this.w0 = new AppCompatImageView(getContext(), null);
            }
            if (!o(this.w0)) {
                b(this.w0, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.w0;
            if (appCompatImageView != null && o(appCompatImageView)) {
                removeView(this.w0);
                this.W0.remove(this.w0);
            }
        }
        AppCompatImageView appCompatImageView2 = this.w0;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.w0 == null) {
            this.w0 = new AppCompatImageView(getContext(), null);
        }
        AppCompatImageView appCompatImageView = this.w0;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        AppCompatImageButton appCompatImageButton = this.o;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
            dme.a(this.o, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.o)) {
                b(this.o, true);
            }
        } else {
            AppCompatImageButton appCompatImageButton = this.o;
            if (appCompatImageButton != null && o(appCompatImageButton)) {
                removeView(this.o);
                this.W0.remove(this.o);
            }
        }
        AppCompatImageButton appCompatImageButton2 = this.o;
        if (appCompatImageButton2 != null) {
            appCompatImageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.c;
            if (appCompatTextView != null && o(appCompatTextView)) {
                removeView(this.c);
                this.W0.remove(this.c);
            }
        } else {
            if (this.c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                this.c = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.E0;
                if (i != 0) {
                    this.c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.S0;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!o(this.c)) {
                b(this.c, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.Q0 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.S0 = colorStateList;
        AppCompatTextView appCompatTextView = this.c;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.b;
            if (appCompatTextView != null && o(appCompatTextView)) {
                removeView(this.b);
                this.W0.remove(this.b);
            }
        } else {
            if (this.b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                this.b = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.D0;
                if (i != 0) {
                    this.b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.R0;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
            }
            if (!o(this.b)) {
                b(this.b, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.b;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.P0 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.R0 = colorStateList;
        AppCompatTextView appCompatTextView = this.b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }
}
