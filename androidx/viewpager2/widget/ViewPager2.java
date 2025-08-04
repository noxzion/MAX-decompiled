package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.a;
import defpackage.c85;
import defpackage.cpc;
import defpackage.dpc;
import defpackage.eaf;
import defpackage.f6c;
import defpackage.hg0;
import defpackage.j8e;
import defpackage.k6c;
import defpackage.lrd;
import defpackage.mbf;
import defpackage.nbf;
import defpackage.obf;
import defpackage.pbf;
import defpackage.qbf;
import defpackage.rbf;
import defpackage.sbf;
import defpackage.sia;
import defpackage.tbf;
import defpackage.tvb;
import defpackage.ubf;
import defpackage.ui0;
import defpackage.vbf;
import defpackage.wbf;
import defpackage.x3a;
import defpackage.z9f;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {
    public Parcelable A0;
    public vbf B0;
    public ubf C0;
    public dpc D0;
    public hg0 E0;
    public c85 F0;
    public sia G0;
    public k6c H0;
    public boolean I0;
    public boolean J0;
    public int K0;
    public j8e L0;
    public final Rect a;
    public final Rect b;
    public final hg0 c;
    public int o;
    public boolean w0;
    public final mbf x0;
    public pbf y0;
    public int z0;

    public ViewPager2(Context context) {
        super(context);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new hg0();
        this.w0 = false;
        this.x0 = new mbf(0, this);
        this.z0 = -1;
        this.H0 = null;
        this.I0 = false;
        this.J0 = true;
        this.K0 = -1;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        int i = 0;
        int i2 = 1;
        j8e j8eVar = new j8e();
        j8eVar.o = this;
        j8eVar.a = new rbf(j8eVar);
        j8eVar.b = new sbf(j8eVar);
        this.L0 = j8eVar;
        vbf vbfVar = new vbf(this, context);
        this.B0 = vbfVar;
        vbfVar.setId(View.generateViewId());
        this.B0.setDescendantFocusability(131072);
        pbf pbfVar = new pbf(this);
        this.y0 = pbfVar;
        this.B0.setLayoutManager(pbfVar);
        this.B0.setScrollingTouchSlop(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, tvb.ViewPager2);
        int[] iArr = tvb.ViewPager2;
        WeakHashMap weakHashMap = eaf.a;
        z9f.d(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(tvb.ViewPager2_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.B0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.B0.k(new obf());
            dpc dpcVar = new dpc(this);
            this.D0 = dpcVar;
            this.F0 = new c85(this, dpcVar, this.B0);
            ubf ubfVar = new ubf(this);
            this.C0 = ubfVar;
            ubfVar.a(this.B0);
            this.B0.m(this.D0);
            hg0 hg0Var = new hg0();
            this.E0 = hg0Var;
            this.D0.a = hg0Var;
            nbf nbfVar = new nbf(this, i);
            nbf nbfVar2 = new nbf(this, i2);
            ((ArrayList) hg0Var.b).add(nbfVar);
            ((ArrayList) this.E0.b).add(nbfVar2);
            this.L0.z(this.B0);
            hg0 hg0Var2 = this.E0;
            ((ArrayList) hg0Var2.b).add(this.c);
            sia siaVar = new sia(this.y0);
            this.G0 = siaVar;
            ((ArrayList) this.E0.b).add(siaVar);
            vbf vbfVar2 = this.B0;
            attachViewToParent(vbfVar2, 0, vbfVar2.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(qbf qbfVar) {
        ((ArrayList) this.c.b).add(qbfVar);
    }

    public final void c() {
        if (this.G0.b == null) {
            return;
        }
        dpc dpcVar = this.D0;
        dpcVar.g();
        cpc cpcVar = dpcVar.g;
        double d = cpcVar.b + cpcVar.a;
        int i = (int) d;
        float f = (float) (d - i);
        this.G0.b(i, f, Math.round(getPageSize() * f));
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.B0.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.B0.canScrollVertically(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        f6c adapter;
        if (this.z0 == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.A0;
        if (parcelable != null) {
            if (adapter instanceof lrd) {
                ((lrd) adapter).c(parcelable);
            }
            this.A0 = null;
        }
        int iMax = Math.max(0, Math.min(this.z0, adapter.j() - 1));
        this.o = iMax;
        this.z0 = -1;
        this.B0.x0(iMax);
        this.L0.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof wbf) {
            int i = ((wbf) parcelable).a;
            sparseArray.put(this.B0.getId(), (Parcelable) sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        d();
    }

    public final void e(int i, boolean z) {
        if (this.F0.b.m) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        f(i, z);
    }

    public final void f(int i, boolean z) {
        f6c adapter = getAdapter();
        if (adapter == null) {
            if (this.z0 != -1) {
                this.z0 = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.j() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.j() - 1);
        int i2 = this.o;
        if (iMin == i2 && this.D0.f == 0) {
            return;
        }
        if (iMin == i2 && z) {
            return;
        }
        double d = i2;
        this.o = iMin;
        this.L0.I();
        dpc dpcVar = this.D0;
        if (dpcVar.f != 0) {
            dpcVar.g();
            cpc cpcVar = dpcVar.g;
            d = cpcVar.b + cpcVar.a;
        }
        dpc dpcVar2 = this.D0;
        dpcVar2.getClass();
        dpcVar2.e = z ? 2 : 3;
        dpcVar2.m = false;
        boolean z2 = dpcVar2.i != iMin;
        dpcVar2.i = iMin;
        dpcVar2.d(2);
        if (z2) {
            dpcVar2.c(iMin);
        }
        if (!z) {
            this.B0.x0(iMin);
            return;
        }
        double d2 = iMin;
        if (Math.abs(d2 - d) <= 3.0d) {
            this.B0.B0(iMin);
            return;
        }
        this.B0.x0(d2 > d ? iMin - 3 : iMin + 3);
        vbf vbfVar = this.B0;
        vbfVar.post(new ui0(vbfVar, iMin));
    }

    public final void g(qbf qbfVar) {
        ((ArrayList) this.c.b).remove(qbfVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.L0.getClass();
        this.L0.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public f6c getAdapter() {
        return this.B0.getAdapter();
    }

    public int getCurrentItem() {
        return this.o;
    }

    public int getItemDecorationCount() {
        return this.B0.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.K0;
    }

    public int getOrientation() {
        return this.y0.p == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        vbf vbfVar = this.B0;
        if (getOrientation() == 0) {
            height = vbfVar.getWidth() - vbfVar.getPaddingLeft();
            paddingBottom = vbfVar.getPaddingRight();
        } else {
            height = vbfVar.getHeight() - vbfVar.getPaddingTop();
            paddingBottom = vbfVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.D0.f;
    }

    public final void h() {
        ubf ubfVar = this.C0;
        if (ubfVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewI = ubfVar.i(this.y0);
        if (viewI == null) {
            return;
        }
        this.y0.getClass();
        int iM = a.M(viewI);
        if (iM != this.o && getScrollState() == 0) {
            this.E0.c(iM);
        }
        this.w0 = false;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int iJ;
        int iJ2;
        int iJ3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.L0.o;
        if (viewPager2.getAdapter() == null) {
            iJ = 0;
            iJ2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            iJ = viewPager2.getAdapter().j();
            iJ2 = 1;
        } else {
            iJ2 = viewPager2.getAdapter().j();
            iJ = 1;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) x3a.D(iJ, iJ2, 0).b);
        f6c adapter = viewPager2.getAdapter();
        if (adapter == null || (iJ3 = adapter.j()) == 0 || !viewPager2.J0) {
            return;
        }
        if (viewPager2.o > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.o < iJ3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.B0.getMeasuredWidth();
        int measuredHeight = this.B0.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.a;
        rect.left = paddingLeft;
        rect.right = (i3 - i) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i4 - i2) - getPaddingBottom();
        Rect rect2 = this.b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.B0.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.w0) {
            h();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        measureChild(this.B0, i, i2);
        int measuredWidth = this.B0.getMeasuredWidth();
        int measuredHeight = this.B0.getMeasuredHeight();
        int measuredState = this.B0.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof wbf)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        wbf wbfVar = (wbf) parcelable;
        super.onRestoreInstanceState(wbfVar.getSuperState());
        this.z0 = wbfVar.b;
        this.A0 = wbfVar.c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        wbf wbfVar = new wbf(super.onSaveInstanceState());
        wbfVar.a = this.B0.getId();
        int i = this.z0;
        if (i == -1) {
            i = this.o;
        }
        wbfVar.b = i;
        Parcelable parcelable = this.A0;
        if (parcelable != null) {
            wbfVar.c = parcelable;
        } else {
            Object adapter = this.B0.getAdapter();
            if (adapter instanceof lrd) {
                wbfVar.c = ((lrd) adapter).a();
            }
        }
        return wbfVar;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        this.L0.getClass();
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        j8e j8eVar = this.L0;
        j8eVar.getClass();
        if (i != 8192 && i != 4096) {
            throw new IllegalStateException();
        }
        ViewPager2 viewPager2 = (ViewPager2) j8eVar.o;
        int currentItem = i == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.J0) {
            viewPager2.f(currentItem, true);
        }
        return true;
    }

    public void setAdapter(f6c f6cVar) {
        f6c adapter = this.B0.getAdapter();
        j8e j8eVar = this.L0;
        if (adapter != null) {
            adapter.B((mbf) j8eVar.c);
        } else {
            j8eVar.getClass();
        }
        mbf mbfVar = this.x0;
        if (adapter != null) {
            adapter.B(mbfVar);
        }
        this.B0.setAdapter(f6cVar);
        this.o = 0;
        d();
        j8e j8eVar2 = this.L0;
        j8eVar2.I();
        if (f6cVar != null) {
            f6cVar.z((mbf) j8eVar2.c);
        }
        if (f6cVar != null) {
            f6cVar.z(mbfVar);
        }
    }

    public void setCurrentItem(int i) {
        e(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.L0.I();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.K0 = i;
        this.B0.requestLayout();
    }

    public void setOrientation(int i) {
        this.y0.o1(i);
        this.L0.I();
    }

    public void setPageTransformer(tbf tbfVar) {
        if (tbfVar != null) {
            if (!this.I0) {
                this.H0 = this.B0.getItemAnimator();
                this.I0 = true;
            }
            this.B0.setItemAnimator(null);
        } else if (this.I0) {
            this.B0.setItemAnimator(this.H0);
            this.H0 = null;
            this.I0 = false;
        }
        sia siaVar = this.G0;
        if (tbfVar == siaVar.b) {
            return;
        }
        siaVar.b = tbfVar;
        c();
    }

    public void setUserInputEnabled(boolean z) {
        this.J0 = z;
        this.L0.I();
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new hg0();
        this.w0 = false;
        this.x0 = new mbf(0, this);
        this.z0 = -1;
        this.H0 = null;
        this.I0 = false;
        this.J0 = true;
        this.K0 = -1;
        a(context, attributeSet);
    }
}
