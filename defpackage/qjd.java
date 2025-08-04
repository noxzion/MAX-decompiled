package defpackage;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class qjd {
    public final PointF a = new PointF();
    public final RectF b = new RectF();
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public int p;
    public final qb9 q;
    public final RectF r;
    public float s;

    public qjd() {
        qb9 qb9Var = new qb9();
        qb9Var.a = new float[16];
        this.q = qb9Var;
        this.r = new RectF();
    }

    public final float a(float f) {
        int i = this.p;
        RectF rectF = this.r;
        if (i <= 1) {
            return rectF.left;
        }
        qb9 qb9Var = this.q;
        int i2 = 0;
        float fA = (qb9Var.a(1) - qb9Var.a(0)) / 2.0f;
        int i3 = qb9Var.b - 1;
        float f2 = rectF.left;
        while (i2 <= i3) {
            int i4 = (i2 + i3) / 2;
            float fA2 = qb9Var.a(i4);
            float f3 = fA2 - f;
            if (Math.abs(f3) <= fA) {
                return fA2;
            }
            if (Math.abs(f3) < Math.abs(f2 - f)) {
                f2 = fA2;
            }
            if (fA2 < f) {
                i2 = i4 + 1;
            } else {
                i3 = i4 - 1;
            }
        }
        return f2;
    }

    public final void b(int i) {
        this.p = i;
        RectF rectF = this.r;
        float fX = a24.X(rectF.width());
        int i2 = this.p - 1;
        if (i2 < 1) {
            i2 = 1;
        }
        float f = fX / i2;
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        float f2 = (((this.d - r3) - this.h) / 2.0f) + this.f;
        float f3 = iX / 2.0f;
        this.n = f2 - f3;
        this.o = f2 + f3;
        float f4 = rectF.left;
        int i3 = this.p;
        qb9 qb9Var = this.q;
        float[] fArr = qb9Var.a;
        if (fArr.length < i3) {
            qb9Var.a = Arrays.copyOf(fArr, Math.max(i3, (fArr.length * 3) / 2));
        }
        int i4 = this.p;
        for (int i5 = 0; i5 < i4; i5++) {
            float f5 = (i5 * f) + f4;
            int i6 = qb9Var.b;
            if (i6 <= i5) {
                int i7 = i6 + 1;
                float[] fArr2 = qb9Var.a;
                if (fArr2.length < i7) {
                    qb9Var.a = Arrays.copyOf(fArr2, Math.max(i7, (fArr2.length * 3) / 2));
                }
                float[] fArr3 = qb9Var.a;
                int i8 = qb9Var.b;
                fArr3[i8] = f5;
                qb9Var.b = i8 + 1;
            } else {
                if (i5 < 0 || i5 >= i6) {
                    StringBuilder sbM = me4.m(i5, "set index ", " must be between 0 .. ");
                    sbM.append(qb9Var.b - 1);
                    throw new IndexOutOfBoundsException(sbM.toString());
                }
                float[] fArr4 = qb9Var.a;
                float f6 = fArr4[i5];
                fArr4[i5] = f5;
            }
        }
    }

    public final void c(float f) {
        RectF rectF = this.r;
        this.s = gwf.i(f, rectF.left, rectF.right);
    }

    public final void d() {
        RectF rectF = this.r;
        float f = (((this.d - r1) - this.h) / 2.0f) + this.f;
        rectF.top = f;
        rectF.bottom = f;
        float fG = gwf.g(this.e + this.i, 0.0f);
        rectF.left = fG;
        float fG2 = gwf.g((this.c - this.g) - this.k, fG);
        rectF.right = fG2;
        this.s = gwf.i(this.s, rectF.left, fG2);
    }
}
