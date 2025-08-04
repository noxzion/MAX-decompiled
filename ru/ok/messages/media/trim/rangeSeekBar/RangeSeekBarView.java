package ru.ok.messages.media.trim.rangeSeekBar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.LongSparseArray;
import android.view.View;
import defpackage.al7;
import defpackage.c97;
import defpackage.cnc;
import defpackage.de;
import defpackage.de9;
import defpackage.fja;
import defpackage.jf9;
import defpackage.kjb;
import defpackage.lpa;
import defpackage.n1g;
import defpackage.n73;
import defpackage.nu9;
import defpackage.qx9;
import defpackage.r7e;
import defpackage.sq1;
import defpackage.ss8;
import defpackage.tic;
import defpackage.wce;
import defpackage.wo0;
import defpackage.yza;
import defpackage.z3d;
import defpackage.zg4;
import java.util.Set;
import ru.ok.messages.media.trim.FrgTrimVideo;

/* loaded from: classes2.dex */
public class RangeSeekBarView extends View implements kjb {
    public static int U0 = 0;
    public static float V0 = 1.0f;
    public static float W0 = 1.0f;
    public wo0 A0;
    public wo0 B0;
    public boolean C0;
    public float D0;
    public float E0;
    public float F0;
    public float G0;
    public float H0;
    public long I0;
    public boolean J0;
    public final LongSparseArray K0;
    public Rect L0;
    public FrgTrimVideo M0;
    public c97 N0;
    public final Paint O0;
    public int P0;
    public float Q0;
    public long R0;
    public final zg4 S0;
    public final boolean T0;
    public final int a;
    public final int b;
    public final int c;
    public qx9 o;
    public final int w0;
    public final Paint x0;
    public int y0;
    public yza z0;

    public RangeSeekBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.K0 = new LongSparseArray();
        getContext();
        zg4 zg4VarB = zg4.b();
        this.S0 = zg4VarB;
        int i = zg4VarB.h;
        this.a = i;
        int i2 = zg4VarB.e;
        this.b = i2;
        this.c = i + i2;
        Paint paint = new Paint();
        this.x0 = paint;
        Context context2 = getContext();
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(context2);
        paint.setColor(n1g.c0(wceVarE.m, 0.8f));
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(wceVarE.m);
        paint2.setStrokeWidth(1.0f);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        this.w0 = zg4VarB.z;
        setLayerType(1, null);
        this.T0 = getContext().getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public final void a() {
        int i = this.y0;
        if (i == 0) {
            if (this.A0.b() > this.B0.b()) {
                this.A0.e(this.B0.b());
            } else if (this.A0.b() < 0.0f) {
                this.A0.e(0.0f);
            }
            if (this.B0.b() - this.A0.b() > this.E0) {
                this.A0.e(this.B0.b() - this.E0);
            } else if (this.B0.b() - this.A0.b() < this.D0) {
                this.A0.e(this.B0.b() - this.D0);
            }
        } else if (i == 1) {
            if (this.B0.b() < this.A0.b()) {
                this.B0.e(this.A0.b());
            } else {
                float fB = this.B0.b();
                float f = V0;
                if (fB > f) {
                    this.B0.e(f);
                }
            }
            if (this.B0.b() - this.A0.b() > this.E0) {
                this.B0.e(this.A0.b() + this.E0);
            } else if (this.B0.b() - this.A0.b() < this.D0) {
                this.B0.e(this.A0.b() + this.D0);
            }
        }
        if (this.z0.a() < this.A0.b()) {
            this.z0.c(this.A0.b());
            this.C0 = true;
        } else if (this.z0.a() > this.B0.b()) {
            this.z0.c(this.B0.b());
            this.C0 = true;
        }
        getContext();
        float fA = zg4.a(48.0f);
        float f2 = this.B0.j.left - (this.S0.j * 2);
        wo0 wo0Var = this.A0;
        RectF rectF = wo0Var.j;
        float f3 = rectF.right;
        if (fA > f2 - f3) {
            wo0Var.d();
            this.B0.d();
            return;
        }
        RectF rectF2 = wo0Var.k;
        float f4 = rectF.left;
        float f5 = wo0Var.d;
        rectF2.set(f4 - f5, rectF.top, f3 + f5, rectF.bottom);
        wo0 wo0Var2 = this.B0;
        RectF rectF3 = wo0Var2.k;
        RectF rectF4 = wo0Var2.j;
        float f6 = rectF4.left;
        float f7 = wo0Var2.d;
        rectF3.set(f6 - f7, rectF4.top, rectF4.right + f7, rectF4.bottom);
    }

    public final float b(float f) {
        return (((f - 0.0f) / W0) * U0) + this.S0.j + this.a;
    }

    public final float c(float f) {
        return ((((f - this.S0.j) - this.a) * W0) / U0) + 0.0f;
    }

    public final int d(long j) {
        long j2 = this.I0;
        return ((int) (((j - (0.0f * j2)) / (W0 * j2)) * U0)) + this.S0.j + this.a;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tic.b(this.N0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.J0) {
            boolean z = this.T0;
            if (z) {
                canvas.save();
                canvas.scale(-1.0f, 1.0f, canvas.getWidth() / 2, canvas.getHeight() / 2);
            }
            canvas.save();
            canvas.translate(0.0f, this.b);
            if (this.R0 != 0) {
                canvas.save();
                canvas.clipRect(this.L0);
                long j = this.R0;
                long j2 = (((long) (this.I0 * 0.0f)) / j) * j;
                long j3 = (j * (((int) this.Q0) + 2)) + j2;
                int iD = d(j2);
                int iD2 = d(j3);
                int i = iD;
                while (i < iD2) {
                    float f = i;
                    canvas.drawLine(f, 0, f, this.P0, this.O0);
                    i += this.P0;
                    j3 = j3;
                }
                long j4 = j3;
                LongSparseArray longSparseArray = this.K0;
                if (longSparseArray.size() != 0) {
                    if (z) {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, canvas.getWidth() / 2, canvas.getHeight() / 2);
                    }
                    for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                        long jKeyAt = longSparseArray.keyAt(i2);
                        int iD3 = d(jKeyAt);
                        if (z) {
                            iD3 = getWidth() - iD3;
                        }
                        if (jKeyAt > j2 || jKeyAt < j4) {
                            canvas.drawBitmap((Bitmap) longSparseArray.valueAt(i2), iD3, 0, (Paint) null);
                        }
                    }
                    if (z) {
                        canvas.restore();
                    }
                }
                canvas.restore();
            }
            float fB = this.A0.b();
            zg4 zg4Var = this.S0;
            float fC = c(zg4Var.j / 2);
            Paint paint = this.x0;
            if (fB > fC) {
                canvas.drawRect(b(0.0f), 0, b(this.A0.b()) - (zg4Var.j / 2), zg4Var.z, paint);
            }
            if (this.B0.b() < V0 - (c(zg4Var.j / 2) - 0.0f)) {
                canvas.drawRect((zg4Var.j / 2) + b(this.B0.b()), 0, b(V0), zg4Var.z, paint);
            }
            this.A0.a(canvas);
            this.B0.a(canvas);
            canvas.restore();
            yza yzaVar = this.z0;
            RectF rectF = yzaVar.i;
            canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.width() / 2.0f, yzaVar.c);
            RectF rectF2 = yzaVar.j;
            Paint paint2 = yzaVar.e;
            canvas.drawRect(rectF2, paint2);
            canvas.drawRect(yzaVar.k, paint2);
            canvas.drawCircle(yzaVar.g.centerX(), yzaVar.f, yzaVar.b, yzaVar.d);
            if (z) {
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        zg4 zg4Var = this.S0;
        setMeasuredDimension(View.MeasureSpec.getSize(i), zg4Var.z + this.c + zg4Var.h + zg4Var.i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int width = getWidth();
        zg4 zg4Var = this.S0;
        int i5 = width - (zg4Var.j * 2);
        int i6 = this.a;
        U0 = i5 - (i6 * 2);
        this.z0 = new yza(this.b + zg4Var.z + this.c + zg4Var.h, getContext(), this);
        int i7 = 0;
        this.A0 = new wo0(0, getContext(), this);
        this.B0 = new wo0(1, getContext(), this);
        this.A0.e(this.F0);
        this.B0.e(this.G0);
        this.z0.c(this.H0);
        this.y0 = 1;
        a();
        this.y0 = 3;
        int i8 = zg4Var.j + i6;
        int i9 = U0 + i8;
        int i10 = this.w0;
        this.L0 = new Rect(i8, 0, i9, i10);
        this.P0 = i10;
        this.Q0 = (getWidth() - (zg4Var.j * 2)) / this.P0;
        this.R0 = (int) ((W0 * this.I0) / r11);
        tic.b(this.N0);
        LongSparseArray longSparseArray = this.K0;
        longSparseArray.clear();
        long j = this.R0;
        if (j != 0) {
            long j2 = (((long) (0.0f * this.I0)) / j) * j;
            long j3 = (j * (((int) this.Q0) + 2)) + j2;
            while (i7 < longSparseArray.size()) {
                long jKeyAt = longSparseArray.keyAt(i7);
                long j4 = this.R0 * 30;
                if (jKeyAt < j2 - j4 || jKeyAt > j4 + j3) {
                    longSparseArray.removeAt(i7);
                    i7--;
                }
                i7++;
            }
            nu9 nu9VarN = new n73(2, new sq1(this, j2, 6)).r(cnc.a()).n(de.a());
            c97 c97Var = new c97(new ss8(25, this), new lpa(3), z3d.i);
            nu9VarN.a(c97Var);
            this.N0 = c97Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r2 != 3) goto L104;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.media.trim.rangeSeekBar.RangeSeekBarView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setEndPosition(long j) {
        this.B0.e(j / this.I0);
        a();
        invalidate();
    }

    public void setOnChangeRangeSeekBarListener(qx9 qx9Var) {
        wo0 wo0Var;
        this.o = qx9Var;
        if (qx9Var == null || (wo0Var = this.A0) == null || this.B0 == null || this.z0 == null) {
            return;
        }
        wo0Var.b();
        Set<de9> set = (Set) ((jf9) qx9Var).a;
        for (de9 de9Var : set) {
            de9Var.c2();
            de9Var.b2();
            ((al7) de9Var.Y).p(de9Var.y0);
        }
        long jB = (long) (this.B0.b() * this.I0);
        for (de9 de9Var2 : set) {
            de9Var2.x0 = jB;
            de9Var2.c2();
            de9Var2.b2();
            ((al7) de9Var2.Y).p(de9Var2.y0);
        }
        long jA = (long) (this.z0.a() * this.I0);
        for (de9 de9Var3 : set) {
            de9Var3.y0 = jA;
            de9Var3.b2();
            ((al7) de9Var3.Y).p(jA);
        }
    }

    public void setPointerPosition(long j) {
        this.z0.c(j / this.I0);
        a();
        invalidate();
    }

    public void setStartPosition(long j) {
        this.A0.e(j / this.I0);
        a();
        invalidate();
    }
}
