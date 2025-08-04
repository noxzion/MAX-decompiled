package defpackage;

import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;

/* loaded from: classes.dex */
public final class df4 extends dn4 {
    public static final cf4 F0 = new cf4();
    public final qn4 A0;
    public final gnd B0;
    public final fnd C0;
    public final pn4 D0;
    public boolean E0;

    public df4(Context context, oi0 oi0Var, qn4 qn4Var) {
        super(context, oi0Var);
        this.E0 = false;
        this.A0 = qn4Var;
        this.D0 = new pn4();
        gnd gndVar = new gnd();
        this.B0 = gndVar;
        gndVar.a(1.0f);
        gndVar.b(50.0f);
        fnd fndVar = new fnd(this, F0);
        this.C0 = fndVar;
        fndVar.m = gndVar;
        if (this.w0 != 1.0f) {
            this.w0 = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            qn4 qn4Var = this.A0;
            Rect bounds = getBounds();
            float fB = b();
            ValueAnimator valueAnimator = this.o;
            boolean z = valueAnimator != null && valueAnimator.isRunning();
            ValueAnimator valueAnimator2 = this.X;
            boolean z2 = valueAnimator2 != null && valueAnimator2.isRunning();
            qn4Var.a.a();
            qn4Var.a(canvas, bounds, fB, z, z2);
            Paint paint = this.x0;
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            oi0 oi0Var = this.b;
            int i = oi0Var.c[0];
            pn4 pn4Var = this.D0;
            pn4Var.c = i;
            int i2 = oi0Var.g;
            if (i2 > 0) {
                if (!(this.A0 instanceof wc7)) {
                    i2 = (int) ((xy6.i(pn4Var.b, 0.0f, 0.01f) * i2) / 0.01f);
                }
                this.A0.d(canvas, paint, pn4Var.b, 1.0f, oi0Var.d, this.y0, i2);
            } else {
                this.A0.d(canvas, paint, 0.0f, 1.0f, oi0Var.d, this.y0, 0);
            }
            this.A0.c(canvas, paint, pn4Var, this.y0);
            this.A0.b(canvas, paint, oi0Var.c[0], this.y0);
            canvas.restore();
        }
    }

    @Override // defpackage.dn4
    public final boolean e(boolean z, boolean z2, boolean z3) {
        boolean zE = super.e(z, z2, z3);
        dh dhVar = this.c;
        ContentResolver contentResolver = this.a.getContentResolver();
        dhVar.getClass();
        float f = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f == 0.0f) {
            this.E0 = true;
        } else {
            this.E0 = false;
            this.B0.b(50.0f / f);
        }
        return zE;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.A0.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.A0.f();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.C0.f();
        this.D0.b = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean z = this.E0;
        pn4 pn4Var = this.D0;
        fnd fndVar = this.C0;
        if (z) {
            fndVar.f();
            pn4Var.b = i / 10000.0f;
            invalidateSelf();
        } else {
            fndVar.b = pn4Var.b * 10000.0f;
            fndVar.c = true;
            fndVar.a(i);
        }
        return true;
    }
}
