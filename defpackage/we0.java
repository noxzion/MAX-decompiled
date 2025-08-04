package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* loaded from: classes.dex */
public final class we0 extends Drawable implements hfe {
    public static final int C0 = kvb.Widget_MaterialComponents_Badge;
    public static final int D0 = wlb.badgeStyle;
    public WeakReference A0;
    public WeakReference B0;
    public final ye0 X;
    public float Y;
    public float Z;
    public final WeakReference a;
    public final lw7 b;
    public final ife c;
    public final Rect o;
    public final int w0;
    public float x0;
    public float y0;
    public float z0;

    public we0(int i, int i2, Context context) {
        afe afeVar;
        WeakReference weakReference = new WeakReference(context);
        this.a = weakReference;
        she.c(context, she.b, "Theme.MaterialComponents");
        this.o = new Rect();
        ife ifeVar = new ife(this);
        this.c = ifeVar;
        TextPaint textPaint = ifeVar.a;
        textPaint.setTextAlign(Paint.Align.CENTER);
        ye0 ye0Var = new ye0(i, i2, context);
        this.X = ye0Var;
        boolean zE = e();
        xe0 xe0Var = ye0Var.b;
        lw7 lw7Var = new lw7(ead.a(context, zE ? xe0Var.Z.intValue() : xe0Var.X.intValue(), e() ? xe0Var.w0.intValue() : xe0Var.Y.intValue(), new a0(0)).c());
        this.b = lw7Var;
        g();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && ifeVar.g != (afeVar = new afe(context2, xe0Var.o.intValue()))) {
            ifeVar.c(afeVar, context2);
            textPaint.setColor(xe0Var.c.intValue());
            invalidateSelf();
            i();
            invalidateSelf();
        }
        int i3 = xe0Var.A0;
        if (i3 != -2) {
            this.w0 = ((int) Math.pow(10.0d, i3 - 1.0d)) - 1;
        } else {
            this.w0 = xe0Var.B0;
        }
        ifeVar.e = true;
        i();
        invalidateSelf();
        ifeVar.e = true;
        g();
        i();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(xe0Var.b.intValue());
        if (lw7Var.a.c != colorStateListValueOf) {
            lw7Var.l(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(xe0Var.c.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.A0;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.A0.get();
            WeakReference weakReference3 = this.B0;
            h(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        i();
        setVisible(xe0Var.I0.booleanValue(), false);
    }

    @Override // defpackage.hfe
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        ye0 ye0Var = this.X;
        xe0 xe0Var = ye0Var.b;
        String str = xe0Var.y0;
        boolean z = str != null;
        WeakReference weakReference = this.a;
        if (z) {
            int i = xe0Var.A0;
            if (i == -2 || str == null || str.length() <= i) {
                return str;
            }
            Context context = (Context) weakReference.get();
            if (context == null) {
                return "";
            }
            return String.format(context.getString(wsb.m3_exceed_max_badge_text_suffix), str.substring(0, i - 1), "…");
        }
        if (!f()) {
            return null;
        }
        int i2 = this.w0;
        xe0 xe0Var2 = ye0Var.b;
        if (i2 == -2 || d() <= this.w0) {
            return NumberFormat.getInstance(xe0Var2.C0).format(d());
        }
        Context context2 = (Context) weakReference.get();
        return context2 == null ? "" : String.format(xe0Var2.C0, context2.getString(wsb.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.w0), "+");
    }

    public final FrameLayout c() {
        WeakReference weakReference = this.B0;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public final int d() {
        int i = this.X.b.z0;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strB;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.b.draw(canvas);
        if (!e() || (strB = b()) == null) {
            return;
        }
        Rect rect = new Rect();
        ife ifeVar = this.c;
        ifeVar.a.getTextBounds(strB, 0, strB.length(), rect);
        float fExactCenterY = this.Z - rect.exactCenterY();
        canvas.drawText(strB, this.Y, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), ifeVar.a);
    }

    public final boolean e() {
        return this.X.b.y0 != null || f();
    }

    public final boolean f() {
        xe0 xe0Var = this.X.b;
        return xe0Var.y0 == null && xe0Var.z0 != -1;
    }

    public final void g() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        boolean zE = e();
        ye0 ye0Var = this.X;
        this.b.setShapeAppearanceModel(ead.a(context, zE ? ye0Var.b.Z.intValue() : ye0Var.b.X.intValue(), e() ? ye0Var.b.w0.intValue() : ye0Var.b.Y.intValue(), new a0(0)).c());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.X.b.x0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.o.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.o.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(View view, FrameLayout frameLayout) {
        this.A0 = new WeakReference(view);
        this.B0 = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        i();
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() {
        /*
            Method dump skipped, instructions count: 727
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we0.i():void");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, defpackage.hfe
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        ye0 ye0Var = this.X;
        ye0Var.a.x0 = i;
        ye0Var.b.x0 = i;
        this.c.a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
