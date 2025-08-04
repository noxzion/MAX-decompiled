package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.LogPrinter;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import java.util.Arrays;
import java.util.WeakHashMap;
import ru.ok.messages.views.widgets.ContextMenuGridLayout;

/* loaded from: classes.dex */
public abstract class dc6 extends ViewGroup {
    public static final LogPrinter A0 = new LogPrinter(3, dc6.class.getName());
    public static final rb6 B0 = new rb6();
    public static final int C0 = lwb.GridLayout_orientation;
    public static final int D0 = lwb.GridLayout_rowCount;
    public static final int E0 = lwb.GridLayout_columnCount;
    public static final int F0 = lwb.GridLayout_useDefaultMargins;
    public static final int G0 = lwb.GridLayout_alignmentMode;
    public static final int H0 = lwb.GridLayout_rowOrderPreserved;
    public static final int I0 = lwb.GridLayout_columnOrderPreserved;
    public static final sb6 J0 = new sb6(0);
    public static final sb6 K0;
    public static final sb6 L0;
    public static final sb6 M0;
    public static final sb6 N0;
    public static final tb6 O0;
    public static final tb6 P0;
    public static final sb6 Q0;
    public static final sb6 R0;
    public static final sb6 S0;
    public final xb6 a;
    public final xb6 b;
    public int c;
    public boolean o;
    public int w0;
    public final int x0;
    public int y0;
    public Printer z0;

    static {
        sb6 sb6Var = new sb6(1);
        sb6 sb6Var2 = new sb6(2);
        K0 = sb6Var;
        L0 = sb6Var2;
        M0 = sb6Var;
        N0 = sb6Var2;
        O0 = new tb6(sb6Var, sb6Var2);
        P0 = new tb6(sb6Var2, sb6Var);
        Q0 = new sb6(3);
        R0 = new sb6(4);
        S0 = new sb6(5);
    }

    public dc6(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ContextMenuGridLayout contextMenuGridLayout = (ContextMenuGridLayout) this;
        this.a = new xb6(contextMenuGridLayout, true);
        this.b = new xb6(contextMenuGridLayout, false);
        this.c = 0;
        this.o = false;
        this.w0 = 1;
        this.y0 = 0;
        this.z0 = A0;
        this.x0 = context.getResources().getDimensionPixelOffset(smb.default_gap);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lwb.GridLayout);
        try {
            setRowCount(typedArrayObtainStyledAttributes.getInt(D0, Integer.MIN_VALUE));
            setColumnCount(typedArrayObtainStyledAttributes.getInt(E0, Integer.MIN_VALUE));
            setOrientation(typedArrayObtainStyledAttributes.getInt(C0, 0));
            setUseDefaultMargins(typedArrayObtainStyledAttributes.getBoolean(F0, false));
            setAlignmentMode(typedArrayObtainStyledAttributes.getInt(G0, 1));
            setRowOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(H0, true));
            setColumnOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(I0, true));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static n1g d(int i, boolean z) {
        int i2 = (i & (z ? 7 : 112)) >> (z ? 0 : 4);
        return i2 != 1 ? i2 != 3 ? i2 != 5 ? i2 != 7 ? i2 != 8388611 ? i2 != 8388613 ? J0 : N0 : M0 : S0 : z ? P0 : L0 : z ? O0 : K0 : Q0;
    }

    public static void g(String str) {
        throw new IllegalArgumentException(hr1.g(str, ". "));
    }

    public static void k(ac6 ac6Var, int i, int i2, int i3, int i4) {
        zb6 zb6Var = new zb6(i, i2 + i);
        cc6 cc6Var = ac6Var.a;
        ac6Var.a = new cc6(cc6Var.a, zb6Var, cc6Var.c, cc6Var.d);
        zb6 zb6Var2 = new zb6(i3, i4 + i3);
        cc6 cc6Var2 = ac6Var.b;
        ac6Var.b = new cc6(cc6Var2.a, zb6Var2, cc6Var2.c, cc6Var2.d);
    }

    public static cc6 l(int i, int i2, n1g n1gVar, float f) {
        return new cc6(i != Integer.MIN_VALUE, new zb6(i, i2 + i), n1gVar, f);
    }

    public final void a(ac6 ac6Var, boolean z) {
        String str = z ? "column" : "row";
        zb6 zb6Var = (z ? ac6Var.b : ac6Var.a).b;
        int i = zb6Var.a;
        if (i != Integer.MIN_VALUE && i < 0) {
            g(str.concat(" indices must be positive"));
            throw null;
        }
        int i2 = (z ? this.a : this.b).b;
        if (i2 != Integer.MIN_VALUE) {
            if (zb6Var.b > i2) {
                g(str + " indices (start + span) mustn't exceed the " + str + " count");
                throw null;
            }
            if (zb6Var.a() <= i2) {
                return;
            }
            g(str + " span mustn't exceed the " + str + " count");
            throw null;
        }
    }

    public final int b() {
        int childCount = getChildCount();
        int iHashCode = 1;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                iHashCode = ((ac6) childAt.getLayoutParams()).hashCode() + (iHashCode * 31);
            }
        }
        return iHashCode;
    }

    public final void c() {
        int i = this.y0;
        if (i != 0) {
            if (i != b()) {
                this.z0.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
                h();
                c();
                return;
            }
            return;
        }
        boolean z = this.c == 0;
        int i2 = (z ? this.a : this.b).b;
        if (i2 == Integer.MIN_VALUE) {
            i2 = 0;
        }
        int[] iArr = new int[i2];
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            ac6 ac6Var = (ac6) getChildAt(i5).getLayoutParams();
            cc6 cc6Var = z ? ac6Var.a : ac6Var.b;
            zb6 zb6Var = cc6Var.b;
            int iA = zb6Var.a();
            boolean z2 = cc6Var.a;
            if (z2) {
                i3 = zb6Var.a;
            }
            cc6 cc6Var2 = z ? ac6Var.b : ac6Var.a;
            zb6 zb6Var2 = cc6Var2.b;
            int iA2 = zb6Var2.a();
            boolean z3 = cc6Var2.a;
            int i6 = zb6Var2.a;
            if (i2 != 0) {
                iA2 = Math.min(iA2, i2 - (z3 ? Math.min(i6, i2) : 0));
            }
            if (z3) {
                i4 = i6;
            }
            if (i2 != 0) {
                if (!z2 || !z3) {
                    while (true) {
                        int i7 = i4 + iA2;
                        if (i7 <= i2) {
                            for (int i8 = i4; i8 < i7; i8++) {
                                if (iArr[i8] <= i3) {
                                }
                            }
                            break;
                        }
                        if (z3) {
                            i3++;
                        } else if (i7 <= i2) {
                            i4++;
                        } else {
                            i3++;
                            i4 = 0;
                        }
                    }
                }
                Arrays.fill(iArr, Math.min(i4, i2), Math.min(i4 + iA2, i2), i3 + iA);
            }
            if (z) {
                k(ac6Var, i3, iA, i4, iA2);
            } else {
                k(ac6Var, i4, iA2, i3, iA);
            }
            i4 += iA2;
        }
        this.y0 = b();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof ac6)) {
            return false;
        }
        ac6 ac6Var = (ac6) layoutParams;
        a(ac6Var, true);
        a(ac6Var, false);
        return true;
    }

    public final int e(View view, boolean z, boolean z2) {
        int[] iArr;
        if (this.w0 == 1) {
            return f(view, z, z2);
        }
        xb6 xb6Var = z ? this.a : this.b;
        if (z2) {
            if (xb6Var.j == null) {
                xb6Var.j = new int[xb6Var.f() + 1];
            }
            if (!xb6Var.k) {
                xb6Var.c(true);
                xb6Var.k = true;
            }
            iArr = xb6Var.j;
        } else {
            if (xb6Var.l == null) {
                xb6Var.l = new int[xb6Var.f() + 1];
            }
            if (!xb6Var.m) {
                xb6Var.c(false);
                xb6Var.m = true;
            }
            iArr = xb6Var.l;
        }
        ac6 ac6Var = (ac6) view.getLayoutParams();
        zb6 zb6Var = (z ? ac6Var.b : ac6Var.a).b;
        return iArr[z2 ? zb6Var.a : zb6Var.b];
    }

    public final int f(View view, boolean z, boolean z2) {
        ac6 ac6Var = (ac6) view.getLayoutParams();
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) ac6Var).leftMargin : ((ViewGroup.MarginLayoutParams) ac6Var).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) ac6Var).topMargin : ((ViewGroup.MarginLayoutParams) ac6Var).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        int i2 = 0;
        if (this.o) {
            cc6 cc6Var = z ? ac6Var.b : ac6Var.a;
            xb6 xb6Var = z ? this.a : this.b;
            zb6 zb6Var = cc6Var.b;
            if (z) {
                WeakHashMap weakHashMap = eaf.a;
                if (getLayoutDirection() == 1) {
                    z2 = !z2;
                }
            }
            if (z2) {
                int i3 = zb6Var.a;
            } else {
                int i4 = zb6Var.b;
                xb6Var.f();
            }
            if (view.getClass() != vld.class && view.getClass() != Space.class) {
                i2 = this.x0 / 2;
            }
        }
        return i2;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ac6();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ac6 ac6Var = new ac6(context, attributeSet);
        cc6 cc6Var = cc6.e;
        ac6Var.a = cc6Var;
        ac6Var.b = cc6Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lwb.GridLayout_Layout);
        try {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(ac6.d, Integer.MIN_VALUE);
            ((ViewGroup.MarginLayoutParams) ac6Var).leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(ac6.e, dimensionPixelSize);
            ((ViewGroup.MarginLayoutParams) ac6Var).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(ac6.f, dimensionPixelSize);
            ((ViewGroup.MarginLayoutParams) ac6Var).rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(ac6.g, dimensionPixelSize);
            ((ViewGroup.MarginLayoutParams) ac6Var).bottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(ac6.h, dimensionPixelSize);
            typedArrayObtainStyledAttributes.recycle();
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lwb.GridLayout_Layout);
            try {
                int i = typedArrayObtainStyledAttributes.getInt(ac6.o, 0);
                int i2 = typedArrayObtainStyledAttributes.getInt(ac6.i, Integer.MIN_VALUE);
                int i3 = ac6.j;
                int i4 = ac6.c;
                ac6Var.b = l(i2, typedArrayObtainStyledAttributes.getInt(i3, i4), d(i, true), typedArrayObtainStyledAttributes.getFloat(ac6.k, 0.0f));
                ac6Var.a = l(typedArrayObtainStyledAttributes.getInt(ac6.l, Integer.MIN_VALUE), typedArrayObtainStyledAttributes.getInt(ac6.m, i4), d(i, false), typedArrayObtainStyledAttributes.getFloat(ac6.n, 0.0f));
                return ac6Var;
            } finally {
            }
        } finally {
        }
    }

    public int getAlignmentMode() {
        return this.w0;
    }

    public int getColumnCount() {
        return this.a.f();
    }

    public int getOrientation() {
        return this.c;
    }

    public Printer getPrinter() {
        return this.z0;
    }

    public int getRowCount() {
        return this.b.f();
    }

    public boolean getUseDefaultMargins() {
        return this.o;
    }

    public final void h() {
        this.y0 = 0;
        xb6 xb6Var = this.a;
        if (xb6Var != null) {
            xb6Var.l();
        }
        xb6 xb6Var2 = this.b;
        if (xb6Var2 != null) {
            xb6Var2.l();
        }
        if (xb6Var == null || xb6Var2 == null) {
            return;
        }
        xb6Var.m();
        xb6Var2.m();
    }

    public final void i(View view, int i, int i2, int i3, int i4) {
        view.measure(ViewGroup.getChildMeasureSpec(i, e(view, true, false) + e(view, true, true), i3), ViewGroup.getChildMeasureSpec(i2, e(view, false, false) + e(view, false, true), i4));
    }

    public final void j(int i, int i2, boolean z) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                ac6 ac6Var = (ac6) childAt.getLayoutParams();
                if (z) {
                    i(childAt, i, i2, ((ViewGroup.MarginLayoutParams) ac6Var).width, ((ViewGroup.MarginLayoutParams) ac6Var).height);
                } else {
                    boolean z2 = this.c == 0;
                    cc6 cc6Var = z2 ? ac6Var.b : ac6Var.a;
                    if (cc6Var.a(z2) == S0) {
                        int[] iArrH = (z2 ? this.a : this.b).h();
                        zb6 zb6Var = cc6Var.b;
                        int iE = (iArrH[zb6Var.b] - iArrH[zb6Var.a]) - (e(childAt, z2, false) + e(childAt, z2, true));
                        if (z2) {
                            i(childAt, i, i2, iE, ((ViewGroup.MarginLayoutParams) ac6Var).height);
                        } else {
                            i(childAt, i, i2, ((ViewGroup.MarginLayoutParams) ac6Var).width, iE);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xb6 xb6Var;
        xb6 xb6Var2;
        int i5;
        boolean z2;
        int i6;
        View view;
        dc6 dc6Var = this;
        c();
        int i7 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i8 = (i7 - paddingLeft) - paddingRight;
        xb6 xb6Var3 = dc6Var.a;
        xb6Var3.v.a = i8;
        xb6Var3.w.a = -i8;
        boolean z3 = false;
        xb6Var3.q = false;
        xb6Var3.h();
        int i9 = ((i4 - i2) - paddingTop) - paddingBottom;
        xb6 xb6Var4 = dc6Var.b;
        xb6Var4.v.a = i9;
        xb6Var4.w.a = -i9;
        xb6Var4.q = false;
        xb6Var4.h();
        int[] iArrH = xb6Var3.h();
        int[] iArrH2 = xb6Var4.h();
        int i10 = 0;
        for (int childCount = getChildCount(); i10 < childCount; childCount = i6) {
            View childAt = dc6Var.getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                i5 = i10;
                i6 = childCount;
                xb6Var = xb6Var3;
                z2 = z3;
                xb6Var2 = xb6Var4;
            } else {
                ac6 ac6Var = (ac6) childAt.getLayoutParams();
                cc6 cc6Var = ac6Var.b;
                cc6 cc6Var2 = ac6Var.a;
                zb6 zb6Var = cc6Var.b;
                zb6 zb6Var2 = cc6Var2.b;
                int i11 = iArrH[zb6Var.a];
                int i12 = childCount;
                int i13 = iArrH2[zb6Var2.a];
                int i14 = iArrH[zb6Var.b];
                int i15 = iArrH2[zb6Var2.b];
                int i16 = i14 - i11;
                int i17 = i15 - i13;
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                n1g n1gVarA = cc6Var.a(true);
                n1g n1gVarA2 = cc6Var2.a(false);
                w4g w4gVarG = xb6Var3.g();
                xb6Var = xb6Var3;
                yb6 yb6Var = (yb6) ((Object[]) w4gVarG.o)[((int[]) w4gVarG.b)[i10]];
                w4g w4gVarG2 = xb6Var4.g();
                xb6Var2 = xb6Var4;
                yb6 yb6Var2 = (yb6) ((Object[]) w4gVarG2.o)[((int[]) w4gVarG2.b)[i10]];
                int iR = n1gVarA.r(childAt, i16 - yb6Var.d(true));
                int iR2 = n1gVarA2.r(childAt, i17 - yb6Var2.d(true));
                int iE = dc6Var.e(childAt, true, true);
                int iE2 = dc6Var.e(childAt, false, true);
                int iE3 = dc6Var.e(childAt, true, false);
                int i18 = iE + iE3;
                int iE4 = iE2 + dc6Var.e(childAt, false, false);
                i5 = i10;
                z2 = false;
                i6 = i12;
                int iA = yb6Var.a(this, childAt, n1gVarA, measuredWidth + i18, true);
                int iA2 = yb6Var2.a(this, childAt, n1gVarA2, measuredHeight + iE4, false);
                int iU = n1gVarA.u(measuredWidth, i16 - i18);
                int iU2 = n1gVarA2.u(measuredHeight, i17 - iE4);
                int i19 = i11 + iR + iA;
                WeakHashMap weakHashMap = eaf.a;
                int i20 = getLayoutDirection() == 1 ? (((i7 - iU) - paddingRight) - iE3) - i19 : paddingLeft + iE + i19;
                int i21 = paddingTop + i13 + iR2 + iA2 + iE2;
                if (iU == childAt.getMeasuredWidth() && iU2 == childAt.getMeasuredHeight()) {
                    view = childAt;
                } else {
                    view = childAt;
                    view.measure(View.MeasureSpec.makeMeasureSpec(iU, 1073741824), View.MeasureSpec.makeMeasureSpec(iU2, 1073741824));
                }
                view.layout(i20, i21, iU + i20, iU2 + i21);
            }
            i10 = i5 + 1;
            dc6Var = this;
            xb6Var3 = xb6Var;
            xb6Var4 = xb6Var2;
            z3 = z2;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iJ;
        int iJ2;
        c();
        xb6 xb6Var = this.b;
        xb6 xb6Var2 = this.a;
        if (xb6Var2 != null && xb6Var != null) {
            xb6Var2.m();
            xb6Var.m();
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize((-paddingRight) + i), View.MeasureSpec.getMode(i));
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize((-paddingBottom) + i2), View.MeasureSpec.getMode(i2));
        j(iMakeMeasureSpec, iMakeMeasureSpec2, true);
        if (this.c == 0) {
            iJ2 = xb6Var2.j(iMakeMeasureSpec);
            j(iMakeMeasureSpec, iMakeMeasureSpec2, false);
            iJ = xb6Var.j(iMakeMeasureSpec2);
        } else {
            iJ = xb6Var.j(iMakeMeasureSpec2);
            j(iMakeMeasureSpec, iMakeMeasureSpec2, false);
            iJ2 = xb6Var2.j(iMakeMeasureSpec);
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iJ2 + paddingRight, getSuggestedMinimumWidth()), i, 0), View.resolveSizeAndState(Math.max(iJ + paddingBottom, getSuggestedMinimumHeight()), i2, 0));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        h();
    }

    public void setAlignmentMode(int i) {
        this.w0 = i;
        requestLayout();
    }

    public void setColumnCount(int i) {
        this.a.o(i);
        h();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z) {
        xb6 xb6Var = this.a;
        xb6Var.u = z;
        xb6Var.l();
        h();
        requestLayout();
    }

    public void setOrientation(int i) {
        if (this.c != i) {
            this.c = i;
            h();
            requestLayout();
        }
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = B0;
        }
        this.z0 = printer;
    }

    public void setRowCount(int i) {
        this.b.o(i);
        h();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z) {
        xb6 xb6Var = this.b;
        xb6Var.u = z;
        xb6Var.l();
        h();
        requestLayout();
    }

    public void setUseDefaultMargins(boolean z) {
        this.o = z;
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ac6) {
            ac6 ac6Var = (ac6) layoutParams;
            ac6 ac6Var2 = new ac6(ac6Var);
            cc6 cc6Var = cc6.e;
            ac6Var2.a = cc6Var;
            ac6Var2.b = cc6Var;
            ac6Var2.a = ac6Var.a;
            ac6Var2.b = ac6Var.b;
            return ac6Var2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ac6 ac6Var3 = new ac6((ViewGroup.MarginLayoutParams) layoutParams);
            cc6 cc6Var2 = cc6.e;
            ac6Var3.a = cc6Var2;
            ac6Var3.b = cc6Var2;
            return ac6Var3;
        }
        ac6 ac6Var4 = new ac6(layoutParams);
        cc6 cc6Var3 = cc6.e;
        ac6Var4.a = cc6Var3;
        ac6Var4.b = cc6Var3;
        return ac6Var4;
    }
}
