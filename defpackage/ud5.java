package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes2.dex */
public final class ud5 extends View {
    public dr0 a;
    public int b;
    public final yd5 c;
    public final t97 o;
    public short w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public ud5(Context context) {
        super(context, null);
        s59 s59Var = km4.y0;
        final int i = 1;
        this.a = s59Var.r(this).a().a(true);
        this.b = s59Var.r(this).a().a(true).c.f;
        yd5 yd5Var = new yd5(context);
        yd5Var.setCallback(this);
        this.c = yd5Var;
        final int i2 = 0;
        this.o = ez3.O(3, new s16(this) { // from class: td5
            public final /* synthetic */ ud5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        int i3 = phc.u0;
                        ud5 ud5Var = this.b;
                        Drawable drawableB = gq3.b(ud5Var.getContext(), i3);
                        drawableB.setCallback(ud5Var);
                        return drawableB;
                    case 1:
                        int i4 = phc.m0;
                        ud5 ud5Var2 = this.b;
                        Drawable drawableB2 = gq3.b(ud5Var2.getContext(), i4);
                        drawableB2.setCallback(ud5Var2);
                        return drawableB2;
                    default:
                        d00 d00Var = new d00();
                        ud5 ud5Var3 = this.b;
                        d00Var.a = (Drawable) ud5Var3.x0.getValue();
                        d00Var.invalidateSelf();
                        d00Var.b(ud5Var3.b);
                        d00Var.e = true;
                        d00Var.invalidateSelf();
                        d00Var.c = a24.X(36 * dh4.c().getDisplayMetrics().density);
                        d00Var.b = true;
                        d00Var.invalidateSelf();
                        d00Var.setCallback(ud5Var3);
                        return d00Var;
                }
            }
        });
        this.w0 = (short) 0;
        this.x0 = ez3.O(3, new s16(this) { // from class: td5
            public final /* synthetic */ ud5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        int i3 = phc.u0;
                        ud5 ud5Var = this.b;
                        Drawable drawableB = gq3.b(ud5Var.getContext(), i3);
                        drawableB.setCallback(ud5Var);
                        return drawableB;
                    case 1:
                        int i4 = phc.m0;
                        ud5 ud5Var2 = this.b;
                        Drawable drawableB2 = gq3.b(ud5Var2.getContext(), i4);
                        drawableB2.setCallback(ud5Var2);
                        return drawableB2;
                    default:
                        d00 d00Var = new d00();
                        ud5 ud5Var3 = this.b;
                        d00Var.a = (Drawable) ud5Var3.x0.getValue();
                        d00Var.invalidateSelf();
                        d00Var.b(ud5Var3.b);
                        d00Var.e = true;
                        d00Var.invalidateSelf();
                        d00Var.c = a24.X(36 * dh4.c().getDisplayMetrics().density);
                        d00Var.b = true;
                        d00Var.invalidateSelf();
                        d00Var.setCallback(ud5Var3);
                        return d00Var;
                }
            }
        });
        final int i3 = 2;
        this.y0 = ez3.O(3, new s16(this) { // from class: td5
            public final /* synthetic */ ud5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        int i32 = phc.u0;
                        ud5 ud5Var = this.b;
                        Drawable drawableB = gq3.b(ud5Var.getContext(), i32);
                        drawableB.setCallback(ud5Var);
                        return drawableB;
                    case 1:
                        int i4 = phc.m0;
                        ud5 ud5Var2 = this.b;
                        Drawable drawableB2 = gq3.b(ud5Var2.getContext(), i4);
                        drawableB2.setCallback(ud5Var2);
                        return drawableB2;
                    default:
                        d00 d00Var = new d00();
                        ud5 ud5Var3 = this.b;
                        d00Var.a = (Drawable) ud5Var3.x0.getValue();
                        d00Var.invalidateSelf();
                        d00Var.b(ud5Var3.b);
                        d00Var.e = true;
                        d00Var.invalidateSelf();
                        d00Var.c = a24.X(36 * dh4.c().getDisplayMetrics().density);
                        d00Var.b = true;
                        d00Var.invalidateSelf();
                        d00Var.setCallback(ud5Var3);
                        return d00Var;
                }
            }
        });
        this.z0 = ez3.O(3, new zu4(context, 7, this));
        b(this.a);
    }

    public final void a(Canvas canvas) {
        int width = canvas.getWidth();
        yd5 yd5Var = this.c;
        int iSave = canvas.save();
        canvas.translate((width - yd5Var.getBounds().width()) * 0.5f, (canvas.getHeight() - yd5Var.getBounds().height()) * 0.5f);
        try {
            yd5Var.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final void b(dr0 dr0Var) {
        this.a = dr0Var;
        this.b = dr0Var.c.f;
        t97 t97Var = this.o;
        if (t97Var.a()) {
            ((Drawable) t97Var.getValue()).setTint(this.b);
        }
        t97 t97Var2 = this.x0;
        if (t97Var2.a()) {
            ((Drawable) t97Var2.getValue()).setTint(this.b);
        }
        s59 s59Var = km4.y0;
        this.c.a(s59Var.r(this).a().o().a.b.d, s59Var.r(this).a().o().a.b.t, s59Var.r(this).a().o().a.b.u);
        t97 t97Var3 = this.z0;
        if (t97Var3.a()) {
            ((zd5) t97Var3.getValue()).onThemeChanged(s59Var.r(this));
        }
        t97 t97Var4 = this.y0;
        if (t97Var4.a()) {
            ((d00) t97Var4.getValue()).b(this.b);
        }
    }

    public final void c(float f) {
        short s = this.w0;
        this.w0 = (short) 1;
        boolean z = !(s == 1);
        ((d00) this.y0.getValue()).setLevel((int) (f * 100));
        if (z) {
            ((Drawable) this.x0.getValue()).setTint(this.b);
            b(this.a);
            requestLayout();
            invalidate();
        }
    }

    public final void d() {
        short s = this.w0;
        this.w0 = (short) 0;
        boolean z = !(s == 0);
        ((Drawable) this.o.getValue()).invalidateSelf();
        if (z) {
            b(this.a);
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave;
        short s = this.w0;
        if (s == 0) {
            a(canvas);
            int width = getWidth();
            t97 t97Var = this.o;
            float f = dh4.c().getDisplayMetrics().density * 12.0f;
            iSave = canvas.save();
            canvas.translate((width - ((Drawable) t97Var.getValue()).getBounds().width()) * 0.5f, f);
            try {
                ((Drawable) t97Var.getValue()).draw(canvas);
                return;
            } finally {
            }
        }
        if (s != 1) {
            if (s == 2) {
                ((zd5) this.z0.getValue()).draw(canvas);
                return;
            }
            return;
        }
        a(canvas);
        float f2 = dh4.c().getDisplayMetrics().density * 10.0f;
        float f3 = dh4.c().getDisplayMetrics().density * 12.0f;
        iSave = canvas.save();
        canvas.translate(f2, f3);
        try {
            ((d00) this.y0.getValue()).draw(canvas);
        } finally {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iX = a24.X(40 * dh4.c().getDisplayMetrics().density);
        this.c.setBounds(0, 0, a24.X(28 * dh4.c().getDisplayMetrics().density), a24.X(36 * dh4.c().getDisplayMetrics().density));
        t97 t97Var = this.o;
        if (t97Var.a()) {
            float f = 20;
            ((Drawable) t97Var.getValue()).setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        }
        t97 t97Var2 = this.x0;
        if (t97Var2.a()) {
            float f2 = 12;
            ((Drawable) t97Var2.getValue()).setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        }
        t97 t97Var3 = this.y0;
        if (t97Var3.a()) {
            float f3 = 20;
            ((d00) t97Var3.getValue()).setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        }
        t97 t97Var4 = this.z0;
        if (t97Var4.a()) {
            ((zd5) t97Var4.getValue()).setBounds(0, 0, iX, iX);
        }
        setMeasuredDimension(iX, iX);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(null);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        boolean zVerifyDrawable = super.verifyDrawable(drawable);
        t97 t97Var = this.y0;
        boolean z = true;
        if (t97Var.a()) {
            zVerifyDrawable = zVerifyDrawable || drawable == t97Var.getValue();
        }
        t97 t97Var2 = this.z0;
        if (t97Var2.a()) {
            if (zVerifyDrawable) {
                zVerifyDrawable = true;
            } else {
                zd5 zd5Var = (zd5) t97Var2.getValue();
                if (zd5Var == drawable) {
                    zd5Var.getClass();
                } else if (zd5Var.b != drawable) {
                    zVerifyDrawable = false;
                }
                zVerifyDrawable = true;
            }
        }
        t97 t97Var3 = this.o;
        if (t97Var3.a()) {
            zVerifyDrawable = zVerifyDrawable || drawable == t97Var3.getValue();
        }
        t97 t97Var4 = this.x0;
        if (!t97Var4.a()) {
            return zVerifyDrawable;
        }
        if (!zVerifyDrawable && drawable != t97Var4.getValue()) {
            z = false;
        }
        return z;
    }
}
