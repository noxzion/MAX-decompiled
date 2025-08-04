package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import defpackage.acf;
import defpackage.am7;
import defpackage.cme;
import defpackage.csf;
import defpackage.dsf;
import defpackage.eaf;
import defpackage.esf;
import defpackage.gm8;
import defpackage.hh9;
import defpackage.i7;
import defpackage.ih9;
import defpackage.l6;
import defpackage.lsf;
import defpackage.m6;
import defpackage.ms;
import defpackage.n6;
import defpackage.nsf;
import defpackage.o6;
import defpackage.p6;
import defpackage.pl8;
import defpackage.pob;
import defpackage.qy6;
import defpackage.r9f;
import defpackage.rle;
import defpackage.s24;
import defpackage.t24;
import defpackage.t9f;
import defpackage.trf;
import defpackage.ylb;
import java.util.WeakHashMap;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements s24, hh9, ih9 {
    public static final int[] U0 = {ylb.actionBarSize, R.attr.windowContentOverlay};
    public static final nsf V0;
    public static final Rect W0;
    public boolean A0;
    public boolean B0;
    public int C0;
    public int D0;
    public final Rect E0;
    public final Rect F0;
    public final Rect G0;
    public final Rect H0;
    public nsf I0;
    public nsf J0;
    public nsf K0;
    public nsf L0;
    public n6 M0;
    public OverScroller N0;
    public ViewPropertyAnimator O0;
    public final l6 P0;
    public final m6 Q0;
    public final m6 R0;
    public final ms S0;
    public final p6 T0;
    public int a;
    public int b;
    public ContentFrameLayout c;
    public ActionBarContainer o;
    public t24 w0;
    public Drawable x0;
    public boolean y0;
    public boolean z0;

    static {
        esf dsfVar = Build.VERSION.SDK_INT >= 30 ? new dsf() : new csf();
        dsfVar.f(qy6.b(0, 1, 0, 1));
        V0 = dsfVar.b();
        W0 = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.E0 = new Rect();
        this.F0 = new Rect();
        this.G0 = new Rect();
        this.H0 = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        nsf nsfVar = nsf.b;
        this.I0 = nsfVar;
        this.J0 = nsfVar;
        this.K0 = nsfVar;
        this.L0 = nsfVar;
        this.P0 = new l6(0, this);
        this.Q0 = new m6(this, 0);
        this.R0 = new m6(this, 1);
        c(context);
        this.S0 = new ms(6);
        p6 p6Var = new p6(context, 0);
        p6Var.setWillNotDraw(true);
        this.T0 = p6Var;
        addView(p6Var);
    }

    public static boolean a(View view, Rect rect, boolean z) {
        boolean z2;
        o6 o6Var = (o6) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) o6Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) o6Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) o6Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) o6Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) o6Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) o6Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) o6Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) o6Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    public final void b() {
        removeCallbacks(this.Q0);
        removeCallbacks(this.R0);
        ViewPropertyAnimator viewPropertyAnimator = this.O0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(U0);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.x0 = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.N0 = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof o6;
    }

    public final void d(int i) {
        e();
        if (i == 2) {
            this.w0.getClass();
        } else if (i == 5) {
            this.w0.getClass();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.x0 != null) {
            if (this.o.getVisibility() == 0) {
                translationY = (int) (this.o.getTranslationY() + this.o.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.x0.setBounds(0, translationY, getWidth(), this.x0.getIntrinsicHeight() + translationY);
            this.x0.draw(canvas);
        }
    }

    public final void e() {
        t24 wrapper;
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(pob.action_bar_activity_content);
            this.o = (ActionBarContainer) findViewById(pob.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(pob.action_bar);
            if (callbackFindViewById instanceof t24) {
                wrapper = (t24) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.w0 = wrapper;
        }
    }

    public final void f(Menu menu, gm8 gm8Var) {
        e();
        cme cmeVar = (cme) this.w0;
        i7 i7Var = cmeVar.m;
        Toolbar toolbar = cmeVar.a;
        if (i7Var == null) {
            cmeVar.m = new i7(toolbar.getContext());
        }
        i7 i7Var2 = cmeVar.m;
        i7Var2.X = gm8Var;
        pl8 pl8Var = (pl8) menu;
        if (pl8Var == null && toolbar.a == null) {
            return;
        }
        toolbar.f();
        pl8 pl8Var2 = toolbar.a.a;
        if (pl8Var2 == pl8Var) {
            return;
        }
        if (pl8Var2 != null) {
            pl8Var2.r(toolbar.d1);
            pl8Var2.r(toolbar.e1);
        }
        if (toolbar.e1 == null) {
            toolbar.e1 = new rle(toolbar);
        }
        i7Var2.F0 = true;
        if (pl8Var != null) {
            pl8Var.b(i7Var2, toolbar.B0);
            pl8Var.b(toolbar.e1, toolbar.B0);
        } else {
            i7Var2.k(toolbar.B0, null);
            toolbar.e1.k(toolbar.B0, null);
            i7Var2.i();
            toolbar.e1.i();
        }
        toolbar.a.setPopupTheme(toolbar.C0);
        toolbar.a.setPresenter(i7Var2);
        toolbar.d1 = i7Var2;
        toolbar.x();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new o6(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new o6(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.o;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        ms msVar = this.S0;
        return msVar.c | msVar.b;
    }

    public CharSequence getTitle() {
        e();
        return ((cme) this.w0).a.getTitle();
    }

    @Override // defpackage.ih9
    public final void i(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        j(view, i, i2, i3, i4, i5);
    }

    @Override // defpackage.hh9
    public final void j(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // defpackage.hh9
    public final boolean k(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // defpackage.hh9
    public final void l(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.hh9
    public final void m(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.hh9
    public final void n(View view, int i, int i2, int[] iArr, int i3) {
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        e();
        nsf nsfVarF = nsf.f(this, windowInsets);
        boolean zA = a(this.o, new Rect(nsfVarF.b(), nsfVarF.d(), nsfVarF.c(), nsfVarF.a()), false);
        WeakHashMap weakHashMap = eaf.a;
        Rect rect = this.E0;
        t9f.b(this, nsfVarF, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        lsf lsfVar = nsfVarF.a;
        nsf nsfVarL = lsfVar.l(i, i2, i3, i4);
        this.I0 = nsfVarL;
        boolean z = true;
        if (!this.J0.equals(nsfVarL)) {
            this.J0 = this.I0;
            zA = true;
        }
        Rect rect2 = this.F0;
        if (rect2.equals(rect)) {
            z = zA;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return lsfVar.a().a.c().a.b().e();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c(getContext());
        WeakHashMap weakHashMap = eaf.a;
        r9f.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                o6 o6Var = (o6) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) o6Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) o6Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.A0 || !z) {
            return false;
        }
        this.N0.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.N0.getFinalY() > this.o.getHeight()) {
            b();
            this.R0.run();
        } else {
            b();
            this.Q0.run();
        }
        this.B0 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.C0 + i2;
        this.C0 = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        trf trfVar;
        acf acfVar;
        this.S0.b = i;
        this.C0 = getActionBarHideOffset();
        b();
        n6 n6Var = this.M0;
        if (n6Var == null || (acfVar = (trfVar = (trf) n6Var).x) == null) {
            return;
        }
        acfVar.a();
        trfVar.x = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.o.getVisibility() != 0) {
            return false;
        }
        return this.A0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.A0 || this.B0) {
            return;
        }
        if (this.C0 <= this.o.getHeight()) {
            b();
            postDelayed(this.Q0, 600L);
        } else {
            b();
            postDelayed(this.R0, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        e();
        int i2 = this.D0 ^ i;
        this.D0 = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        n6 n6Var = this.M0;
        if (n6Var != null) {
            ((trf) n6Var).t = !z2;
            if (z || !z2) {
                trf trfVar = (trf) n6Var;
                if (trfVar.u) {
                    trfVar.u = false;
                    trfVar.j0(true);
                }
            } else {
                trf trfVar2 = (trf) n6Var;
                if (!trfVar2.u) {
                    trfVar2.u = true;
                    trfVar2.j0(true);
                }
            }
        }
        if ((i2 & 256) == 0 || this.M0 == null) {
            return;
        }
        WeakHashMap weakHashMap = eaf.a;
        r9f.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.b = i;
        n6 n6Var = this.M0;
        if (n6Var != null) {
            ((trf) n6Var).s = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        b();
        this.o.setTranslationY(-Math.max(0, Math.min(i, this.o.getHeight())));
    }

    public void setActionBarVisibilityCallback(n6 n6Var) {
        this.M0 = n6Var;
        if (getWindowToken() != null) {
            ((trf) this.M0).s = this.b;
            int i = this.D0;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = eaf.a;
                r9f.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.z0 = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.A0) {
            this.A0 = z;
            if (z) {
                return;
            }
            b();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        e();
        cme cmeVar = (cme) this.w0;
        cmeVar.d = i != 0 ? am7.n(cmeVar.a.getContext(), i) : null;
        cmeVar.c();
    }

    public void setLogo(int i) {
        e();
        cme cmeVar = (cme) this.w0;
        cmeVar.e = i != 0 ? am7.n(cmeVar.a.getContext(), i) : null;
        cmeVar.c();
    }

    public void setOverlayMode(boolean z) {
        this.y0 = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // defpackage.s24
    public void setWindowCallback(Window.Callback callback) {
        e();
        ((cme) this.w0).k = callback;
    }

    @Override // defpackage.s24
    public void setWindowTitle(CharSequence charSequence) {
        e();
        cme cmeVar = (cme) this.w0;
        if (cmeVar.g) {
            return;
        }
        cmeVar.h = charSequence;
        if ((cmeVar.b & 8) != 0) {
            Toolbar toolbar = cmeVar.a;
            toolbar.setTitle(charSequence);
            if (cmeVar.g) {
                eaf.k(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new o6(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        e();
        cme cmeVar = (cme) this.w0;
        cmeVar.d = drawable;
        cmeVar.c();
    }
}
