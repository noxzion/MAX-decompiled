package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ex2 extends lw7 implements Drawable.Callback, hfe {
    public static final int[] W1 = {R.attr.state_enabled};
    public static final ShapeDrawable X1 = new ShapeDrawable(new OvalShape());
    public final ife A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public boolean H1;
    public int I1;
    public int J1;
    public ColorFilter K1;
    public PorterDuffColorFilter L1;
    public ColorStateList M1;
    public ColorStateList N0;
    public PorterDuff.Mode N1;
    public ColorStateList O0;
    public int[] O1;
    public float P0;
    public boolean P1;
    public float Q0;
    public ColorStateList Q1;
    public ColorStateList R0;
    public WeakReference R1;
    public float S0;
    public TextUtils.TruncateAt S1;
    public ColorStateList T0;
    public boolean T1;
    public CharSequence U0;
    public int U1;
    public boolean V0;
    public boolean V1;
    public Drawable W0;
    public ColorStateList X0;
    public float Y0;
    public boolean Z0;
    public boolean a1;
    public Drawable b1;
    public RippleDrawable c1;
    public ColorStateList d1;
    public float e1;
    public SpannableStringBuilder f1;
    public boolean g1;
    public boolean h1;
    public Drawable i1;
    public ColorStateList j1;
    public q69 k1;
    public q69 l1;
    public float m1;
    public float n1;
    public float o1;
    public float p1;
    public float q1;
    public float r1;
    public float s1;
    public float t1;
    public final Context u1;
    public final Paint v1;
    public final Paint.FontMetrics w1;
    public final RectF x1;
    public final PointF y1;
    public final Path z1;

    public ex2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.Q0 = -1.0f;
        this.v1 = new Paint(1);
        this.w1 = new Paint.FontMetrics();
        this.x1 = new RectF();
        this.y1 = new PointF();
        this.z1 = new Path();
        this.J1 = 255;
        this.N1 = PorterDuff.Mode.SRC_IN;
        this.R1 = new WeakReference(null);
        j(context);
        this.u1 = context;
        ife ifeVar = new ife(this);
        this.A1 = ifeVar;
        this.U0 = "";
        ifeVar.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = W1;
        setState(iArr);
        if (!Arrays.equals(this.O1, iArr)) {
            this.O1 = iArr;
            if (W()) {
                z(getState(), iArr);
            }
        }
        this.T1 = true;
        X1.setTint(-1);
    }

    public static void X(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean w(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean x(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(boolean z) {
        if (this.g1 != z) {
            this.g1 = z;
            float fT = t();
            if (!z && this.H1) {
                this.H1 = false;
            }
            float fT2 = t();
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void B(Drawable drawable) {
        if (this.i1 != drawable) {
            float fT = t();
            this.i1 = drawable;
            float fT2 = t();
            X(this.i1);
            r(this.i1);
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void C(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.j1 != colorStateList) {
            this.j1 = colorStateList;
            if (this.h1 && (drawable = this.i1) != null && this.g1) {
                um4.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void D(boolean z) {
        if (this.h1 != z) {
            boolean zU = U();
            this.h1 = z;
            boolean zU2 = U();
            if (zU != zU2) {
                if (zU2) {
                    r(this.i1);
                } else {
                    X(this.i1);
                }
                invalidateSelf();
                y();
            }
        }
    }

    public final void E(float f) {
        if (this.Q0 != f) {
            this.Q0 = f;
            buf bufVarE = this.a.a.e();
            bufVarE.e = new a0(f);
            bufVarE.f = new a0(f);
            bufVarE.g = new a0(f);
            bufVarE.h = new a0(f);
            setShapeAppearanceModel(bufVarE.c());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.W0;
        if (drawable3 != 0) {
            boolean z = drawable3 instanceof quf;
            drawable2 = drawable3;
            if (z) {
                ((ruf) ((quf) drawable3)).getClass();
                drawable2 = null;
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fT = t();
            this.W0 = drawable != null ? drawable.mutate() : null;
            float fT2 = t();
            X(drawable2);
            if (V()) {
                r(this.W0);
            }
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void G(float f) {
        if (this.Y0 != f) {
            float fT = t();
            this.Y0 = f;
            float fT2 = t();
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void H(ColorStateList colorStateList) {
        this.Z0 = true;
        if (this.X0 != colorStateList) {
            this.X0 = colorStateList;
            if (V()) {
                um4.h(this.W0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void I(boolean z) {
        if (this.V0 != z) {
            boolean zV = V();
            this.V0 = z;
            boolean zV2 = V();
            if (zV != zV2) {
                if (zV2) {
                    r(this.W0);
                } else {
                    X(this.W0);
                }
                invalidateSelf();
                y();
            }
        }
    }

    public final void J(ColorStateList colorStateList) {
        if (this.R0 != colorStateList) {
            this.R0 = colorStateList;
            if (this.V1) {
                n(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void K(float f) {
        if (this.S0 != f) {
            this.S0 = f;
            this.v1.setStrokeWidth(f);
            if (this.V1) {
                this.a.k = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.b1;
        if (drawable3 != 0) {
            boolean z = drawable3 instanceof quf;
            drawable2 = drawable3;
            if (z) {
                ((ruf) ((quf) drawable3)).getClass();
                drawable2 = null;
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fU = u();
            this.b1 = drawable != null ? drawable.mutate() : null;
            ColorStateList colorStateListValueOf = this.T0;
            if (colorStateListValueOf == null) {
                colorStateListValueOf = ColorStateList.valueOf(0);
            }
            this.c1 = new RippleDrawable(colorStateListValueOf, this.b1, X1);
            float fU2 = u();
            X(drawable2);
            if (W()) {
                r(this.b1);
            }
            invalidateSelf();
            if (fU != fU2) {
                y();
            }
        }
    }

    public final void M(float f) {
        if (this.s1 != f) {
            this.s1 = f;
            invalidateSelf();
            if (W()) {
                y();
            }
        }
    }

    public final void N(float f) {
        if (this.e1 != f) {
            this.e1 = f;
            invalidateSelf();
            if (W()) {
                y();
            }
        }
    }

    public final void O(float f) {
        if (this.r1 != f) {
            this.r1 = f;
            invalidateSelf();
            if (W()) {
                y();
            }
        }
    }

    public final void P(ColorStateList colorStateList) {
        if (this.d1 != colorStateList) {
            this.d1 = colorStateList;
            if (W()) {
                um4.h(this.b1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void Q(boolean z) {
        if (this.a1 != z) {
            boolean zW = W();
            this.a1 = z;
            boolean zW2 = W();
            if (zW != zW2) {
                if (zW2) {
                    r(this.b1);
                } else {
                    X(this.b1);
                }
                invalidateSelf();
                y();
            }
        }
    }

    public final void R(float f) {
        if (this.o1 != f) {
            float fT = t();
            this.o1 = f;
            float fT2 = t();
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void S(float f) {
        if (this.n1 != f) {
            float fT = t();
            this.n1 = f;
            float fT2 = t();
            invalidateSelf();
            if (fT != fT2) {
                y();
            }
        }
    }

    public final void T(ColorStateList colorStateList) {
        if (this.T0 != colorStateList) {
            this.T0 = colorStateList;
            if (!this.P1) {
                colorStateList = null;
            } else if (colorStateList == null) {
                colorStateList = ColorStateList.valueOf(0);
            }
            this.Q1 = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean U() {
        return this.h1 && this.i1 != null && this.H1;
    }

    public final boolean V() {
        return this.V0 && this.W0 != null;
    }

    public final boolean W() {
        return this.a1 && this.b1 != null;
    }

    @Override // defpackage.lw7, defpackage.hfe
    public final void a() {
        y();
        invalidateSelf();
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        RectF rectF;
        int i2;
        int i3;
        int i4;
        RectF rectF2;
        int iSave;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.J1) == 0) {
            return;
        }
        int iSaveLayerAlpha = i < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
        boolean z = this.V1;
        Paint paint = this.v1;
        RectF rectF3 = this.x1;
        if (!z) {
            paint.setColor(this.B1);
            paint.setStyle(Paint.Style.FILL);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, v(), v(), paint);
        }
        if (!this.V1) {
            paint.setColor(this.C1);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.K1;
            if (colorFilter == null) {
                colorFilter = this.L1;
            }
            paint.setColorFilter(colorFilter);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, v(), v(), paint);
        }
        if (this.V1) {
            super.draw(canvas);
        }
        if (this.S0 > 0.0f && !this.V1) {
            paint.setColor(this.E1);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.V1) {
                ColorFilter colorFilter2 = this.K1;
                if (colorFilter2 == null) {
                    colorFilter2 = this.L1;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f = bounds.left;
            float f2 = this.S0 / 2.0f;
            rectF3.set(f + f2, bounds.top + f2, bounds.right - f2, bounds.bottom - f2);
            float f3 = this.Q0 - (this.S0 / 2.0f);
            canvas.drawRoundRect(rectF3, f3, f3, paint);
        }
        paint.setColor(this.F1);
        paint.setStyle(Paint.Style.FILL);
        rectF3.set(bounds);
        if (this.V1) {
            RectF rectF4 = new RectF(bounds);
            Path path = this.z1;
            kw7 kw7Var = this.a;
            this.G0.d(kw7Var.a, kw7Var.j, rectF4, this.F0, path);
            f(canvas, paint, path, this.a.a, h());
        } else {
            canvas.drawRoundRect(rectF3, v(), v(), paint);
        }
        if (V()) {
            s(bounds, rectF3);
            float f4 = rectF3.left;
            float f5 = rectF3.top;
            canvas.translate(f4, f5);
            this.W0.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.W0.draw(canvas);
            canvas.translate(-f4, -f5);
        }
        if (U()) {
            s(bounds, rectF3);
            float f6 = rectF3.left;
            float f7 = rectF3.top;
            canvas.translate(f6, f7);
            this.i1.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.i1.draw(canvas);
            canvas.translate(-f6, -f7);
        }
        if (!this.T1 || this.U0 == null) {
            rectF = rectF3;
            i2 = iSaveLayerAlpha;
            i3 = 0;
            i4 = 255;
        } else {
            PointF pointF = this.y1;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.U0;
            ife ifeVar = this.A1;
            if (charSequence != null) {
                float fT = t() + this.m1 + this.p1;
                if (vm4.a(this) == 0) {
                    pointF.x = bounds.left + fT;
                } else {
                    pointF.x = bounds.right - fT;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = ifeVar.a;
                Paint.FontMetrics fontMetrics = this.w1;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF3.setEmpty();
            if (this.U0 != null) {
                float fT2 = t() + this.m1 + this.p1;
                float fU = u() + this.t1 + this.q1;
                if (vm4.a(this) == 0) {
                    rectF3.left = bounds.left + fT2;
                    rectF3.right = bounds.right - fU;
                } else {
                    rectF3.left = bounds.left + fU;
                    rectF3.right = bounds.right - fT2;
                }
                rectF3.top = bounds.top;
                rectF3.bottom = bounds.bottom;
            }
            afe afeVar = ifeVar.g;
            TextPaint textPaint2 = ifeVar.a;
            if (afeVar != null) {
                textPaint2.drawableState = getState();
                ifeVar.g.e(this.u1, textPaint2, ifeVar.b);
            }
            textPaint2.setTextAlign(align);
            boolean z2 = Math.round(ifeVar.a(this.U0.toString())) > Math.round(rectF3.width());
            if (z2) {
                iSave = canvas.save();
                canvas.clipRect(rectF3);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.U0;
            if (z2 && this.S1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF3.width(), this.S1);
            }
            CharSequence charSequence2 = charSequenceEllipsize;
            int length = charSequence2.length();
            float f8 = pointF.x;
            float f9 = pointF.y;
            rectF = rectF3;
            i2 = iSaveLayerAlpha;
            i3 = 0;
            i4 = 255;
            canvas.drawText(charSequence2, 0, length, f8, f9, textPaint2);
            if (z2) {
                canvas.restoreToCount(iSave);
            }
        }
        if (W()) {
            rectF.setEmpty();
            if (W()) {
                float f10 = this.t1 + this.s1;
                if (vm4.a(this) == 0) {
                    float f11 = bounds.right - f10;
                    rectF2 = rectF;
                    rectF2.right = f11;
                    rectF2.left = f11 - this.e1;
                } else {
                    rectF2 = rectF;
                    float f12 = bounds.left + f10;
                    rectF2.left = f12;
                    rectF2.right = f12 + this.e1;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f13 = this.e1;
                float f14 = fExactCenterY - (f13 / 2.0f);
                rectF2.top = f14;
                rectF2.bottom = f14 + f13;
            } else {
                rectF2 = rectF;
            }
            float f15 = rectF2.left;
            float f16 = rectF2.top;
            canvas.translate(f15, f16);
            this.b1.setBounds(i3, i3, (int) rectF2.width(), (int) rectF2.height());
            this.c1.setBounds(this.b1.getBounds());
            this.c1.jumpToCurrentState();
            this.c1.draw(canvas);
            canvas.translate(-f15, -f16);
        }
        if (this.J1 < i4) {
            canvas.restoreToCount(i2);
        }
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.J1;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.K1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.P0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(u() + this.A1.a(this.U0.toString()) + t() + this.m1 + this.p1 + this.q1 + this.t1), this.U1);
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        if (this.V1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.P0, this.Q0);
        } else {
            outline.setRoundRect(bounds, this.Q0);
        }
        outline.setAlpha(this.J1 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        afe afeVar;
        ColorStateList colorStateList;
        return w(this.N0) || w(this.O0) || w(this.R0) || (this.P1 && w(this.Q1)) || (!((afeVar = this.A1.g) == null || (colorStateList = afeVar.j) == null || !colorStateList.isStateful()) || ((this.h1 && this.i1 != null && this.g1) || x(this.W0) || x(this.i1) || w(this.M1)));
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (V()) {
            zOnLayoutDirectionChanged |= vm4.b(this.W0, i);
        }
        if (U()) {
            zOnLayoutDirectionChanged |= vm4.b(this.i1, i);
        }
        if (W()) {
            zOnLayoutDirectionChanged |= vm4.b(this.b1, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (V()) {
            zOnLevelChange |= this.W0.setLevel(i);
        }
        if (U()) {
            zOnLevelChange |= this.i1.setLevel(i);
        }
        if (W()) {
            zOnLevelChange |= this.b1.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable, defpackage.hfe
    public final boolean onStateChange(int[] iArr) {
        if (this.V1) {
            super.onStateChange(iArr);
        }
        return z(iArr, this.O1);
    }

    public final void r(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        vm4.b(drawable, vm4.a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.b1) {
            if (drawable.isStateful()) {
                drawable.setState(this.O1);
            }
            um4.h(drawable, this.d1);
            return;
        }
        Drawable drawable2 = this.W0;
        if (drawable == drawable2 && this.Z0) {
            um4.h(drawable2, this.X0);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void s(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (V() || U()) {
            float f = this.m1 + this.n1;
            Drawable drawable = this.H1 ? this.i1 : this.W0;
            float intrinsicWidth = this.Y0;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (vm4.a(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + intrinsicWidth;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - intrinsicWidth;
            }
            Drawable drawable2 = this.H1 ? this.i1 : this.W0;
            float fCeil = this.Y0;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(gwf.m(this.u1, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.J1 != i) {
            this.J1 = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.K1 != colorFilter) {
            this.K1 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.M1 != colorStateList) {
            this.M1 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.lw7, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.N1 != mode) {
            this.N1 = mode;
            ColorStateList colorStateList = this.M1;
            this.L1 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (V()) {
            visible |= this.W0.setVisible(z, z2);
        }
        if (U()) {
            visible |= this.i1.setVisible(z, z2);
        }
        if (W()) {
            visible |= this.b1.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final float t() {
        if (!V() && !U()) {
            return 0.0f;
        }
        float f = this.n1;
        Drawable drawable = this.H1 ? this.i1 : this.W0;
        float intrinsicWidth = this.Y0;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.o1;
    }

    public final float u() {
        if (W()) {
            return this.r1 + this.e1 + this.s1;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final float v() {
        return this.V1 ? this.a.a.e.a(h()) : this.Q0;
    }

    public final void y() {
        dx2 dx2Var = (dx2) this.R1.get();
        if (dx2Var != null) {
            Chip chip = (Chip) dx2Var;
            chip.d(chip.I0);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    public final boolean z(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.N0;
        int iD = d(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.B1) : 0);
        boolean state = true;
        if (this.B1 != iD) {
            this.B1 = iD;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.O0;
        int iD2 = d(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.C1) : 0);
        if (this.C1 != iD2) {
            this.C1 = iD2;
            zOnStateChange = true;
        }
        int iF = j33.f(iD2, iD);
        if ((this.D1 != iF) | (this.a.c == null)) {
            this.D1 = iF;
            l(ColorStateList.valueOf(iF));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.R0;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.E1) : 0;
        if (this.E1 != colorForState) {
            this.E1 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.Q1 == null || !lp.O(iArr)) ? 0 : this.Q1.getColorForState(iArr, this.F1);
        if (this.F1 != colorForState2) {
            this.F1 = colorForState2;
            if (this.P1) {
                zOnStateChange = true;
            }
        }
        afe afeVar = this.A1.g;
        int colorForState3 = (afeVar == null || (colorStateList = afeVar.j) == null) ? 0 : colorStateList.getColorForState(iArr, this.G1);
        if (this.G1 != colorForState3) {
            this.G1 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z = false;
        } else {
            int length = state2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (state2[i] != 16842912) {
                    i++;
                } else if (this.g1) {
                    z = true;
                }
            }
            z = false;
        }
        if (this.H1 == z || this.i1 == null) {
            z2 = false;
        } else {
            float fT = t();
            this.H1 = z;
            if (fT != t()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                z2 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.M1;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.I1) : 0;
        if (this.I1 != colorForState4) {
            this.I1 = colorForState4;
            ColorStateList colorStateList6 = this.M1;
            PorterDuff.Mode mode = this.N1;
            this.L1 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (x(this.W0)) {
            state |= this.W0.setState(iArr);
        }
        if (x(this.i1)) {
            state |= this.i1.setState(iArr);
        }
        if (x(this.b1)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.b1.setState(iArr3);
        }
        if (x(this.c1)) {
            state |= this.c1.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            y();
        }
        return state;
    }
}
