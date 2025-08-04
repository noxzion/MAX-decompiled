package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import com.google.android.material.tabs.TabLayout;
import defpackage.cq0;
import defpackage.cx3;
import defpackage.eaf;
import defpackage.ei5;
import defpackage.f9e;
import defpackage.fi5;
import defpackage.fx5;
import defpackage.gq3;
import defpackage.gu6;
import defpackage.hbf;
import defpackage.hd0;
import defpackage.ibf;
import defpackage.j1c;
import defpackage.jbf;
import defpackage.kbf;
import defpackage.kr7;
import defpackage.l27;
import defpackage.lbf;
import defpackage.lde;
import defpackage.rf0;
import defpackage.t9f;
import defpackage.tia;
import defpackage.udd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final int[] o1 = {R.attr.layout_gravity};
    public static final gu6 p1 = new gu6(16);
    public static final l27 q1 = new l27(4);
    public ClassLoader A0;
    public final Scroller B0;
    public boolean C0;
    public cx3 D0;
    public int E0;
    public Drawable F0;
    public int G0;
    public int H0;
    public float I0;
    public float J0;
    public int K0;
    public boolean L0;
    public boolean M0;
    public boolean N0;
    public int O0;
    public boolean P0;
    public boolean Q0;
    public final int R0;
    public int S0;
    public final int T0;
    public float U0;
    public float V0;
    public float W0;
    public float X0;
    public int Y0;
    public VelocityTracker Z0;
    public int a;
    public final int a1;
    public final ArrayList b;
    public final int b1;
    public final ibf c;
    public final int c1;
    public final int d1;
    public final EdgeEffect e1;
    public final EdgeEffect f1;
    public boolean g1;
    public boolean h1;
    public int i1;
    public ArrayList j1;
    public kbf k1;
    public ArrayList l1;
    public final lde m1;
    public int n1;
    public final Rect o;
    public tia w0;
    public int x0;
    public int y0;
    public Parcelable z0;

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ArrayList();
        this.c = new ibf();
        this.o = new Rect();
        this.y0 = -1;
        this.z0 = null;
        this.A0 = null;
        this.I0 = -3.4028235E38f;
        this.J0 = Float.MAX_VALUE;
        this.O0 = 1;
        this.Y0 = -1;
        this.g1 = true;
        this.m1 = new lde(8, this);
        this.n1 = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.B0 = new Scroller(context2, q1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.T0 = viewConfiguration.getScaledPagingTouchSlop();
        this.a1 = (int) (400.0f * f);
        this.b1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.e1 = new EdgeEffect(context2);
        this.f1 = new EdgeEffect(context2);
        this.c1 = (int) (25.0f * f);
        this.d1 = (int) (2.0f * f);
        this.R0 = (int) (f * 16.0f);
        eaf.j(this, new cq0(5, this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        t9f.u(this, new j1c(this));
    }

    public static boolean d(int i, int i2, int i3, View view, boolean z) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && d(i, i5 - childAt.getLeft(), i4 - childAt.getTop(), childAt, true)) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.M0 != z) {
            this.M0 = z;
        }
    }

    public final ibf a(int i, int i2) {
        Bundle bundle;
        ibf ibfVar = new ibf();
        ibfVar.b = i;
        fi5 fi5Var = (fi5) this.w0;
        String strH = fi5Var.h(i);
        HashMap map = fi5Var.g;
        a aVar = (a) map.get(strH);
        if (aVar != null) {
            udd.p("fi5", "CHECK instantiateItem use from cache f %s", aVar);
        } else {
            if (fi5Var.d == null) {
                c cVar = fi5Var.c;
                cVar.getClass();
                fi5Var.d = new hd0(cVar);
            }
            String strH2 = fi5Var.h(i);
            a aVarG = fi5Var.g(i);
            ei5 ei5Var = (ei5) fi5Var.e.c(strH2);
            if (ei5Var != null) {
                udd.p("fi5", "CHECK instantiateItem use ImplSavedState for %d fe %s", Integer.valueOf(i), aVarG);
                if (aVarG.J0 != null) {
                    throw new IllegalStateException("Fragment already added");
                }
                fx5 fx5Var = ei5Var.b;
                if (fx5Var == null || (bundle = fx5Var.a) == null) {
                    bundle = null;
                }
                aVarG.b = bundle;
            } else {
                udd.p("fi5", "CHECK instantiateItem fr %s", aVarG);
            }
            aVarG.a1(false);
            aVarG.d1(false);
            map.put(strH2, aVarG);
            fi5Var.d.f(getId(), aVarG, null, 1);
            aVar = aVarG;
        }
        ibfVar.a = aVar;
        this.w0.getClass();
        ibfVar.d = 1.0f;
        ArrayList arrayList = this.b;
        if (i2 < 0 || i2 >= arrayList.size()) {
            arrayList.add(ibfVar);
        } else {
            arrayList.add(i2, ibfVar);
        }
        return ibfVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ibf ibfVarI;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (ibfVarI = i(childAt)) != null && ibfVarI.b == this.x0) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        ibf ibfVarI;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (ibfVarI = i(childAt)) != null && ibfVarI.b == this.x0) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        jbf jbfVar = (jbf) layoutParams;
        boolean z = jbfVar.a | (view.getClass().getAnnotation(hbf.class) != null);
        jbfVar.a = z;
        if (!this.L0) {
            super.addView(view, i, layoutParams);
        } else {
            if (z) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            jbfVar.d = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    public final void b(kbf kbfVar) {
        if (this.j1 == null) {
            this.j1 = new ArrayList();
        }
        this.j1.add(kbfVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(int r8) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            android.view.View r0 = r7.findFocus()
            r1 = 0
            if (r0 != r7) goto L9
        L7:
            r0 = r1
            goto L2b
        L9:
            if (r0 == 0) goto L2b
            android.view.ViewParent r2 = r0.getParent()
        Lf:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1b
            if (r2 != r7) goto L16
            goto L2b
        L16:
            android.view.ViewParent r2 = r2.getParent()
            goto Lf
        L1b:
            android.view.ViewParent r0 = r0.getParent()
        L1f:
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L7
            r0.getClass()
            android.view.ViewParent r0 = r0.getParent()
            goto L1f
        L2b:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r7, r0, r8)
            r2 = 1
            r3 = 0
            r4 = 66
            r5 = 17
            if (r1 == 0) goto L7e
            if (r1 == r0) goto L7e
            android.graphics.Rect r6 = r7.o
            if (r8 != r5) goto L62
            android.graphics.Rect r4 = r7.h(r6, r1)
            int r4 = r4.left
            android.graphics.Rect r5 = r7.h(r6, r0)
            int r5 = r5.left
            if (r0 == 0) goto L5c
            if (r4 < r5) goto L5c
            int r0 = r7.x0
            if (r0 <= 0) goto L98
            int r0 = r0 - r2
            r7.N0 = r3
            r7.v(r0, r3, r2, r3)
            goto L99
        L5c:
            boolean r0 = r1.requestFocus()
        L60:
            r3 = r0
            goto L9a
        L62:
            if (r8 != r4) goto L9a
            android.graphics.Rect r2 = r7.h(r6, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r7.h(r6, r0)
            int r3 = r3.left
            if (r0 == 0) goto L79
            if (r2 > r3) goto L79
            boolean r0 = r7.n()
            goto L60
        L79:
            boolean r0 = r1.requestFocus()
            goto L60
        L7e:
            if (r8 == r5) goto L8d
            if (r8 != r2) goto L83
            goto L8d
        L83:
            if (r8 == r4) goto L88
            r0 = 2
            if (r8 != r0) goto L9a
        L88:
            boolean r3 = r7.n()
            goto L9a
        L8d:
            int r0 = r7.x0
            if (r0 <= 0) goto L98
            int r0 = r0 - r2
            r7.N0 = r3
            r7.v(r0, r3, r2, r3)
            goto L99
        L98:
            r2 = r3
        L99:
            r3 = r2
        L9a:
            if (r3 == 0) goto La3
            int r8 = android.view.SoundEffectConstants.getContantForFocusDirection(r8)
            r7.playSoundEffect(r8)
        La3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.c(int):boolean");
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.w0 == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.I0)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.J0));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof jbf) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.C0 = true;
        Scroller scroller = this.B0;
        if (scroller.isFinished() || !scroller.computeScrollOffset()) {
            e(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = scroller.getCurrX();
        int currY = scroller.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!o(currX)) {
                scroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = eaf.a;
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r6) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            boolean r0 = super.dispatchKeyEvent(r6)
            r1 = 1
            if (r0 != 0) goto L66
            int r0 = r6.getAction()
            r2 = 0
            if (r0 != 0) goto L61
            int r0 = r6.getKeyCode()
            r3 = 21
            r4 = 2
            if (r0 == r3) goto L48
            r3 = 22
            if (r0 == r3) goto L36
            r3 = 61
            if (r0 == r3) goto L20
            goto L61
        L20:
            boolean r0 = r6.hasNoModifiers()
            if (r0 == 0) goto L2b
            boolean r5 = r5.c(r4)
            goto L62
        L2b:
            boolean r6 = r6.hasModifiers(r1)
            if (r6 == 0) goto L61
            boolean r5 = r5.c(r1)
            goto L62
        L36:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L41
            boolean r5 = r5.n()
            goto L62
        L41:
            r6 = 66
            boolean r5 = r5.c(r6)
            goto L62
        L48:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L5a
            int r6 = r5.x0
            if (r6 <= 0) goto L61
            int r6 = r6 - r1
            r5.N0 = r2
            r5.v(r6, r2, r1, r2)
            r5 = r1
            goto L62
        L5a:
            r6 = 17
            boolean r5 = r5.c(r6)
            goto L62
        L61:
            r5 = r2
        L62:
            if (r5 == 0) goto L65
            goto L66
        L65:
            r1 = r2
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ibf ibfVarI;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (ibfVarI = i(childAt)) != null && ibfVarI.b == this.x0 && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        tia tiaVar;
        EdgeEffect edgeEffect = this.f1;
        EdgeEffect edgeEffect2 = this.e1;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (tiaVar = this.w0) != null && tiaVar.b() > 1)) {
            if (!edgeEffect2.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.I0 * width);
                edgeEffect2.setSize(height, width);
                zDraw = edgeEffect2.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!edgeEffect.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.J0 + 1.0f)) * width2);
                edgeEffect.setSize(height2, width2);
                zDraw |= edgeEffect.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            edgeEffect2.finish();
            edgeEffect.finish();
        }
        if (zDraw) {
            WeakHashMap weakHashMap = eaf.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.F0;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final void e(boolean z) {
        Scroller scroller = this.B0;
        boolean z2 = this.n1 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!scroller.isFinished()) {
                scroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = scroller.getCurrX();
                int currY = scroller.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        o(currX);
                    }
                }
            }
        }
        this.N0 = false;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            ibf ibfVar = (ibf) arrayList.get(i);
            if (ibfVar.c) {
                ibfVar.c = false;
                z2 = true;
            }
            i++;
        }
        if (z2) {
            lde ldeVar = this.m1;
            if (!z) {
                ldeVar.run();
            } else {
                WeakHashMap weakHashMap = eaf.a;
                postOnAnimation(ldeVar);
            }
        }
    }

    public final void f() {
        fi5 fi5Var;
        hd0 hd0Var;
        int iB = this.w0.b();
        this.a = iB;
        ArrayList arrayList = this.b;
        boolean z = arrayList.size() < (this.O0 * 2) + 1 && arrayList.size() < iB;
        int iMax = this.x0;
        int i = 0;
        boolean z2 = false;
        while (i < arrayList.size()) {
            ibf ibfVar = (ibf) arrayList.get(i);
            int iC = this.w0.c(ibfVar.a);
            if (iC != -1) {
                if (iC == -2) {
                    arrayList.remove(i);
                    i--;
                    if (!z2) {
                        this.w0.f(this);
                        z2 = true;
                    }
                    this.w0.a(this, ibfVar.b, ibfVar.a);
                    int i2 = this.x0;
                    if (i2 == ibfVar.b) {
                        iMax = Math.max(0, Math.min(i2, iB - 1));
                    }
                } else {
                    int i3 = ibfVar.b;
                    if (i3 != iC) {
                        if (i3 == this.x0) {
                            iMax = iC;
                        }
                        ibfVar.b = iC;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2 && (hd0Var = (fi5Var = (fi5) this.w0).d) != null) {
            if (hd0Var.g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            hd0Var.q.B(hd0Var, true);
            fi5Var.d = null;
        }
        Collections.sort(arrayList, p1);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                jbf jbfVar = (jbf) getChildAt(i4).getLayoutParams();
                if (!jbfVar.a) {
                    jbfVar.c = 0.0f;
                }
            }
            v(iMax, 0, false, true);
            requestLayout();
        }
    }

    public final void g(int i) {
        kbf kbfVar = this.k1;
        if (kbfVar != null) {
            kbfVar.m(i);
        }
        ArrayList arrayList = this.j1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                kbf kbfVar2 = (kbf) this.j1.get(i2);
                if (kbfVar2 != null) {
                    kbfVar2.m(i);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        jbf jbfVar = new jbf(-1, -1);
        jbfVar.c = 0.0f;
        return jbfVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public tia getAdapter() {
        return this.w0;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public int getCurrentItem() {
        return this.x0;
    }

    public int getOffscreenPageLimit() {
        return this.O0;
    }

    public int getPageMargin() {
        return this.E0;
    }

    public final Rect h(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public final ibf i(View view) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return null;
            }
            ibf ibfVar = (ibf) arrayList.get(i);
            tia tiaVar = this.w0;
            a aVar = ibfVar.a;
            ((fi5) tiaVar).getClass();
            if (aVar.l0() == view) {
                return ibfVar;
            }
            i++;
        }
    }

    public final ibf j() {
        ibf ibfVar;
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.E0 / clientWidth : 0.0f;
        int i2 = 0;
        boolean z = true;
        ibf ibfVar2 = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return ibfVar2;
            }
            ibf ibfVar3 = (ibf) arrayList.get(i2);
            if (z || ibfVar3.b == (i = i3 + 1)) {
                ibfVar = ibfVar3;
            } else {
                float f4 = f + f3 + f2;
                ibf ibfVar4 = this.c;
                ibfVar4.e = f4;
                ibfVar4.b = i;
                this.w0.getClass();
                ibfVar4.d = 1.0f;
                i2--;
                ibfVar = ibfVar4;
            }
            f = ibfVar.e;
            float f5 = ibfVar.d + f + f2;
            if (!z && scrollX < f) {
                return ibfVar2;
            }
            if (scrollX < f5 || i2 == arrayList.size() - 1) {
                break;
            }
            int i4 = ibfVar.b;
            float f6 = ibfVar.d;
            i2++;
            z = false;
            ibf ibfVar5 = ibfVar;
            i3 = i4;
            f3 = f6;
            ibfVar2 = ibfVar5;
        }
        return ibfVar;
    }

    public final ibf k(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return null;
            }
            ibf ibfVar = (ibf) arrayList.get(i2);
            if (ibfVar.b == i) {
                return ibfVar;
            }
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(int r12, float r13, int r14) {
        /*
            r11 = this;
            int r14 = r11.i1
            r0 = 0
            r1 = 1
            if (r14 <= 0) goto L6c
            int r14 = r11.getScrollX()
            int r2 = r11.getPaddingLeft()
            int r3 = r11.getPaddingRight()
            int r4 = r11.getWidth()
            int r5 = r11.getChildCount()
            r6 = r0
        L1b:
            if (r6 >= r5) goto L6c
            android.view.View r7 = r11.getChildAt(r6)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            jbf r8 = (defpackage.jbf) r8
            boolean r9 = r8.a
            if (r9 != 0) goto L2c
            goto L69
        L2c:
            int r8 = r8.b
            r8 = r8 & 7
            if (r8 == r1) goto L50
            r9 = 3
            if (r8 == r9) goto L4a
            r9 = 5
            if (r8 == r9) goto L3a
            r8 = r2
            goto L5d
        L3a:
            int r8 = r4 - r3
            int r9 = r7.getMeasuredWidth()
            int r8 = r8 - r9
            int r9 = r7.getMeasuredWidth()
            int r3 = r3 + r9
        L46:
            r10 = r8
            r8 = r2
            r2 = r10
            goto L5d
        L4a:
            int r8 = r7.getWidth()
            int r8 = r8 + r2
            goto L5d
        L50:
            int r8 = r7.getMeasuredWidth()
            int r8 = r4 - r8
            int r8 = r8 / 2
            int r8 = java.lang.Math.max(r8, r2)
            goto L46
        L5d:
            int r2 = r2 + r14
            int r9 = r7.getLeft()
            int r2 = r2 - r9
            if (r2 == 0) goto L68
            r7.offsetLeftAndRight(r2)
        L68:
            r2 = r8
        L69:
            int r6 = r6 + 1
            goto L1b
        L6c:
            kbf r14 = r11.k1
            if (r14 == 0) goto L73
            r14.q(r12, r13)
        L73:
            java.util.ArrayList r14 = r11.j1
            if (r14 == 0) goto L8d
            int r14 = r14.size()
        L7b:
            if (r0 >= r14) goto L8d
            java.util.ArrayList r2 = r11.j1
            java.lang.Object r2 = r2.get(r0)
            kbf r2 = (defpackage.kbf) r2
            if (r2 == 0) goto L8a
            r2.q(r12, r13)
        L8a:
            int r0 = r0 + 1
            goto L7b
        L8d:
            r11.h1 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.l(int, float, int):void");
    }

    public final void m(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.Y0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.U0 = motionEvent.getX(i);
            this.Y0 = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.Z0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean n() throws Resources.NotFoundException {
        tia tiaVar = this.w0;
        if (tiaVar == null || this.x0 >= tiaVar.b() - 1) {
            return false;
        }
        int i = this.x0 + 1;
        this.N0 = false;
        v(i, 0, true, false);
        return true;
    }

    public final boolean o(int i) {
        if (this.b.size() == 0) {
            if (this.g1) {
                return false;
            }
            this.h1 = false;
            l(0, 0.0f, 0);
            if (this.h1) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ibf ibfVarJ = j();
        int clientWidth = getClientWidth();
        int i2 = this.E0;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = ibfVarJ.b;
        float f2 = ((i / f) - ibfVarJ.e) / (ibfVarJ.d + (i2 / f));
        this.h1 = false;
        l(i4, f2, (int) (i3 * f2));
        if (this.h1) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.m1);
        Scroller scroller = this.B0;
        if (scroller != null && !scroller.isFinished()) {
            this.B0.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ArrayList arrayList;
        float f2;
        super.onDraw(canvas);
        if (this.E0 <= 0 || this.F0 == null) {
            return;
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2.size() <= 0 || this.w0 == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f3 = this.E0 / width;
        int i2 = 0;
        ibf ibfVar = (ibf) arrayList2.get(0);
        float f4 = ibfVar.e;
        int size = arrayList2.size();
        int i3 = ibfVar.b;
        int i4 = ((ibf) arrayList2.get(size - 1)).b;
        while (i3 < i4) {
            while (true) {
                i = ibfVar.b;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                ibfVar = (ibf) arrayList2.get(i2);
            }
            if (i3 == i) {
                float f5 = ibfVar.e;
                float f6 = ibfVar.d;
                f = (f5 + f6) * width;
                f4 = f5 + f6 + f3;
            } else {
                this.w0.getClass();
                f = (f4 + 1.0f) * width;
                f4 = 1.0f + f3 + f4;
            }
            if (this.E0 + f > scrollX) {
                arrayList = arrayList2;
                f2 = f3;
                this.F0.setBounds(Math.round(f), this.G0, Math.round(this.E0 + f), this.H0);
                this.F0.draw(canvas);
            } else {
                arrayList = arrayList2;
                f2 = f3;
            }
            if (f > scrollX + r3) {
                return;
            }
            i3++;
            arrayList2 = arrayList;
            f3 = f2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int i = this.T0;
        Scroller scroller = this.B0;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            t();
            return false;
        }
        if (action != 0) {
            if (this.P0) {
                return true;
            }
            if (this.Q0) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.W0 = x;
            this.U0 = x;
            float y = motionEvent.getY();
            this.X0 = y;
            this.V0 = y;
            this.Y0 = motionEvent.getPointerId(0);
            this.Q0 = false;
            this.C0 = true;
            scroller.computeScrollOffset();
            if (this.n1 != 2 || Math.abs(scroller.getFinalX() - scroller.getCurrX()) <= this.d1) {
                e(false);
                this.P0 = false;
            } else {
                scroller.abortAnimation();
                this.N0 = false;
                q();
                this.P0 = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i2 = this.Y0;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.U0;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.X0);
                if (f != 0.0f) {
                    float f2 = this.U0;
                    if ((f2 >= this.S0 || f <= 0.0f) && ((f2 <= getWidth() - this.S0 || f >= 0.0f) && d((int) f, (int) x2, (int) y2, this, false))) {
                        this.U0 = x2;
                        this.V0 = y2;
                        this.Q0 = true;
                        return false;
                    }
                }
                float f3 = i;
                if (fAbs > f3 && fAbs * 0.5f > fAbs2) {
                    this.P0 = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f4 = this.W0;
                    float f5 = i;
                    this.U0 = f > 0.0f ? f4 + f5 : f4 - f5;
                    this.V0 = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f3) {
                    this.Q0 = true;
                }
                if (this.P0 && p(x2)) {
                    WeakHashMap weakHashMap = eaf.a;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            m(motionEvent);
        }
        if (this.Z0 == null) {
            this.Z0 = VelocityTracker.obtain();
        }
        this.Z0.addMovement(motionEvent);
        return this.P0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        jbf jbfVar;
        jbf jbfVar2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.S0 = Math.min(measuredWidth / 10, this.R0);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (jbfVar2 = (jbf) childAt.getLayoutParams()) != null && jbfVar2.a) {
                int i6 = jbfVar2.b;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) jbfVar2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) jbfVar2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.K0 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.L0 = true;
        q();
        this.L0 = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((jbfVar = (jbf) childAt2.getLayoutParams()) == null || !jbfVar.a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * jbfVar.c), 1073741824), this.K0);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        ibf ibfVarI;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (ibfVarI = i(childAt)) != null && ibfVarI.b == this.x0 && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof lbf)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        lbf lbfVar = (lbf) parcelable;
        super.onRestoreInstanceState(lbfVar.a);
        tia tiaVar = this.w0;
        ClassLoader classLoader = lbfVar.X;
        if (tiaVar != null) {
            tiaVar.e(lbfVar.o, classLoader);
            v(lbfVar.c, 0, false, true);
        } else {
            this.y0 = lbfVar.c;
            this.z0 = lbfVar.o;
            this.A0 = classLoader;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle;
        lbf lbfVar = new lbf(super.onSaveInstanceState());
        lbfVar.c = this.x0;
        tia tiaVar = this.w0;
        if (tiaVar != null) {
            fi5 fi5Var = (fi5) tiaVar;
            if (fi5Var.f || fi5Var.e.g() <= 0) {
                bundle = null;
            } else {
                kr7 kr7Var = fi5Var.e;
                kr7Var.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                synchronized (kr7Var.c) {
                    for (Map.Entry entry : ((LinkedHashMap) kr7Var.b.b).entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = fi5Var.g.keySet().iterator();
                while (it.hasNext()) {
                    linkedHashMap.remove((String) it.next());
                }
                ei5[] ei5VarArr = new ei5[linkedHashMap.size()];
                linkedHashMap.values().toArray(ei5VarArr);
                bundle = new Bundle();
                bundle.putParcelableArray("states", ei5VarArr);
            }
            for (String str : fi5Var.g.keySet()) {
                a aVar = (a) fi5Var.g.get(str);
                if (aVar != null && aVar.p0()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    fi5Var.c.W(bundle, "f" + str, aVar);
                }
            }
            lbfVar.o = bundle;
        }
        return lbfVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.E0;
            s(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean p(float f) {
        boolean z;
        boolean z2;
        float f2 = this.U0 - f;
        this.U0 = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.I0 * clientWidth;
        float f4 = this.J0 * clientWidth;
        ArrayList arrayList = this.b;
        boolean z3 = false;
        ibf ibfVar = (ibf) arrayList.get(0);
        ibf ibfVar2 = (ibf) rf0.e(arrayList, 1);
        if (ibfVar.b != 0) {
            f3 = ibfVar.e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (ibfVar2.b != this.w0.b() - 1) {
            f4 = ibfVar2.e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.e1.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f1.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.U0 = (scrollX - i) + this.U0;
        scrollTo(i, getScrollY());
        o(i);
        return z3;
    }

    public final void q() {
        r(this.x0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bc A[PHI: r7 r11 r12
  0x00bc: PHI (r7v21 int) = (r7v20 int), (r7v9 int), (r7v24 int) binds: [B:62:0x00de, B:59:0x00ca, B:51:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x00bc: PHI (r11v36 float) = (r11v34 float), (r11v35 float), (r11v3 float) binds: [B:62:0x00de, B:59:0x00ca, B:51:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x00bc: PHI (r12v29 int) = (r12v1 int), (r12v28 int), (r12v32 int) binds: [B:62:0x00de, B:59:0x00ca, B:51:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013c A[PHI: r3 r12
  0x013c: PHI (r3v26 float) = (r3v24 float), (r3v25 float), (r3v23 float) binds: [B:96:0x0163, B:93:0x014d, B:86:0x0133] A[DONT_GENERATE, DONT_INLINE]
  0x013c: PHI (r12v26 int) = (r12v24 int), (r12v25 int), (r12v23 int) binds: [B:96:0x0163, B:93:0x014d, B:86:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 924
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.r(int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.L0) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final void s(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.b.isEmpty()) {
            if (!this.B0.isFinished()) {
                this.B0.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        ibf ibfVarK = k(this.x0);
        int iMin = (int) ((ibfVarK != null ? Math.min(ibfVarK.e, this.J0) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            e(false);
            scrollTo(iMin, getScrollY());
        }
    }

    public void setAdapter(tia tiaVar) throws Resources.NotFoundException {
        ArrayList arrayList;
        tia tiaVar2 = this.w0;
        if (tiaVar2 != null) {
            synchronized (tiaVar2) {
                tiaVar2.b = null;
            }
            this.w0.f(this);
            int i = 0;
            while (true) {
                arrayList = this.b;
                if (i >= arrayList.size()) {
                    break;
                }
                ibf ibfVar = (ibf) arrayList.get(i);
                this.w0.a(this, ibfVar.b, ibfVar.a);
                i++;
            }
            fi5 fi5Var = (fi5) this.w0;
            hd0 hd0Var = fi5Var.d;
            if (hd0Var != null) {
                if (hd0Var.g) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                hd0Var.q.B(hd0Var, true);
                fi5Var.d = null;
            }
            arrayList.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((jbf) getChildAt(i2).getLayoutParams()).a) {
                    removeViewAt(i2);
                    i2--;
                }
                i2++;
            }
            this.x0 = 0;
            scrollTo(0, 0);
        }
        this.w0 = tiaVar;
        this.a = 0;
        if (tiaVar != null) {
            if (this.D0 == null) {
                this.D0 = new cx3(3, this);
            }
            tia tiaVar3 = this.w0;
            cx3 cx3Var = this.D0;
            synchronized (tiaVar3) {
                tiaVar3.b = cx3Var;
            }
            this.N0 = false;
            boolean z = this.g1;
            this.g1 = true;
            this.a = this.w0.b();
            if (this.y0 >= 0) {
                this.w0.e(this.z0, this.A0);
                v(this.y0, 0, false, true);
                this.y0 = -1;
                this.z0 = null;
                this.A0 = null;
            } else if (z) {
                requestLayout();
            } else {
                q();
            }
        }
        ArrayList arrayList2 = this.l1;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        int size = this.l1.size();
        for (int i3 = 0; i3 < size; i3++) {
            f9e f9eVar = (f9e) this.l1.get(i3);
            TabLayout tabLayout = f9eVar.b;
            if (tabLayout.g1 == this) {
                tabLayout.p(tiaVar, f9eVar.a);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.N0 = false;
        v(i, 0, !this.g1, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            i = 1;
        }
        if (i != this.O0) {
            this.O0 = i;
            q();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(kbf kbfVar) {
        this.k1 = kbfVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.E0;
        this.E0 = i;
        int width = getWidth();
        s(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.F0 = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.n1 == i) {
            return;
        }
        this.n1 = i;
        kbf kbfVar = this.k1;
        if (kbfVar != null) {
            kbfVar.k(i);
        }
        ArrayList arrayList = this.j1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                kbf kbfVar2 = (kbf) this.j1.get(i2);
                if (kbfVar2 != null) {
                    kbfVar2.k(i);
                }
            }
        }
    }

    public final boolean t() {
        this.Y0 = -1;
        this.P0 = false;
        this.Q0 = false;
        VelocityTracker velocityTracker = this.Z0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.Z0 = null;
        }
        this.e1.onRelease();
        this.f1.onRelease();
        return this.e1.isFinished() || this.f1.isFinished();
    }

    public final void u(int i, int i2, boolean z, boolean z2) {
        int scrollX;
        int iAbs;
        Scroller scroller = this.B0;
        ibf ibfVarK = k(i);
        int iMax = ibfVarK != null ? (int) (Math.max(this.I0, Math.min(ibfVarK.e, this.J0)) * getClientWidth()) : 0;
        if (!z) {
            if (z2) {
                g(i);
            }
            e(false);
            scrollTo(iMax, 0);
            o(iMax);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                scrollX = this.C0 ? scroller.getCurrX() : scroller.getStartX();
                scroller.abortAnimation();
                setScrollingCacheEnabled(false);
            }
            int i3 = scrollX;
            int scrollY = getScrollY();
            int i4 = iMax - i3;
            int i5 = 0 - scrollY;
            if (i4 == 0 && i5 == 0) {
                e(false);
                q();
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i6 = clientWidth / 2;
                float f = clientWidth;
                float f2 = i6;
                float fSin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i4) * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                int iAbs2 = Math.abs(i2);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                } else {
                    this.w0.getClass();
                    iAbs = (int) (((Math.abs(i4) / ((f * 1.0f) + this.E0)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, 600);
                this.C0 = false;
                this.B0.startScroll(i3, scrollY, i4, i5, iMin);
                WeakHashMap weakHashMap = eaf.a;
                postInvalidateOnAnimation();
            }
        }
        if (z2) {
            g(i);
        }
    }

    public final void v(int i, int i2, boolean z, boolean z2) throws Resources.NotFoundException {
        tia tiaVar = this.w0;
        if (tiaVar == null || tiaVar.b() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList arrayList = this.b;
        if (!z2 && this.x0 == i && arrayList.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.w0.b()) {
            i = this.w0.b() - 1;
        }
        int i3 = this.O0;
        int i4 = this.x0;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((ibf) arrayList.get(i5)).c = true;
            }
        }
        boolean z3 = this.x0 != i;
        if (!this.g1) {
            r(i);
            u(i, i2, z, z3);
        } else {
            this.x0 = i;
            if (z3) {
                g(i);
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.F0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        jbf jbfVar = new jbf(context, attributeSet);
        jbfVar.c = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o1);
        jbfVar.b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return jbfVar;
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(gq3.b(getContext(), i));
    }
}
