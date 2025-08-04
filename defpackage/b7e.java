package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class b7e extends FrameLayout {
    public static final /* synthetic */ int w0 = 0;
    public final iaf a;
    public boolean b;
    public ValueAnimator c;
    public a7e o;

    public b7e(Context context) {
        super(context, null);
        iaf iafVar = new iaf(getContext(), this, new yp0(2, this));
        iafVar.b = (int) (1.0f * iafVar.b);
        this.a = iafVar;
    }

    public static void a(b7e b7eVar, float f) {
        b7eVar.setBackgroundAlpha(f);
    }

    public static void b(b7e b7eVar, float f, float f2) {
        if (f2 != 0.0f) {
            f2 = 1 - f2;
        }
        if (f > f2) {
            b7eVar.setBackgroundAlpha(1 - f);
        }
    }

    private final void setBackgroundAlpha(float f) {
        Drawable background = getBackground();
        if (background != null) {
            background.setAlpha((int) (gwf.i(f, 0.0f, 1.0f) * 255));
        }
    }

    public final void c(int i, int i2, s16 s16Var, s16 s16Var2, i26 i26Var) {
        a7e a7eVar = this.o;
        if (a7eVar == null) {
            return;
        }
        ValueAnimator valueAnimator = this.c;
        float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
        ValueAnimator valueAnimator2 = this.c;
        if (valueAnimator2 != null) {
            vx3.f(valueAnimator2);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new jf(a7eVar, i26Var, animatedFraction, 2));
        valueAnimatorOfInt.addListener(new sg(s16Var2, this, s16Var, 2));
        valueAnimatorOfInt.start();
        this.c = valueAnimatorOfInt;
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.a.f()) {
            postInvalidateOnAnimation();
        }
    }

    public final void d() {
        a7e a7eVar = this.o;
        if (a7eVar == null) {
            return;
        }
        j8e j8eVar = (j8e) a7eVar;
        if (((hca) j8eVar.c).getHeight() > 0) {
            c(j8eVar.q(), j8eVar.p(), new opd(11), new opd(11), new z6e(this, 0));
        }
        invalidate();
    }

    public final a7e getCallback() {
        return this.o;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.a.o(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a7e a7eVar = this.o;
        if (a7eVar == null) {
            return;
        }
        j8e j8eVar = (j8e) a7eVar;
        hca hcaVar = (hca) j8eVar.c;
        int top = hcaVar.getHeight() > 0 ? hcaVar.getTop() : j8eVar.q();
        super.onLayout(z, i, i2, i3, i4);
        hcaVar.offsetTopAndBottom(top);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.a.i(motionEvent);
        return true;
    }

    public final void setCallback(a7e a7eVar) {
        this.o = a7eVar;
    }
}
