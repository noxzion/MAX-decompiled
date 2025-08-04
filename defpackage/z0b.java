package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class z0b extends FrameLayout {
    public static final /* synthetic */ int A0 = 0;
    public t0b a;
    public x0b b;
    public boolean c;
    public boolean o;
    public ValueAnimator w0;
    public final iaf x0;
    public final t97 y0;
    public int z0;

    public z0b(Context context) {
        super(context, null);
        this.b = x0b.a;
        this.c = true;
        this.x0 = new iaf(getContext(), this, new y0b(this));
        this.y0 = ez3.O(3, new r0b(this, 2));
        this.z0 = -1;
        a24.Z(this, 300L, new eu5(25, this));
    }

    public static void a(z0b z0bVar, float f) {
        z0bVar.setBackgroundAlpha(f);
    }

    public static void b(z0b z0bVar, float f) {
        z0bVar.setBackgroundAlpha(f);
    }

    public static void c(z0b z0bVar, float f, float f2) {
        if (f2 != 0.0f) {
            f2 = 1 - f2;
        }
        if (f > f2) {
            z0bVar.setBackgroundAlpha(1 - f);
        }
    }

    public static void d(z0b z0bVar, i26 i26Var, float f, ValueAnimator valueAnimator) {
        t0b t0bVar = z0bVar.a;
        if (t0bVar == null) {
            return;
        }
        t0bVar.f().offsetTopAndBottom(((Integer) valueAnimator.getAnimatedValue()).intValue() - t0bVar.f().getTop());
        z0bVar.getHalfExpandedViewHelper().a(t0bVar.f().getTop());
        t0bVar.m(t0bVar.f().getTop());
        i26Var.invoke(Float.valueOf(valueAnimator.getAnimatedFraction()), Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q0b getHalfExpandedViewHelper() {
        return (q0b) this.y0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getScrollStateOffset() {
        int iOrdinal = this.b.ordinal();
        Integer numValueOf = null;
        if (iOrdinal == 0) {
            t0b t0bVar = this.a;
            if (t0bVar != null) {
                numValueOf = Integer.valueOf(t0bVar.e());
            }
        } else if (iOrdinal == 1) {
            t0b t0bVar2 = this.a;
            if (t0bVar2 != null) {
                numValueOf = Integer.valueOf(t0bVar2.c());
            }
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            t0b t0bVar3 = this.a;
            if (t0bVar3 != null) {
                numValueOf = Integer.valueOf(t0bVar3.a());
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    private final int getViewDragHeight() {
        View viewF;
        t0b t0bVar = this.a;
        if (t0bVar == null || (viewF = t0bVar.f()) == null) {
            return 0;
        }
        return viewF.getHeight();
    }

    public static /* synthetic */ void i(z0b z0bVar, int i, r0b r0bVar, r0b r0bVar2, i26 i26Var, int i2) {
        s16 qgaVar = r0bVar;
        if ((i2 & 2) != 0) {
            qgaVar = new qga(20);
        }
        s16 qgaVar2 = r0bVar2;
        if ((i2 & 4) != 0) {
            qgaVar2 = new qga(20);
        }
        z0bVar.h(i, qgaVar, qgaVar2, i26Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBackgroundAlpha(float f) {
        Drawable background = getBackground();
        if (background != null) {
            background.setAlpha((int) (gwf.i(f, 0.0f, 1.0f) * 255));
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        if (this.x0.f()) {
            WeakHashMap weakHashMap = eaf.a;
            postInvalidateOnAnimation();
        }
    }

    public final t0b getCallback() {
        return this.a;
    }

    public final x0b getScrollState() {
        return this.b;
    }

    public final boolean getStackFromBottom() {
        return this.c;
    }

    public final void h(int i, s16 s16Var, s16 s16Var2, i26 i26Var) {
        View viewF;
        ValueAnimator valueAnimator = this.w0;
        float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
        ValueAnimator valueAnimator2 = this.w0;
        if (valueAnimator2 != null) {
            vx3.f(valueAnimator2);
        }
        t0b t0bVar = this.a;
        if (t0bVar == null || (viewF = t0bVar.f()) == null) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(viewF.getTop(), i);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new jf(this, i26Var, animatedFraction, 1));
        valueAnimatorOfInt.addListener(new sg(s16Var2, this, s16Var, 1));
        valueAnimatorOfInt.start();
        this.w0 = valueAnimatorOfInt;
    }

    public final void j(boolean z) {
        View viewF;
        this.b = x0b.a;
        if (getViewDragHeight() > 0) {
            int scrollStateOffset = getScrollStateOffset();
            t0b t0bVar = this.a;
            if (t0bVar != null) {
                t0bVar.i();
            }
            if (z) {
                i(this, scrollStateOffset, new r0b(this, 1), null, new s0b(this, 1), 4);
            } else {
                t0b t0bVar2 = this.a;
                if (t0bVar2 != null && (viewF = t0bVar2.f()) != null) {
                    viewF.offsetTopAndBottom(scrollStateOffset);
                }
                t0b t0bVar3 = this.a;
                if (t0bVar3 != null) {
                    t0bVar3.h();
                }
                setBackgroundAlpha(0.0f);
            }
        }
        invalidate();
    }

    public final void k() {
        this.b = x0b.c;
        if (getViewDragHeight() > 0) {
            i(this, getScrollStateOffset(), null, new r0b(this, 0), new s0b(this, 0), 2);
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getAction()
            r1 = 2
            if (r0 != r1) goto L1b
            t0b r0 = r3.a
            if (r0 == 0) goto L1b
            float r1 = r4.getX()
            float r2 = r4.getY()
            boolean r0 = r0.n(r1, r2)
            r1 = 1
            if (r0 != r1) goto L1b
            goto L1c
        L1b:
            r1 = 0
        L1c:
            r3.o = r1
            iaf r3 = r3.x0     // Catch: java.lang.Throwable -> L29
            boolean r3 = r3.o(r4)     // Catch: java.lang.Throwable -> L29
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L29
            goto L30
        L29:
            r3 = move-exception
            kcc r4 = new kcc
            r4.<init>(r3)
            r3 = r4
        L30:
            java.lang.Throwable r4 = defpackage.mcc.a(r3)
            if (r4 == 0) goto L3d
            java.lang.String r0 = "PopupLayout"
            java.lang.String r1 = "onInterceptTouchEvent fail, issue ONEME-9645"
            defpackage.udd.s(r0, r1, r4)
        L3d:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r0 = r3 instanceof defpackage.kcc
            if (r0 == 0) goto L44
            r3 = r4
        L44:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z0b.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View viewF;
        t0b t0bVar = this.a;
        if (t0bVar == null || (viewF = t0bVar.f()) == null) {
            return;
        }
        int scrollStateOffset = (this.w0 == null && this.x0.a == 0) ? getScrollStateOffset() : viewF.getTop();
        super.onLayout(z, i, i2, i3, i4);
        ViewGroup.LayoutParams layoutParams = viewF.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i5 = scrollStateOffset - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
        viewF.offsetTopAndBottom(i5);
        q0b halfExpandedViewHelper = getHalfExpandedViewHelper();
        halfExpandedViewHelper.b = 0;
        halfExpandedViewHelper.a(i5);
        if (this.z0 != viewF.getMeasuredHeight()) {
            this.z0 = viewF.getMeasuredHeight();
            if (this.w0 != null) {
                int iOrdinal = this.b.ordinal();
                if (iOrdinal == 0) {
                    j(true);
                } else if (iOrdinal == 1) {
                    setHalfScreen(null);
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    k();
                }
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof w0b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        w0b w0bVar = (w0b) parcelable;
        super.onRestoreInstanceState(w0bVar.getSuperState());
        x0b x0bVar = (x0b) x0b.X.get(w0bVar.a);
        this.b = x0bVar;
        this.c = w0bVar.b;
        int iOrdinal = x0bVar.ordinal();
        if (iOrdinal == 0) {
            j(false);
        } else if (iOrdinal == 1) {
            setHalfScreen(null);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            k();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new w0b(super.onSaveInstanceState(), this.b.ordinal(), this.c);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object kccVar;
        iaf iafVar = this.x0;
        if (iafVar.r == null) {
            super.onTouchEvent(motionEvent);
        }
        this.o = true;
        try {
            iafVar.i(motionEvent);
            kccVar = Boolean.TRUE;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s("PopupLayout", "onTouchEvent fail, issue ONEME-9645", thA);
        }
        Boolean bool = Boolean.FALSE;
        if (kccVar instanceof kcc) {
            kccVar = bool;
        }
        return ((Boolean) kccVar).booleanValue();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        iaf iafVar = this.x0;
        int i = iafVar.a;
        if (i == 2 || i == 1) {
            return;
        }
        iafVar.a();
        if (iafVar.a == 2) {
            OverScroller overScroller = iafVar.p;
            overScroller.getCurrX();
            overScroller.getCurrY();
            overScroller.abortAnimation();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            iafVar.q.L(iafVar.r, currX, currY);
        }
        iafVar.m(0);
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
        if (this.b == x0b.a) {
            setBackgroundAlpha(0.0f);
        } else {
            setBackgroundAlpha(1.0f);
        }
    }

    public final void setCallback(t0b t0bVar) {
        this.a = t0bVar;
    }

    public final void setHalfScreen(i26 i26Var) {
        this.b = x0b.b;
        if (getViewDragHeight() > 0) {
            int scrollStateOffset = getScrollStateOffset();
            if (i26Var == null) {
                i26Var = new s0b(this, 2);
            }
            h(scrollStateOffset, new qga(20), new r0b(this, 3), i26Var);
        } else if (this.b == x0b.a) {
            setBackgroundAlpha(0.0f);
        } else {
            setBackgroundAlpha(1.0f);
        }
        invalidate();
    }

    public final void setScrollState(x0b x0bVar) {
        this.b = x0bVar;
    }

    public final void setStackFromBottom(boolean z) {
        this.c = z;
    }
}
