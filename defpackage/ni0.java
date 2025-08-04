package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class ni0 extends ProgressBar {
    public static final int D0 = kvb.Widget_MaterialComponents_ProgressIndicator;
    public final li0 A0;
    public final mi0 B0;
    public final mi0 C0;
    public final oi0 a;
    public int b;
    public final boolean c;
    public final int o;
    public dh w0;
    public boolean x0;
    public int y0;
    public final li0 z0;

    public ni0(Context context, AttributeSet attributeSet, int i, int i2) {
        super(tw7.a(context, attributeSet, i, D0), attributeSet, i);
        this.x0 = false;
        this.y0 = 4;
        this.z0 = new li0(this, 0);
        this.A0 = new li0(this, 1);
        this.B0 = new mi0(this, 0);
        this.C0 = new mi0(this, 1);
        Context context2 = getContext();
        this.a = a(context2, attributeSet);
        TypedArray typedArrayD = she.d(context2, attributeSet, xvb.BaseProgressIndicator, i, i2, new int[0]);
        typedArrayD.getInt(xvb.BaseProgressIndicator_showDelay, -1);
        this.o = Math.min(typedArrayD.getInt(xvb.BaseProgressIndicator_minHideDelay, -1), 1000);
        typedArrayD.recycle();
        this.w0 = new dh();
        this.c = true;
    }

    private qn4 getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().A0;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().A0;
    }

    public abstract oi0 a(Context context, AttributeSet attributeSet);

    public void b(int i) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() != null) {
                getProgressDrawable().jumpToCurrentState();
                return;
            }
            return;
        }
        if (getProgressDrawable() != null) {
            this.b = i;
            this.x0 = true;
            if (getIndeterminateDrawable().isVisible()) {
                dh dhVar = this.w0;
                ContentResolver contentResolver = getContext().getContentResolver();
                dhVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().B0.c0();
                    return;
                }
            }
            this.B0.a(getIndeterminateDrawable());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c() {
        /*
            r2 = this;
            java.util.WeakHashMap r0 = defpackage.eaf.a
            boolean r0 = r2.isAttachedToWindow()
            if (r0 == 0) goto L2c
            int r0 = r2.getWindowVisibility()
            if (r0 != 0) goto L2c
            r0 = r2
        Lf:
            int r1 = r0.getVisibility()
            if (r1 == 0) goto L16
            goto L2c
        L16:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L23
            int r2 = r2.getWindowVisibility()
            if (r2 != 0) goto L2c
            goto L27
        L23:
            boolean r1 = r0 instanceof android.view.View
            if (r1 != 0) goto L29
        L27:
            r2 = 1
            goto L2d
        L29:
            android.view.View r0 = (android.view.View) r0
            goto Lf
        L2c:
            r2 = 0
        L2d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni0.c():boolean");
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.a.f;
    }

    public int[] getIndicatorColor() {
        return this.a.c;
    }

    public int getIndicatorTrackGapSize() {
        return this.a.g;
    }

    public int getShowAnimationBehavior() {
        return this.a.e;
    }

    public int getTrackColor() {
        return this.a.d;
    }

    public int getTrackCornerRadius() {
        return this.a.b;
    }

    public int getTrackThickness() {
        return this.a.a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().B0.a0(this.B0);
        }
        df4 progressDrawable = getProgressDrawable();
        mi0 mi0Var = this.C0;
        if (progressDrawable != null) {
            getProgressDrawable().c(mi0Var);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().c(mi0Var);
        }
        if (c()) {
            if (this.o > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.A0);
        removeCallbacks(this.z0);
        ((dn4) getCurrentDrawable()).d(false, false, false);
        pv6 indeterminateDrawable = getIndeterminateDrawable();
        mi0 mi0Var = this.C0;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().f(mi0Var);
            getIndeterminateDrawable().B0.f0();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().f(mi0Var);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        try {
            qn4 currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.f() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i) : currentDrawingDelegate.f() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.e() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i2) : currentDrawingDelegate.e() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        boolean z = i == 0;
        if (this.c) {
            ((dn4) getCurrentDrawable()).d(c(), false, z);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.c) {
            ((dn4) getCurrentDrawable()).d(c(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(dh dhVar) {
        this.w0 = dhVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().c = dhVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().c = dhVar;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.a.f = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        try {
            if (z == isIndeterminate()) {
                return;
            }
            dn4 dn4Var = (dn4) getCurrentDrawable();
            if (dn4Var != null) {
                dn4Var.d(false, false, false);
            }
            super.setIndeterminate(z);
            dn4 dn4Var2 = (dn4) getCurrentDrawable();
            if (dn4Var2 != null) {
                dn4Var2.d(c(), false, false);
            }
            if ((dn4Var2 instanceof pv6) && c()) {
                ((pv6) dn4Var2).B0.e0();
            }
            this.x0 = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof pv6)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((dn4) drawable).d(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{vx3.p(wlb.colorPrimary, -1, getContext())};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.a.c = iArr;
        getIndeterminateDrawable().B0.S();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i) {
        oi0 oi0Var = this.a;
        if (oi0Var.g != i) {
            oi0Var.g = i;
            oi0Var.a();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        b(i);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof df4)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            df4 df4Var = (df4) drawable;
            df4Var.d(false, false, false);
            super.setProgressDrawable(df4Var);
            df4Var.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.a.e = i;
        invalidate();
    }

    public void setTrackColor(int i) {
        oi0 oi0Var = this.a;
        if (oi0Var.d != i) {
            oi0Var.d = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i) {
        oi0 oi0Var = this.a;
        if (oi0Var.b != i) {
            oi0Var.b = Math.min(i, oi0Var.a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i) {
        oi0 oi0Var = this.a;
        if (oi0Var.a != i) {
            oi0Var.a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i != 0 && i != 4 && i != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.y0 = i;
    }

    @Override // android.widget.ProgressBar
    public pv6 getIndeterminateDrawable() {
        return (pv6) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public df4 getProgressDrawable() {
        return (df4) super.getProgressDrawable();
    }
}
