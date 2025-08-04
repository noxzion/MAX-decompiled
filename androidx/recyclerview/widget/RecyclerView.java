package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import defpackage.a7c;
import defpackage.a9;
import defpackage.b7c;
import defpackage.b9;
import defpackage.d7c;
import defpackage.e04;
import defpackage.e6c;
import defpackage.ea6;
import defpackage.eaf;
import defpackage.eh9;
import defpackage.f6c;
import defpackage.faf;
import defpackage.gh9;
import defpackage.hd7;
import defpackage.hr1;
import defpackage.i6c;
import defpackage.j6c;
import defpackage.jw4;
import defpackage.k6c;
import defpackage.kgd;
import defpackage.l0b;
import defpackage.l27;
import defpackage.l6c;
import defpackage.lv1;
import defpackage.m0b;
import defpackage.maf;
import defpackage.ms;
import defpackage.n6c;
import defpackage.o6c;
import defpackage.opc;
import defpackage.ope;
import defpackage.p23;
import defpackage.p66;
import defpackage.p6c;
import defpackage.pa2;
import defpackage.q6c;
import defpackage.r6c;
import defpackage.ry2;
import defpackage.s85;
import defpackage.svb;
import defpackage.t6c;
import defpackage.t9f;
import defpackage.th2;
import defpackage.u41;
import defpackage.u6c;
import defpackage.umb;
import defpackage.uq7;
import defpackage.v2b;
import defpackage.v6c;
import defpackage.vlb;
import defpackage.w6c;
import defpackage.w84;
import defpackage.w9f;
import defpackage.x6c;
import defpackage.xw2;
import defpackage.y6c;
import defpackage.z6c;
import defpackage.z9f;
import defpackage.za6;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements opc, eh9 {
    public static boolean P1 = false;
    public static boolean Q1 = false;
    public static final int[] R1 = {R.attr.nestedScrollingEnabled};
    public static final float S1 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean T1 = true;
    public static final boolean U1 = true;
    public static final boolean V1 = true;
    public static final Class[] W1;
    public static final l27 X1;
    public static final y6c Y1;
    public final e6c A0;
    public boolean A1;
    public final Rect B0;
    public final za6 B1;
    public final Rect C0;
    public boolean C1;
    public final RectF D0;
    public d7c D1;
    public f6c E0;
    public final int[] E1;
    public a F0;
    public gh9 F1;
    public final ArrayList G0;
    public final int[] G1;
    public final ArrayList H0;
    public final int[] H1;
    public final ArrayList I0;
    public final int[] I1;
    public q6c J0;
    public final ArrayList J1;
    public boolean K0;
    public final e6c K1;
    public boolean L0;
    public boolean L1;
    public boolean M0;
    public int M1;
    public int N0;
    public int N1;
    public boolean O0;
    public final lv1 O1;
    public boolean P0;
    public boolean Q0;
    public int R0;
    public boolean S0;
    public final AccessibilityManager T0;
    public ArrayList U0;
    public boolean V0;
    public boolean W0;
    public int X0;
    public int Y0;
    public j6c Z0;
    public final float a;
    public EdgeEffect a1;
    public final jw4 b;
    public EdgeEffect b1;
    public final t6c c;
    public EdgeEffect c1;
    public EdgeEffect d1;
    public k6c e1;
    public int f1;
    public int g1;
    public VelocityTracker h1;
    public int i1;
    public int j1;
    public int k1;
    public int l1;
    public int m1;
    public p6c n1;
    public v6c o;
    public final int o1;
    public final int p1;
    public final float q1;
    public final float r1;
    public boolean s1;
    public final a7c t1;
    public p66 u1;
    public final ry2 v1;
    public final b9 w0;
    public final x6c w1;
    public final ope x0;
    public r6c x1;
    public final v2b y0;
    public ArrayList y1;
    public boolean z0;
    public boolean z1;

    static {
        Class cls = Integer.TYPE;
        W1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        X1 = new l27(2);
        Y1 = new y6c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, vlb.recyclerViewStyle);
    }

    public static RecyclerView L(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewL = L(viewGroup.getChildAt(i));
            if (recyclerViewL != null) {
                return recyclerViewL;
            }
        }
        return null;
    }

    public static int R(View view) {
        b7c b7cVarU = U(view);
        if (b7cVarU != null) {
            return b7cVarU.g();
        }
        return -1;
    }

    public static int S(View view) {
        b7c b7cVarU = U(view);
        if (b7cVarU != null) {
            return b7cVarU.i();
        }
        return -1;
    }

    public static b7c U(View view) {
        if (view == null) {
            return null;
        }
        return ((n6c) view.getLayoutParams()).a;
    }

    public static void V(Rect rect, View view) {
        n6c n6cVar = (n6c) view.getLayoutParams();
        Rect rect2 = n6cVar.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) n6cVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) n6cVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) n6cVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) n6cVar).bottomMargin);
    }

    private gh9 getScrollingChildHelper() {
        if (this.F1 == null) {
            this.F1 = new gh9(this);
        }
        return this.F1;
    }

    public static void o(b7c b7cVar) {
        WeakReference weakReference = b7cVar.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == b7cVar.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            b7cVar.b = null;
        }
    }

    public static int r(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && pa2.p(edgeEffect) != 0.0f) {
            int iRound = Math.round(pa2.D(edgeEffect, ((-i) * 4.0f) / i2, 0.5f) * ((-i2) / 4.0f));
            if (iRound != i) {
                edgeEffect.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || edgeEffect2 == null || pa2.p(edgeEffect2) == 0.0f) {
            return i;
        }
        float f = i2;
        int iRound2 = Math.round(pa2.D(edgeEffect2, (i * 4.0f) / f, 0.5f) * (f / 4.0f));
        if (iRound2 != i) {
            edgeEffect2.finish();
        }
        return i - iRound2;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        P1 = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        Q1 = z;
    }

    public final void A(int i, int i2) {
        this.Y0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        r6c r6cVar = this.x1;
        if (r6cVar != null) {
            r6cVar.b(this, i, i2);
        }
        ArrayList arrayList = this.y1;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((r6c) this.y1.get(size)).b(this, i, i2);
            }
        }
        this.Y0--;
    }

    public final void A0(int i, int i2, boolean z) {
        a aVar = this.F0;
        if (aVar == null || this.P0) {
            return;
        }
        if (!aVar.e()) {
            i = 0;
        }
        if (!this.F0.f()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().h(i3, 1);
        }
        this.t1.c(i, i2, Integer.MIN_VALUE, null);
    }

    public final void B() {
        if (this.d1 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.Z0.a(this, 3);
        this.d1 = edgeEffectA;
        if (this.z0) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void B0(int i) {
        a aVar;
        if (this.P0 || (aVar = this.F0) == null) {
            return;
        }
        aVar.I0(this, i);
    }

    public final void C() {
        if (this.a1 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.Z0.a(this, 0);
        this.a1 = edgeEffectA;
        if (this.z0) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void C0() {
        int i = this.N0 + 1;
        this.N0 = i;
        if (i != 1 || this.P0) {
            return;
        }
        this.O0 = false;
    }

    public final void D() {
        if (this.c1 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.Z0.a(this, 2);
        this.c1 = edgeEffectA;
        if (this.z0) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void D0(boolean z) {
        if (this.N0 < 1) {
            if (P1) {
                throw new IllegalStateException(th2.g(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
            this.N0 = 1;
        }
        if (!z && !this.P0) {
            this.O0 = false;
        }
        if (this.N0 == 1) {
            if (z && this.O0 && !this.P0 && this.F0 != null && this.E0 != null) {
                v();
            }
            if (!this.P0) {
                this.O0 = false;
            }
        }
        this.N0--;
    }

    public final void E() {
        if (this.b1 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.Z0.a(this, 1);
        this.b1 = edgeEffectA;
        if (this.z0) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void E0() {
        hd7 hd7Var;
        setScrollState(0);
        a7c a7cVar = this.t1;
        a7cVar.Z.removeCallbacks(a7cVar);
        a7cVar.c.abortAnimation();
        a aVar = this.F0;
        if (aVar == null || (hd7Var = aVar.e) == null) {
            return;
        }
        hd7Var.k();
    }

    public final String F() {
        return " " + super.toString() + ", adapter:" + this.E0 + ", layout:" + this.F0 + ", context:" + getContext();
    }

    public final void G(x6c x6cVar) {
        if (getScrollState() != 2) {
            x6cVar.getClass();
            return;
        }
        OverScroller overScroller = this.t1.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        x6cVar.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View H(float f, float f2) {
        for (int iZ = this.x0.z() - 1; iZ >= 0; iZ--) {
            View viewY = this.x0.y(iZ);
            float translationX = viewY.getTranslationX();
            float translationY = viewY.getTranslationY();
            if (f >= viewY.getLeft() + translationX && f <= viewY.getRight() + translationX && f2 >= viewY.getTop() + translationY && f2 <= viewY.getBottom() + translationY) {
                return viewY;
            }
        }
        return null;
    }

    public final View I(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean J(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            q6c q6cVar = (q6c) arrayList.get(i);
            if (q6cVar.c(this, motionEvent) && action != 3) {
                this.J0 = q6cVar;
                return true;
            }
        }
        return false;
    }

    public final void K(int[] iArr) {
        int iZ = this.x0.z();
        if (iZ == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iZ; i3++) {
            b7c b7cVarU = U(this.x0.y(i3));
            if (!b7cVarU.w()) {
                int i4 = b7cVarU.i();
                if (i4 < i) {
                    i = i4;
                }
                if (i4 > i2) {
                    i2 = i4;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final b7c M(int i) {
        b7c b7cVar = null;
        if (this.V0) {
            return null;
        }
        int iD = this.x0.D();
        for (int i2 = 0; i2 < iD; i2++) {
            b7c b7cVarU = U(this.x0.C(i2));
            if (b7cVarU != null && !b7cVarU.p() && P(b7cVarU) == i) {
                if (!this.x0.H(b7cVarU.a)) {
                    return b7cVarU;
                }
                b7cVar = b7cVarU;
            }
        }
        return b7cVar;
    }

    public final b7c N(long j) {
        f6c f6cVar = this.E0;
        b7c b7cVar = null;
        if (f6cVar != null && f6cVar.b) {
            int iD = this.x0.D();
            for (int i = 0; i < iD; i++) {
                b7c b7cVarU = U(this.x0.C(i));
                if (b7cVarU != null && !b7cVarU.p() && b7cVarU.X == j) {
                    if (!this.x0.H(b7cVarU.a)) {
                        return b7cVarU;
                    }
                    b7cVar = b7cVarU;
                }
            }
        }
        return b7cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public final boolean O(int i, int i2) {
        int iMax;
        int i3;
        int minFlingVelocity;
        hd7 hd7VarC;
        int iJ;
        a aVar = this.F0;
        if (aVar == null || this.P0) {
            return false;
        }
        int iE = aVar.e();
        boolean zF = this.F0.f();
        int i4 = this.o1;
        if (iE == 0 || Math.abs(i) < i4) {
            i = 0;
        }
        if (!zF || Math.abs(i2) < i4) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        if (i == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.a1;
            if (edgeEffect == null || pa2.p(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.c1;
                if (edgeEffect2 != null && pa2.p(edgeEffect2) != 0.0f) {
                    if (z0(this.c1, i, getWidth())) {
                        this.c1.onAbsorb(i);
                        i = 0;
                    }
                    iMax = i;
                    i = 0;
                }
                iMax = 0;
            } else {
                int i5 = -i;
                if (z0(this.a1, i5, getWidth())) {
                    this.a1.onAbsorb(i5);
                    i = 0;
                }
                iMax = i;
                i = 0;
            }
        }
        if (i2 == 0) {
            i3 = i2;
            i2 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.b1;
            if (edgeEffect3 == null || pa2.p(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.d1;
                if (edgeEffect4 != null && pa2.p(edgeEffect4) != 0.0f) {
                    if (z0(this.d1, i2, getHeight())) {
                        this.d1.onAbsorb(i2);
                        i2 = 0;
                    }
                    i3 = 0;
                }
                i3 = i2;
                i2 = 0;
            } else {
                int i6 = -i2;
                if (z0(this.b1, i6, getHeight())) {
                    this.b1.onAbsorb(i6);
                    i2 = 0;
                }
                i3 = 0;
            }
        }
        a7c a7cVar = this.t1;
        int i7 = this.p1;
        if (iMax != 0 || i2 != 0) {
            int i8 = -i7;
            iMax = Math.max(i8, Math.min(iMax, i7));
            i2 = Math.max(i8, Math.min(i2, i7));
            a7cVar.a(iMax, i2);
        }
        if (i == 0 && i3 == 0) {
            return (iMax == 0 && i2 == 0) ? false : true;
        }
        float f = i;
        float f2 = i3;
        if (!dispatchNestedPreFling(f, f2)) {
            boolean z = iE != 0 || zF;
            dispatchNestedFling(f, f2, z);
            p6c p6cVar = this.n1;
            if (p6cVar != null) {
                e04 e04Var = (e04) p6cVar;
                a layoutManager = e04Var.a.getLayoutManager();
                if (layoutManager != null && e04Var.a.getAdapter() != null && ((Math.abs(i3) > (minFlingVelocity = e04Var.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof w6c) && (hd7VarC = e04Var.c(layoutManager)) != null && (iJ = e04Var.j(layoutManager, i, i3)) != -1)) {
                    hd7VarC.a = iJ;
                    layoutManager.J0(hd7VarC);
                    return true;
                }
            }
            if (z) {
                if (zF) {
                    iE = (iE == true ? 1 : 0) | 2;
                }
                getScrollingChildHelper().h(iE, 1);
                int i9 = -i7;
                a7cVar.a(Math.max(i9, Math.min(i, i7)), Math.max(i9, Math.min(i3, i7)));
                return true;
            }
        }
        return false;
    }

    public final int P(b7c b7cVar) {
        if (b7cVar.k(524) || !b7cVar.m()) {
            return -1;
        }
        b9 b9Var = this.w0;
        int i = b7cVar.c;
        ArrayList arrayList = (ArrayList) b9Var.o;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            a9 a9Var = (a9) arrayList.get(i2);
            int i3 = a9Var.a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = a9Var.b;
                    if (i4 <= i) {
                        int i5 = a9Var.d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = a9Var.b;
                    if (i6 == i) {
                        i = a9Var.d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (a9Var.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (a9Var.b <= i) {
                i += a9Var.d;
            }
        }
        return i;
    }

    public final long Q(b7c b7cVar) {
        return this.E0.b ? b7cVar.X : b7cVar.c;
    }

    public final b7c T(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return U(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect W(View view) {
        n6c n6cVar = (n6c) view.getLayoutParams();
        boolean z = n6cVar.c;
        Rect rect = n6cVar.b;
        if (!z) {
            return rect;
        }
        x6c x6cVar = this.w1;
        if (x6cVar.h && (n6cVar.a.s() || n6cVar.a.n())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.H0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.B0;
            rect2.set(0, 0, 0, 0);
            ((l6c) arrayList.get(i)).f(rect2, view, this, x6cVar);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        n6cVar.c = false;
        return rect;
    }

    public final boolean X() {
        return !this.M0 || this.V0 || this.w0.D();
    }

    public void Y() {
        if (this.H0.size() == 0) {
            return;
        }
        a aVar = this.F0;
        if (aVar != null) {
            aVar.c("Cannot invalidate item decorations during a scroll or layout");
        }
        b0();
        requestLayout();
    }

    public final boolean Z() {
        return this.X0 > 0;
    }

    @Override // defpackage.eh9
    public final void a(int i) {
        getScrollingChildHelper().i(i);
    }

    public final void a0(int i) {
        if (this.F0 == null) {
            return;
        }
        setScrollState(2);
        this.F0.y0(i);
        awakenScrollBars();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        a aVar = this.F0;
        if (aVar != null) {
            aVar.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0() {
        int iD = this.x0.D();
        for (int i = 0; i < iD; i++) {
            ((n6c) this.x0.C(i).getLayoutParams()).c = true;
        }
        t6c t6cVar = this.c;
        int size = t6cVar.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            n6c n6cVar = (n6c) ((b7c) t6cVar.c.get(i2)).a.getLayoutParams();
            if (n6cVar != null) {
                n6cVar.c = true;
            }
        }
    }

    public final void c0(int i) {
        int iZ = this.x0.z();
        for (int i2 = 0; i2 < iZ; i2++) {
            this.x0.y(i2).offsetTopAndBottom(i);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof n6c) && this.F0.g((n6c) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        a aVar = this.F0;
        if (aVar != null && aVar.e()) {
            return this.F0.k(this.w1);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        a aVar = this.F0;
        if (aVar != null && aVar.e()) {
            return this.F0.l(this.w1);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        a aVar = this.F0;
        if (aVar != null && aVar.e()) {
            return this.F0.m(this.w1);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        a aVar = this.F0;
        if (aVar != null && aVar.f()) {
            return this.F0.n(this.w1);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        a aVar = this.F0;
        if (aVar != null && aVar.f()) {
            return this.F0.o(this.w1);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        a aVar = this.F0;
        if (aVar != null && aVar.f()) {
            return this.F0.p(this.w1);
        }
        return 0;
    }

    public final void d0(int i, int i2, boolean z) {
        int i3 = i + i2;
        int iD = this.x0.D();
        for (int i4 = 0; i4 < iD; i4++) {
            b7c b7cVarU = U(this.x0.C(i4));
            if (b7cVarU != null && !b7cVarU.w()) {
                int i5 = b7cVarU.c;
                x6c x6cVar = this.w1;
                if (i5 >= i3) {
                    if (Q1) {
                        b7cVarU.toString();
                    }
                    b7cVarU.t(-i2, z);
                    x6cVar.g = true;
                } else if (i5 >= i) {
                    if (Q1) {
                        b7cVarU.toString();
                    }
                    b7cVarU.f(8);
                    b7cVarU.t(-i2, z);
                    b7cVarU.c = i - 1;
                    x6cVar.g = true;
                }
            }
        }
        t6c t6cVar = this.c;
        for (int size = t6cVar.c.size() - 1; size >= 0; size--) {
            b7c b7cVar = (b7c) t6cVar.c.get(size);
            if (b7cVar != null) {
                int i6 = b7cVar.c;
                if (i6 >= i3) {
                    if (Q1) {
                        b7cVar.toString();
                    }
                    b7cVar.t(-i2, z);
                } else if (i6 >= i) {
                    b7cVar.f(8);
                    t6cVar.f(size);
                }
            }
        }
        requestLayout();
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().e(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.H0;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((l6c) arrayList.get(i)).h(canvas, this);
        }
        EdgeEffect edgeEffect = this.a1;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.z0 ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.a1;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.b1;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.z0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.b1;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.c1;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.z0 ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.c1;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.d1;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.z0) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.d1;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.e1 == null || arrayList.size() <= 0 || !this.e1.f()) ? z : true) {
            WeakHashMap weakHashMap = eaf.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        this.X0++;
    }

    public final void f0(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.X0 - 1;
        this.X0 = i2;
        if (i2 < 1) {
            if (P1 && i2 < 0) {
                throw new IllegalStateException(th2.g(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
            }
            this.X0 = 0;
            if (z) {
                int i3 = this.R0;
                this.R0 = 0;
                if (i3 != 0 && (accessibilityManager = this.T0) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.J1;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    b7c b7cVar = (b7c) arrayList.get(size);
                    if (b7cVar.a.getParent() == this && !b7cVar.w() && (i = b7cVar.F0) != -1) {
                        WeakHashMap weakHashMap = eaf.a;
                        b7cVar.a.setImportantForAccessibility(i);
                        b7cVar.F0 = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View focusSearch(android.view.View r17, int r18) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.g1) {
            int i = actionIndex == 0 ? 1 : 0;
            this.g1 = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.k1 = x;
            this.i1 = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.l1 = y;
            this.j1 = y;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        a aVar = this.F0;
        if (aVar != null) {
            return aVar.s();
        }
        throw new IllegalStateException(th2.g(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        a aVar = this.F0;
        if (aVar != null) {
            return aVar.t(getContext(), attributeSet);
        }
        throw new IllegalStateException(th2.g(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public f6c getAdapter() {
        return this.E0;
    }

    @Override // android.view.View
    public int getBaseline() {
        a aVar = this.F0;
        if (aVar == null) {
            return super.getBaseline();
        }
        aVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.z0;
    }

    public d7c getCompatAccessibilityDelegate() {
        return this.D1;
    }

    public j6c getEdgeEffectFactory() {
        return this.Z0;
    }

    public k6c getItemAnimator() {
        return this.e1;
    }

    public int getItemDecorationCount() {
        return this.H0.size();
    }

    public a getLayoutManager() {
        return this.F0;
    }

    public int getMaxFlingVelocity() {
        return this.p1;
    }

    public int getMinFlingVelocity() {
        return this.o1;
    }

    public long getNanoTime() {
        if (V1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public p6c getOnFlingListener() {
        return this.n1;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.s1;
    }

    public b getRecycledViewPool() {
        return this.c.c();
    }

    public int getScrollState() {
        return this.f1;
    }

    public void h0() {
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().g(0);
    }

    public final void i(b7c b7cVar) {
        View view = b7cVar.a;
        boolean z = view.getParent() == this;
        this.c.k(T(view));
        if (b7cVar.r()) {
            this.x0.d(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            this.x0.a(-1, view, true);
            return;
        }
        ope opeVar = this.x0;
        int iIndexOfChild = ((u41) opeVar.o).a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            ((xw2) opeVar.X).b0(iIndexOfChild);
            opeVar.E(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void i0() {
        if (this.C1 || !this.K0) {
            return;
        }
        WeakHashMap weakHashMap = eaf.a;
        postOnAnimation(this.K1);
        this.C1 = true;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.K0;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.P0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j(l6c l6cVar) {
        a aVar = this.F0;
        if (aVar != null) {
            aVar.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.H0;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(l6cVar);
        b0();
        requestLayout();
    }

    public final void j0() {
        boolean z;
        boolean z2 = false;
        if (this.V0) {
            b9 b9Var = this.w0;
            b9Var.N((ArrayList) b9Var.o);
            b9Var.N((ArrayList) b9Var.X);
            b9Var.b = 0;
            if (this.W0) {
                this.F0.e0();
            }
        }
        if (this.e1 == null || !this.F0.K0()) {
            this.w0.m();
        } else {
            this.w0.L();
        }
        boolean z3 = this.z1 || this.A1;
        boolean z4 = this.M0 && this.e1 != null && ((z = this.V0) || z3 || this.F0.f) && (!z || this.E0.b);
        x6c x6cVar = this.w1;
        x6cVar.k = z4;
        if (z4 && z3 && !this.V0 && this.e1 != null && this.F0.K0()) {
            z2 = true;
        }
        x6cVar.l = z2;
    }

    public final void k(o6c o6cVar) {
        if (this.U0 == null) {
            this.U0 = new ArrayList();
        }
        this.U0.add(o6cVar);
    }

    public final void k0(boolean z) {
        this.W0 = z | this.W0;
        this.V0 = true;
        int iD = this.x0.D();
        for (int i = 0; i < iD; i++) {
            b7c b7cVarU = U(this.x0.C(i));
            if (b7cVarU != null && !b7cVarU.w()) {
                b7cVarU.f(6);
            }
        }
        b0();
        t6c t6cVar = this.c;
        int size = t6cVar.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            b7c b7cVar = (b7c) t6cVar.c.get(i2);
            if (b7cVar != null) {
                b7cVar.f(6);
                b7cVar.f(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
            }
        }
        f6c f6cVar = t6cVar.h.E0;
        if (f6cVar == null || !f6cVar.b) {
            t6cVar.e();
        }
    }

    public final void l(q6c q6cVar) {
        this.I0.add(q6cVar);
    }

    public final void l0(b7c b7cVar, ms msVar) {
        b7cVar.y0 &= -8193;
        boolean z = this.w1.i;
        v2b v2bVar = this.y0;
        if (z && b7cVar.s() && !b7cVar.p() && !b7cVar.w()) {
            ((uq7) v2bVar.c).f(Q(b7cVar), b7cVar);
        }
        kgd kgdVar = (kgd) v2bVar.b;
        maf mafVarA = (maf) kgdVar.get(b7cVar);
        if (mafVarA == null) {
            mafVarA = maf.a();
            kgdVar.put(b7cVar, mafVarA);
        }
        mafVarA.b = msVar;
        mafVarA.a |= 4;
    }

    public void m(r6c r6cVar) {
        if (this.y1 == null) {
            this.y1 = new ArrayList();
        }
        this.y1.add(r6cVar);
    }

    public final int m0(int i, float f) {
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.a1;
        float f2 = 0.0f;
        if (edgeEffect == null || pa2.p(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.c1;
            if (edgeEffect2 != null && pa2.p(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.c1.onRelease();
                } else {
                    float fD = pa2.D(this.c1, width, height);
                    if (pa2.p(this.c1) == 0.0f) {
                        this.c1.onRelease();
                    }
                    f2 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.a1.onRelease();
            } else {
                float f3 = -pa2.D(this.a1, -width, 1.0f - height);
                if (pa2.p(this.a1) == 0.0f) {
                    this.a1.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    public final void n(String str) {
        if (Z()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(th2.g(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.Y0 > 0) {
            new IllegalStateException(th2.g(this, new StringBuilder("")));
        }
    }

    public final int n0(int i, float f) {
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.b1;
        float f2 = 0.0f;
        if (edgeEffect == null || pa2.p(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.d1;
            if (edgeEffect2 != null && pa2.p(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.d1.onRelease();
                } else {
                    float fD = pa2.D(this.d1, height, 1.0f - width);
                    if (pa2.p(this.d1) == 0.0f) {
                        this.d1.onRelease();
                    }
                    f2 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.b1.onRelease();
            } else {
                float f3 = -pa2.D(this.b1, -height, width);
                if (pa2.p(this.b1) == 0.0f) {
                    this.b1.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    public final void o0() {
        k6c k6cVar = this.e1;
        if (k6cVar != null) {
            k6cVar.e();
        }
        a aVar = this.F0;
        if (aVar != null) {
            aVar.r0(this.c);
            this.F0.s0(this.c);
        }
        t6c t6cVar = this.c;
        t6cVar.a.clear();
        t6cVar.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.X0 = r0
            r1 = 1
            r5.K0 = r1
            boolean r2 = r5.M0
            if (r2 == 0) goto L15
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L15
            r2 = r1
            goto L16
        L15:
            r2 = r0
        L16:
            r5.M0 = r2
            t6c r2 = r5.c
            r2.d()
            androidx.recyclerview.widget.a r2 = r5.F0
            if (r2 == 0) goto L26
            r2.g = r1
            r2.W(r5)
        L26:
            r5.C1 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.V1
            if (r0 == 0) goto L91
            java.lang.ThreadLocal r0 = defpackage.p66.X
            java.lang.Object r1 = r0.get()
            p66 r1 = (defpackage.p66) r1
            r5.u1 = r1
            if (r1 != 0) goto L74
            p66 r1 = new p66
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.o = r2
            r5.u1 = r1
            java.util.WeakHashMap r1 = defpackage.eaf.a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L66
            if (r1 == 0) goto L66
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L66
            goto L68
        L66:
            r1 = 1114636288(0x42700000, float:60.0)
        L68:
            p66 r2 = r5.u1
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.c = r3
            r0.set(r2)
        L74:
            p66 r0 = r5.u1
            r0.getClass()
            boolean r1 = androidx.recyclerview.widget.RecyclerView.P1
            java.util.ArrayList r0 = r0.a
            if (r1 == 0) goto L8e
            boolean r1 = r0.contains(r5)
            if (r1 != 0) goto L86
            goto L8e
        L86:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "RecyclerView already present in worker list!"
            r5.<init>(r0)
            throw r5
        L8e:
            r0.add(r5)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        p66 p66Var;
        super.onDetachedFromWindow();
        k6c k6cVar = this.e1;
        if (k6cVar != null) {
            k6cVar.e();
        }
        E0();
        int i = 0;
        this.K0 = false;
        a aVar = this.F0;
        if (aVar != null) {
            aVar.g = false;
            aVar.X(this);
        }
        this.J1.clear();
        removeCallbacks(this.K1);
        this.y0.getClass();
        while (maf.d.h() != null) {
        }
        t6c t6cVar = this.c;
        for (int i2 = 0; i2 < t6cVar.c.size(); i2++) {
            l0b.a(((b7c) t6cVar.c.get(i2)).a);
        }
        f6c f6cVar = t6cVar.h.E0;
        b bVar = t6cVar.g;
        if (bVar != null) {
            bVar.detachForPoolingContainer(f6cVar, false);
        }
        int i3 = l0b.a;
        while (i < getChildCount()) {
            int i4 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            int i5 = l0b.a;
            m0b m0bVar = (m0b) childAt.getTag(i5);
            if (m0bVar == null) {
                m0bVar = new m0b();
                childAt.setTag(i5, m0bVar);
            }
            ArrayList arrayList = m0bVar.a;
            int iA = p23.A(arrayList);
            if (-1 < iA) {
                hr1.r(arrayList.get(iA));
                throw null;
            }
            i = i4;
        }
        if (!V1 || (p66Var = this.u1) == null) {
            return;
        }
        boolean zRemove = p66Var.a.remove(this);
        if (P1 && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
        this.u1 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.H0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((l6c) arrayList.get(i)).g(canvas, this, this.w1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (this.P0) {
            return false;
        }
        this.J0 = null;
        if (J(motionEvent)) {
            u0();
            setScrollState(0);
            return true;
        }
        a aVar = this.F0;
        if (aVar == null) {
            return false;
        }
        boolean zE = aVar.e();
        boolean zF = this.F0.f();
        if (this.h1 == null) {
            this.h1 = VelocityTracker.obtain();
        }
        this.h1.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.Q0) {
                this.Q0 = false;
            }
            this.g1 = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.k1 = x;
            this.i1 = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.l1 = y;
            this.j1 = y;
            EdgeEffect edgeEffect = this.a1;
            if (edgeEffect == null || pa2.p(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                z = false;
            } else {
                pa2.D(this.a1, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                z = true;
            }
            EdgeEffect edgeEffect2 = this.c1;
            boolean z3 = z;
            if (edgeEffect2 != null) {
                z3 = z;
                if (pa2.p(edgeEffect2) != 0.0f) {
                    z3 = z;
                    if (!canScrollHorizontally(1)) {
                        pa2.D(this.c1, 0.0f, motionEvent.getY() / getHeight());
                        z3 = true;
                    }
                }
            }
            EdgeEffect edgeEffect3 = this.b1;
            boolean z4 = z3;
            if (edgeEffect3 != null) {
                z4 = z3;
                if (pa2.p(edgeEffect3) != 0.0f) {
                    z4 = z3;
                    if (!canScrollVertically(-1)) {
                        pa2.D(this.b1, 0.0f, motionEvent.getX() / getWidth());
                        z4 = true;
                    }
                }
            }
            EdgeEffect edgeEffect4 = this.d1;
            boolean z5 = z4;
            if (edgeEffect4 != null) {
                z5 = z4;
                if (pa2.p(edgeEffect4) != 0.0f) {
                    z5 = z4;
                    if (!canScrollVertically(1)) {
                        pa2.D(this.d1, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                        z5 = true;
                    }
                }
            }
            if (z5 || this.f1 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                a(1);
            }
            int[] iArr = this.H1;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = zE;
            if (zF) {
                i = (zE ? 1 : 0) | 2;
            }
            getScrollingChildHelper().h(i, 0);
        } else if (actionMasked == 1) {
            this.h1.clear();
            a(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.g1);
            if (iFindPointerIndex < 0) {
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f1 != 1) {
                int i2 = x2 - this.i1;
                int i3 = y2 - this.j1;
                if (zE == 0 || Math.abs(i2) <= this.m1) {
                    z2 = false;
                } else {
                    this.k1 = x2;
                    z2 = true;
                }
                if (zF && Math.abs(i3) > this.m1) {
                    this.l1 = y2;
                    z2 = true;
                }
                if (z2) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            u0();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.g1 = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.k1 = x3;
            this.i1 = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.l1 = y3;
            this.j1 = y3;
        } else if (actionMasked == 6) {
            g0(motionEvent);
        }
        return this.f1 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("RV OnLayout");
        v();
        Trace.endSection();
        this.M0 = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        a aVar = this.F0;
        if (aVar == null) {
            t(i, i2);
            return;
        }
        boolean zQ = aVar.Q();
        boolean z = false;
        x6c x6cVar = this.w1;
        if (zQ) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.F0.b.t(i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.L1 = z;
            if (z || this.E0 == null) {
                return;
            }
            if (x6cVar.e == 1) {
                w();
            }
            this.F0.B0(i, i2);
            x6cVar.j = true;
            x();
            this.F0.D0(i, i2);
            if (this.F0.G0()) {
                this.F0.B0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                x6cVar.j = true;
                x();
                this.F0.D0(i, i2);
            }
            this.M1 = getMeasuredWidth();
            this.N1 = getMeasuredHeight();
            return;
        }
        if (this.L0) {
            this.F0.b.t(i, i2);
            return;
        }
        if (this.S0) {
            C0();
            e0();
            j0();
            f0(true);
            if (x6cVar.l) {
                x6cVar.h = true;
            } else {
                this.w0.m();
                x6cVar.h = false;
            }
            this.S0 = false;
            D0(false);
        } else if (x6cVar.l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        f6c f6cVar = this.E0;
        if (f6cVar != null) {
            x6cVar.f = f6cVar.j();
        } else {
            x6cVar.f = 0;
        }
        C0();
        this.F0.b.t(i, i2);
        D0(false);
        x6cVar.h = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (Z()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof v6c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        v6c v6cVar = (v6c) parcelable;
        this.o = v6cVar;
        super.onRestoreInstanceState(v6cVar.a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        v6c v6cVar = new v6c(super.onSaveInstanceState());
        v6c v6cVar2 = this.o;
        if (v6cVar2 != null) {
            v6cVar.c = v6cVar2.c;
        } else {
            a aVar = this.F0;
            if (aVar != null) {
                v6cVar.c = aVar.m0();
            } else {
                v6cVar.c = null;
            }
        }
        return v6cVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.d1 = null;
        this.b1 = null;
        this.c1 = null;
        this.a1 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2 A[PHI: r0
  0x00e2: PHI (r0v46 int) = (r0v31 int), (r0v50 int) binds: [B:49:0x00cb, B:53:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fb  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        int iD = this.x0.D();
        for (int i = 0; i < iD; i++) {
            b7c b7cVarU = U(this.x0.C(i));
            if (!b7cVarU.w()) {
                b7cVarU.o = -1;
                b7cVarU.Z = -1;
            }
        }
        t6c t6cVar = this.c;
        int size = t6cVar.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            b7c b7cVar = (b7c) t6cVar.c.get(i2);
            b7cVar.o = -1;
            b7cVar.Z = -1;
        }
        int size2 = t6cVar.a.size();
        for (int i3 = 0; i3 < size2; i3++) {
            b7c b7cVar2 = (b7c) t6cVar.a.get(i3);
            b7cVar2.o = -1;
            b7cVar2.Z = -1;
        }
        ArrayList arrayList = t6cVar.b;
        if (arrayList != null) {
            int size3 = arrayList.size();
            for (int i4 = 0; i4 < size3; i4++) {
                b7c b7cVar3 = (b7c) t6cVar.b.get(i4);
                b7cVar3.o = -1;
                b7cVar3.Z = -1;
            }
        }
    }

    public final void p0(l6c l6cVar) {
        a aVar = this.F0;
        if (aVar != null) {
            aVar.c("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.H0;
        arrayList.remove(l6cVar);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        b0();
        requestLayout();
    }

    public final void q(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.a1;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.a1.onRelease();
            zIsFinished = this.a1.isFinished();
        }
        EdgeEffect edgeEffect2 = this.c1;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.c1.onRelease();
            zIsFinished |= this.c1.isFinished();
        }
        EdgeEffect edgeEffect3 = this.b1;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.b1.onRelease();
            zIsFinished |= this.b1.isFinished();
        }
        EdgeEffect edgeEffect4 = this.d1;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.d1.onRelease();
            zIsFinished |= this.d1.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = eaf.a;
            postInvalidateOnAnimation();
        }
    }

    public final void q0(o6c o6cVar) {
        ArrayList arrayList = this.U0;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(o6cVar);
    }

    public final void r0(q6c q6cVar) {
        this.I0.remove(q6cVar);
        if (this.J0 == q6cVar) {
            this.J0 = null;
        }
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        b7c b7cVarU = U(view);
        if (b7cVarU != null) {
            if (b7cVarU.r()) {
                b7cVarU.y0 &= -257;
            } else if (!b7cVarU.w()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(b7cVarU);
                throw new IllegalArgumentException(th2.g(this, sb));
            }
        } else if (P1) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            throw new IllegalArgumentException(th2.g(this, sb2));
        }
        view.clearAnimation();
        u(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        hd7 hd7Var = this.F0.e;
        if ((hd7Var == null || !hd7Var.e) && !Z() && view2 != null) {
            t0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.F0.v0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((q6c) arrayList.get(i)).e(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.N0 != 0 || this.P0) {
            this.O0 = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        if (!this.M0 || this.V0) {
            Trace.beginSection("RV FullInvalidate");
            v();
            Trace.endSection();
            return;
        }
        if (this.w0.D()) {
            b9 b9Var = this.w0;
            int i = b9Var.b;
            if ((i & 4) == 0 || (i & 11) != 0) {
                if (b9Var.D()) {
                    Trace.beginSection("RV FullInvalidate");
                    v();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            C0();
            e0();
            this.w0.L();
            if (!this.O0) {
                int iZ = this.x0.z();
                int i2 = 0;
                while (true) {
                    if (i2 < iZ) {
                        b7c b7cVarU = U(this.x0.y(i2));
                        if (b7cVarU != null && !b7cVarU.w() && b7cVarU.s()) {
                            v();
                            break;
                        }
                        i2++;
                    } else {
                        this.w0.l();
                        break;
                    }
                }
            }
            D0(true);
            f0(true);
            Trace.endSection();
        }
    }

    public void s0(r6c r6cVar) {
        ArrayList arrayList = this.y1;
        if (arrayList != null) {
            arrayList.remove(r6cVar);
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        a aVar = this.F0;
        if (aVar == null || this.P0) {
            return;
        }
        boolean zE = aVar.e();
        boolean zF = this.F0.f();
        if (zE || zF) {
            if (!zE) {
                i = 0;
            }
            if (!zF) {
                i2 = 0;
            }
            v0(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!Z()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.R0 |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(d7c d7cVar) {
        this.D1 = d7cVar;
        eaf.j(this, d7cVar);
    }

    public void setAdapter(f6c f6cVar) {
        setLayoutFrozen(false);
        y0(f6cVar, false, true);
        k0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(i6c i6cVar) {
        if (i6cVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(i6cVar != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.z0) {
            this.d1 = null;
            this.b1 = null;
            this.c1 = null;
            this.a1 = null;
        }
        this.z0 = z;
        super.setClipToPadding(z);
        if (this.M0) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(j6c j6cVar) {
        j6cVar.getClass();
        this.Z0 = j6cVar;
        this.d1 = null;
        this.b1 = null;
        this.c1 = null;
        this.a1 = null;
    }

    public void setHasFixedSize(boolean z) {
        this.L0 = z;
    }

    public void setItemAnimator(k6c k6cVar) {
        k6c k6cVar2 = this.e1;
        if (k6cVar2 != null) {
            k6cVar2.e();
            this.e1.a = null;
        }
        this.e1 = k6cVar;
        if (k6cVar != null) {
            k6cVar.a = this.B1;
        }
    }

    public void setItemViewCacheSize(int i) {
        t6c t6cVar = this.c;
        t6cVar.e = i;
        t6cVar.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(a aVar) {
        u41 u41Var;
        if (aVar == this.F0) {
            return;
        }
        E0();
        if (this.F0 != null) {
            k6c k6cVar = this.e1;
            if (k6cVar != null) {
                k6cVar.e();
            }
            this.F0.r0(this.c);
            this.F0.s0(this.c);
            t6c t6cVar = this.c;
            t6cVar.a.clear();
            t6cVar.e();
            if (this.K0) {
                a aVar2 = this.F0;
                aVar2.g = false;
                aVar2.X(this);
            }
            this.F0.E0(null);
            this.F0 = null;
        } else {
            t6c t6cVar2 = this.c;
            t6cVar2.a.clear();
            t6cVar2.e();
        }
        ope opeVar = this.x0;
        ((xw2) opeVar.X).a0();
        ArrayList arrayList = (ArrayList) opeVar.Y;
        int size = arrayList.size() - 1;
        while (true) {
            u41Var = (u41) opeVar.o;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            u41Var.getClass();
            b7c b7cVarU = U(view);
            if (b7cVarU != null) {
                int i = b7cVarU.E0;
                RecyclerView recyclerView = u41Var.a;
                if (recyclerView.Z()) {
                    b7cVarU.F0 = i;
                    recyclerView.J1.add(b7cVarU);
                } else {
                    WeakHashMap weakHashMap = eaf.a;
                    b7cVarU.a.setImportantForAccessibility(i);
                }
                b7cVarU.E0 = 0;
            }
            arrayList.remove(size);
            size--;
        }
        RecyclerView recyclerView2 = u41Var.a;
        int childCount = recyclerView2.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView2.getChildAt(i2);
            recyclerView2.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView2.removeAllViews();
        this.F0 = aVar;
        if (aVar != null) {
            if (aVar.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(aVar);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(th2.g(aVar.b, sb));
            }
            aVar.E0(this);
            if (this.K0) {
                a aVar3 = this.F0;
                aVar3.g = true;
                aVar3.W(this);
            }
        }
        this.c.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        gh9 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            WeakHashMap weakHashMap = eaf.a;
            t9f.z(scrollingChildHelper.c);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(p6c p6cVar) {
        this.n1 = p6cVar;
    }

    @Deprecated
    public void setOnScrollListener(r6c r6cVar) {
        this.x1 = r6cVar;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.s1 = z;
    }

    public void setRecycledViewPool(b bVar) {
        t6c t6cVar = this.c;
        RecyclerView recyclerView = t6cVar.h;
        f6c f6cVar = recyclerView.E0;
        b bVar2 = t6cVar.g;
        if (bVar2 != null) {
            bVar2.detachForPoolingContainer(f6cVar, false);
        }
        b bVar3 = t6cVar.g;
        if (bVar3 != null) {
            bVar3.detach();
        }
        t6cVar.g = bVar;
        if (bVar != null && recyclerView.getAdapter() != null) {
            t6cVar.g.attach();
        }
        t6cVar.d();
    }

    @Deprecated
    public void setRecyclerListener(u6c u6cVar) {
    }

    public void setScrollState(int i) {
        hd7 hd7Var;
        if (i == this.f1) {
            return;
        }
        if (Q1) {
            new Exception();
        }
        this.f1 = i;
        if (i != 2) {
            a7c a7cVar = this.t1;
            a7cVar.Z.removeCallbacks(a7cVar);
            a7cVar.c.abortAnimation();
            a aVar = this.F0;
            if (aVar != null && (hd7Var = aVar.e) != null) {
                hd7Var.k();
            }
        }
        a aVar2 = this.F0;
        if (aVar2 != null) {
            aVar2.n0(i);
        }
        h0();
        r6c r6cVar = this.x1;
        if (r6cVar != null) {
            r6cVar.a(this, i);
        }
        ArrayList arrayList = this.y1;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((r6c) this.y1.get(size)).a(this, i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 1) {
            this.m1 = viewConfiguration.getScaledTouchSlop();
        } else {
            this.m1 = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(z6c z6cVar) {
        this.c.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().h(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.P0) {
            n("Do not suppressLayout in layout or scroll");
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.P0 = true;
                this.Q0 = true;
                E0();
                return;
            }
            this.P0 = false;
            if (this.O0 && this.F0 != null && this.E0 != null) {
                requestLayout();
            }
            this.O0 = false;
        }
    }

    public final void t(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = eaf.a;
        setMeasuredDimension(a.h(i, paddingRight, getMinimumWidth()), a.h(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void t0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.B0;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof n6c) {
            n6c n6cVar = (n6c) layoutParams;
            if (!n6cVar.c) {
                int i = rect.left;
                Rect rect2 = n6cVar.b;
                rect.left = i - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.F0.v0(this, view, this.B0, !this.M0, view2 == null);
    }

    public final void u(View view) {
        b7c b7cVarU = U(view);
        f6c f6cVar = this.E0;
        if (f6cVar != null && b7cVarU != null) {
            f6cVar.x(b7cVarU);
        }
        ArrayList arrayList = this.U0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((o6c) this.U0.get(size)).b(view);
            }
        }
    }

    public final void u0() {
        VelocityTracker velocityTracker = this.h1;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        a(0);
        EdgeEffect edgeEffect = this.a1;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.a1.isFinished();
        }
        EdgeEffect edgeEffect2 = this.b1;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.b1.isFinished();
        }
        EdgeEffect edgeEffect3 = this.c1;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.c1.isFinished();
        }
        EdgeEffect edgeEffect4 = this.d1;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.d1.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = eaf.a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x038d  */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v() {
        /*
            Method dump skipped, instructions count: 939
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.v():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean v0(int r19, int r20, android.view.MotionEvent r21, int r22) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.v0(int, int, android.view.MotionEvent, int):boolean");
    }

    public final void w() {
        maf mafVar;
        View viewI;
        x6c x6cVar = this.w1;
        x6cVar.a(1);
        G(x6cVar);
        x6cVar.j = false;
        C0();
        v2b v2bVar = this.y0;
        ((kgd) v2bVar.b).clear();
        uq7 uq7Var = (uq7) v2bVar.c;
        uq7Var.a();
        e0();
        j0();
        b7c b7cVarT = null;
        View focusedChild = (this.s1 && hasFocus() && this.E0 != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewI = I(focusedChild)) != null) {
            b7cVarT = T(viewI);
        }
        if (b7cVarT == null) {
            x6cVar.n = -1L;
            x6cVar.m = -1;
            x6cVar.o = -1;
        } else {
            x6cVar.n = this.E0.b ? b7cVarT.X : -1L;
            x6cVar.m = this.V0 ? -1 : b7cVarT.p() ? b7cVarT.o : b7cVarT.g();
            View focusedChild2 = b7cVarT.a;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            x6cVar.o = id;
        }
        x6cVar.i = x6cVar.k && this.A1;
        this.A1 = false;
        this.z1 = false;
        x6cVar.h = x6cVar.l;
        x6cVar.f = this.E0.j();
        K(this.E1);
        boolean z = x6cVar.k;
        kgd kgdVar = (kgd) v2bVar.b;
        if (z) {
            int iZ = this.x0.z();
            for (int i = 0; i < iZ; i++) {
                b7c b7cVarU = U(this.x0.y(i));
                if (!b7cVarU.w() && (!b7cVarU.n() || this.E0.b)) {
                    k6c k6cVar = this.e1;
                    k6c.b(b7cVarU);
                    b7cVarU.j();
                    k6cVar.getClass();
                    ms msVar = new ms(7);
                    msVar.c(b7cVarU);
                    maf mafVarA = (maf) kgdVar.get(b7cVarU);
                    if (mafVarA == null) {
                        mafVarA = maf.a();
                        kgdVar.put(b7cVarU, mafVarA);
                    }
                    mafVarA.b = msVar;
                    mafVarA.a |= 4;
                    if (x6cVar.i && b7cVarU.s() && !b7cVarU.p() && !b7cVarU.w() && !b7cVarU.n()) {
                        uq7Var.f(Q(b7cVarU), b7cVarU);
                    }
                }
            }
        }
        if (x6cVar.l) {
            int iD = this.x0.D();
            for (int i2 = 0; i2 < iD; i2++) {
                b7c b7cVarU2 = U(this.x0.C(i2));
                if (P1 && b7cVarU2.c == -1 && !b7cVarU2.p()) {
                    throw new IllegalStateException(th2.g(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
                }
                if (!b7cVarU2.w() && b7cVarU2.o == -1) {
                    b7cVarU2.o = b7cVarU2.c;
                }
            }
            boolean z2 = x6cVar.g;
            x6cVar.g = false;
            this.F0.j0(this.c, x6cVar);
            x6cVar.g = z2;
            for (int i3 = 0; i3 < this.x0.z(); i3++) {
                b7c b7cVarU3 = U(this.x0.y(i3));
                if (!b7cVarU3.w() && ((mafVar = (maf) kgdVar.get(b7cVarU3)) == null || (mafVar.a & 4) == 0)) {
                    k6c.b(b7cVarU3);
                    boolean zK = b7cVarU3.k(8192);
                    k6c k6cVar2 = this.e1;
                    b7cVarU3.j();
                    k6cVar2.getClass();
                    ms msVar2 = new ms(7);
                    msVar2.c(b7cVarU3);
                    if (zK) {
                        l0(b7cVarU3, msVar2);
                    } else {
                        maf mafVarA2 = (maf) kgdVar.get(b7cVarU3);
                        if (mafVarA2 == null) {
                            mafVarA2 = maf.a();
                            kgdVar.put(b7cVarU3, mafVarA2);
                        }
                        mafVarA2.a |= 2;
                        mafVarA2.b = msVar2;
                    }
                }
            }
            p();
        } else {
            p();
        }
        f0(true);
        D0(false);
        x6cVar.e = 2;
    }

    public final void w0(int i, int i2, int[] iArr) {
        b7c b7cVar;
        C0();
        e0();
        Trace.beginSection("RV Scroll");
        x6c x6cVar = this.w1;
        G(x6cVar);
        int iX0 = i != 0 ? this.F0.x0(i, this.c, x6cVar) : 0;
        int iZ0 = i2 != 0 ? this.F0.z0(i2, this.c, x6cVar) : 0;
        Trace.endSection();
        int iZ = this.x0.z();
        for (int i3 = 0; i3 < iZ; i3++) {
            View viewY = this.x0.y(i3);
            b7c b7cVarT = T(viewY);
            if (b7cVarT != null && (b7cVar = b7cVarT.x0) != null) {
                int left = viewY.getLeft();
                int top = viewY.getTop();
                View view = b7cVar.a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        f0(true);
        D0(false);
        if (iArr != null) {
            iArr[0] = iX0;
            iArr[1] = iZ0;
        }
    }

    public final void x() {
        C0();
        e0();
        x6c x6cVar = this.w1;
        x6cVar.a(6);
        this.w0.m();
        x6cVar.f = this.E0.j();
        x6cVar.d = 0;
        if (this.o != null) {
            f6c f6cVar = this.E0;
            int iT = hr1.t(f6cVar.c);
            if (iT == 1 ? f6cVar.j() > 0 : iT != 2) {
                Parcelable parcelable = this.o.c;
                if (parcelable != null) {
                    this.F0.l0(parcelable);
                }
                this.o = null;
            }
        }
        x6cVar.h = false;
        this.F0.j0(this.c, x6cVar);
        x6cVar.g = false;
        x6cVar.k = x6cVar.k && this.e1 != null;
        x6cVar.e = 4;
        f0(true);
        D0(false);
    }

    public final void x0(int i) {
        if (this.P0) {
            return;
        }
        E0();
        a aVar = this.F0;
        if (aVar == null) {
            return;
        }
        aVar.y0(i);
        awakenScrollBars();
    }

    public final boolean y(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    public final void y0(f6c f6cVar, boolean z, boolean z2) {
        f6c f6cVar2 = this.E0;
        jw4 jw4Var = this.b;
        if (f6cVar2 != null) {
            f6cVar2.B(jw4Var);
            this.E0.u(this);
        }
        if (!z || z2) {
            o0();
        }
        b9 b9Var = this.w0;
        b9Var.N((ArrayList) b9Var.o);
        b9Var.N((ArrayList) b9Var.X);
        b9Var.b = 0;
        f6c f6cVar3 = this.E0;
        this.E0 = f6cVar;
        if (f6cVar != null) {
            f6cVar.z(jw4Var);
            f6cVar.q(this);
        }
        a aVar = this.F0;
        if (aVar != null) {
            aVar.V();
        }
        t6c t6cVar = this.c;
        f6c f6cVar4 = this.E0;
        t6cVar.a.clear();
        t6cVar.e();
        b bVar = t6cVar.g;
        if (bVar != null) {
            bVar.detachForPoolingContainer(f6cVar3, true);
        }
        t6cVar.c().onAdapterChanged(f6cVar3, f6cVar4, z);
        t6cVar.d();
        this.w1.g = true;
    }

    public final void z(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().e(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final boolean z0(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        float fP = pa2.p(edgeEffect) * i2;
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.a * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d = S1;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f))) < fP;
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) throws NoSuchMethodException, SecurityException {
        char c;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i);
        this.b = new jw4(6, this);
        this.c = new t6c(this);
        this.y0 = new v2b(14);
        this.A0 = new e6c(this, 0);
        this.B0 = new Rect();
        this.C0 = new Rect();
        this.D0 = new RectF();
        this.G0 = new ArrayList();
        this.H0 = new ArrayList();
        this.I0 = new ArrayList();
        this.N0 = 0;
        this.V0 = false;
        this.W0 = false;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = Y1;
        this.e1 = new w84();
        this.f1 = 0;
        this.g1 = -1;
        this.q1 = Float.MIN_VALUE;
        this.r1 = Float.MIN_VALUE;
        int i2 = 1;
        this.s1 = true;
        this.t1 = new a7c(this);
        this.v1 = V1 ? new ry2() : null;
        x6c x6cVar = new x6c();
        x6cVar.a = -1;
        x6cVar.c = 0;
        x6cVar.d = 0;
        x6cVar.e = 1;
        x6cVar.f = 0;
        x6cVar.g = false;
        x6cVar.h = false;
        x6cVar.i = false;
        x6cVar.j = false;
        x6cVar.k = false;
        x6cVar.l = false;
        this.w1 = x6cVar;
        this.z1 = false;
        this.A1 = false;
        za6 za6Var = new za6(this);
        this.B1 = za6Var;
        this.C1 = false;
        this.E1 = new int[2];
        this.G1 = new int[2];
        this.H1 = new int[2];
        this.I1 = new int[2];
        this.J1 = new ArrayList();
        this.K1 = new e6c(this, i2);
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = new lv1(27, this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.m1 = viewConfiguration.getScaledTouchSlop();
        this.q1 = faf.a(viewConfiguration);
        this.r1 = faf.b(viewConfiguration);
        this.o1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.p1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.e1.a = za6Var;
        this.w0 = new b9(new ea6(24, this));
        u41 u41Var = new u41();
        u41Var.a = this;
        this.x0 = new ope(u41Var);
        WeakHashMap weakHashMap = eaf.a;
        if (w9f.c(this) == 0) {
            w9f.m(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.T0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new d7c(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, svb.RecyclerView, i, 0);
        z9f.d(this, context, svb.RecyclerView, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(svb.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(svb.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.z0 = typedArrayObtainStyledAttributes.getBoolean(svb.RecyclerView_android_clipToPadding, true);
        if (typedArrayObtainStyledAttributes.getBoolean(svb.RecyclerView_fastScrollEnabled, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(svb.RecyclerView_fastScrollVerticalThumbDrawable);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(svb.RecyclerView_fastScrollVerticalTrackDrawable);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(svb.RecyclerView_fastScrollHorizontalThumbDrawable);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(svb.RecyclerView_fastScrollHorizontalTrackDrawable);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(th2.g(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            c = 2;
            new s85(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(umb.fastscroll_default_thickness), resources.getDimensionPixelSize(umb.fastscroll_minimum_range), resources.getDimensionPixelOffset(umb.fastscroll_margin));
        } else {
            c = 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(a.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(W1);
                        objArr = new Object[4];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[c] = Integer.valueOf(i);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((a) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e3);
                } catch (ClassNotFoundException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e4);
                } catch (IllegalAccessException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e5);
                } catch (InstantiationException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e6);
                } catch (InvocationTargetException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e7);
                }
            }
        }
        int[] iArr = R1;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        z9f.d(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
        setTag(l0b.b, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        a aVar = this.F0;
        if (aVar != null) {
            return aVar.u(layoutParams);
        }
        throw new IllegalStateException(th2.g(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}
