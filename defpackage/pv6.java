package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class pv6 extends dn4 {
    public final qn4 A0;
    public ibe B0;
    public Drawable C0;

    public pv6(Context context, oi0 oi0Var, qn4 qn4Var, ibe ibeVar) {
        super(context, oi0Var);
        this.A0 = qn4Var;
        this.B0 = ibeVar;
        ibeVar.b = this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            boolean z = this.c != null && Settings.Global.getFloat(this.a.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f;
            oi0 oi0Var = this.b;
            if (z && (drawable = this.C0) != null) {
                drawable.setBounds(getBounds());
                um4.g(this.C0, oi0Var.c[0]);
                this.C0.draw(canvas);
                return;
            }
            canvas.save();
            qn4 qn4Var = this.A0;
            Rect bounds = getBounds();
            float fB = b();
            ValueAnimator valueAnimator = this.o;
            boolean z2 = valueAnimator != null && valueAnimator.isRunning();
            ValueAnimator valueAnimator2 = this.X;
            boolean z3 = valueAnimator2 != null && valueAnimator2.isRunning();
            qn4Var.a.a();
            qn4Var.a(canvas, bounds, fB, z2, z3);
            int i = oi0Var.g;
            int i2 = this.y0;
            Paint paint = this.x0;
            if (i == 0) {
                this.A0.d(canvas, paint, 0.0f, 1.0f, oi0Var.d, i2, 0);
            } else {
                pn4 pn4Var = (pn4) ((ArrayList) this.B0.c).get(0);
                pn4 pn4Var2 = (pn4) rf0.e((ArrayList) this.B0.c, 1);
                qn4 qn4Var2 = this.A0;
                if (qn4Var2 instanceof wc7) {
                    qn4Var2.d(canvas, paint, 0.0f, pn4Var.a, oi0Var.d, i2, i);
                    this.A0.d(canvas, paint, pn4Var2.b, 1.0f, oi0Var.d, i2, i);
                } else {
                    i2 = 0;
                    qn4Var2.d(canvas, paint, pn4Var2.b, pn4Var.a + 1.0f, oi0Var.d, 0, i);
                }
            }
            for (int i3 = 0; i3 < ((ArrayList) this.B0.c).size(); i3++) {
                pn4 pn4Var3 = (pn4) ((ArrayList) this.B0.c).get(i3);
                this.A0.c(canvas, paint, pn4Var3, this.y0);
                if (i3 > 0 && i > 0) {
                    this.A0.d(canvas, paint, ((pn4) ((ArrayList) this.B0.c).get(i3 - 1)).b, pn4Var3.a, oi0Var.d, i2, i);
                }
            }
            canvas.restore();
        }
    }

    @Override // defpackage.dn4
    public final boolean e(boolean z, boolean z2, boolean z3) {
        Drawable drawable;
        boolean zE = super.e(z, z2, z3);
        if (this.c != null && Settings.Global.getFloat(this.a.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (drawable = this.C0) != null) {
            return drawable.setVisible(z, z2);
        }
        if (!isRunning()) {
            this.B0.x();
        }
        if (z && z3) {
            this.B0.e0();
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
}
