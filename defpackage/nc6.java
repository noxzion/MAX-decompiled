package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class nc6 extends View {
    public static final /* synthetic */ int o = 0;
    public final Paint a;
    public final lc6 b;
    public mc6 c;

    public nc6(Context context) {
        super(context, null, 0);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = jk9.i();
        paint.setStyle(Paint.Style.FILL);
        this.b = getDrawConfiguration();
    }

    public static void a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("Pages number is negative".toString());
        }
        if (i2 >= i) {
            throw new IllegalArgumentException("Selected page index is equal or bigger than pages number".toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("Selected page index is negative".toString());
        }
    }

    private final int getBigDotsNumber() {
        return Math.min(1, this.c.a);
    }

    private static final mc6 getDefaultPageState() {
        return jk9.i();
    }

    private final float getDotsAnimationShift() {
        int iT = hr1.t(this.c.f);
        if (iT == 0 || iT == 1) {
            return 0.0f;
        }
        lc6 lc6Var = this.b;
        if (iT == 2) {
            return (-this.c.c) * lc6Var.d;
        }
        if (iT == 3) {
            return (1.0f - this.c.c) * lc6Var.d;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final lc6 getDrawConfiguration() {
        return new lc6(dh4.c().getDisplayMetrics().density * 3.0f, dh4.c().getDisplayMetrics().density * 2.0f, dh4.c().getDisplayMetrics().density * 1.0f, a24.X(12 * dh4.c().getDisplayMetrics().density));
    }

    private final float getSelectedBigDotAnimationShift() {
        int iT = hr1.t(this.c.f);
        if (iT == 0) {
            return 0.0f;
        }
        if (iT == 1) {
            return this.c.c * this.b.d;
        }
        if (iT == 2 || iT == 3) {
            return 0.0f;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void b(int i, int i2) {
        if (i == 0) {
            this.c = jk9.i();
            invalidate();
            return;
        }
        a(i, i2);
        mc6 mc6Var = this.c;
        if (i == mc6Var.a) {
            c(i2, 0.0f);
            return;
        }
        mc6Var.a = i;
        mc6Var.b = i2;
        mc6Var.c = 0.0f;
        if (mc6Var.d >= i) {
            mc6Var.d = Math.min(i - 1, 0);
        } else if (i <= 1) {
            mc6Var.d = i2;
        }
        mc6 mc6Var2 = this.c;
        mc6Var2.f = 1;
        mc6Var2.e = false;
        invalidate();
    }

    public final void c(int i, float f) {
        mc6 mc6Var = this.c;
        int i2 = mc6Var.b;
        mc6Var.b = i;
        int i3 = i - i2;
        int i4 = mc6Var.d;
        int i5 = i4 + i3;
        int i6 = 1;
        if (mc6Var.e && i3 == 1) {
            mc6Var.e = false;
            i3 = 0;
            i5 = 0;
        }
        if (i3 != 0) {
            mc6Var.e = i5 < 0;
        }
        mc6Var.d = gwf.j(i5, 0, 0);
        mc6 mc6Var2 = this.c;
        int i7 = mc6Var2.f;
        int i8 = mc6Var2.b;
        int i9 = mc6Var2.d;
        if (f != 0.0f) {
            if (i7 == 1 || i8 != i2) {
                i6 = 2;
                if (i8 < i2) {
                    if (i4 == 0 && i9 == 0) {
                        i6 = 4;
                    }
                } else if (i9 == 0) {
                    i6 = 3;
                }
            } else {
                i6 = i7;
            }
        }
        mc6Var2.f = i6;
        mc6Var2.c = f;
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDraw(android.graphics.Canvas r21) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc6.onDraw(android.graphics.Canvas):void");
    }

    public final void setSelectedPageIndex(int i) {
        a(this.c.a, i);
        c(i, 0.0f);
    }
}
