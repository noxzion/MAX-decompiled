package defpackage;

import android.animation.IntEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

/* loaded from: classes2.dex */
public final class t60 extends View implements mhe {
    public long A0;
    public boolean B0;
    public int C0;
    public final Paint D0;
    public final Paint E0;
    public final Paint F0;
    public final Paint G0;
    public final Path H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public s60 L0;
    public final byte[] M0;
    public final int[] a;
    public final float b;
    public final float c;
    public final float o;
    public final float w0;
    public byte[] x0;
    public byte[] y0;
    public long z0;

    public t60(Context context) {
        super(context, null, 0);
        this.a = new int[2];
        this.H0 = new Path();
        setLayerType(1, null);
        this.b = dh4.c().getDisplayMetrics().density * 5.0f;
        this.c = dh4.c().getDisplayMetrics().density * 2.0f;
        float f = dh4.c().getDisplayMetrics().density * 2.0f;
        this.o = f;
        this.w0 = dh4.c().getDisplayMetrics().density * 2.0f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(f);
        this.D0 = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.F0 = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        this.G0 = paint3;
        this.E0 = new Paint(paint);
        xy6.c(this);
        if (xy6.w(this)) {
            setScaleX(-1.0f);
        }
        this.M0 = new byte[0];
    }

    private final int getDataWidth() {
        if (this.y0 == null) {
            return 0;
        }
        return (int) (((r0.length - 1) * this.c) + (r0.length * this.o));
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float a(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int[] r0 = r5.a
            r5.getLocationOnScreen(r0)
            r1 = 0
            r0 = r0[r1]
            float r6 = r6.getRawX()
            int r1 = r5.getWidth()
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r1 != 0) goto L17
        L15:
            r6 = r3
            goto L29
        L17:
            int r4 = r0 + r1
            float r4 = (float) r4
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 < 0) goto L20
            r6 = r2
            goto L29
        L20:
            float r0 = (float) r0
            int r4 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r4 > 0) goto L26
            goto L15
        L26:
            float r6 = r6 - r0
            float r0 = (float) r1
            float r6 = r6 / r0
        L29:
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 != 0) goto L35
            long r5 = r5.z0
            r0 = 1
            long r5 = r5 - r0
            float r5 = (float) r5
            float r6 = r2 / r5
        L35:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t60.a(android.view.MotionEvent):float");
    }

    public final void b(long j, byte[] bArr) {
        this.x0 = bArr;
        this.y0 = null;
        this.z0 = j;
        this.A0 = 0L;
        this.C0 = 0;
        onThemeChanged(km4.y0.r(this));
        Path path = this.H0;
        if (!path.isEmpty()) {
            path.reset();
        }
        requestLayout();
        postInvalidate();
    }

    public final void c(float f, boolean z) {
        this.A0 = (long) (f * this.z0);
        this.B0 = z;
        if (!z) {
            this.K0 = false;
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width;
        Path path = this.H0;
        if (path.isEmpty()) {
            return;
        }
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = 6;
        float fL = ((this.A0 / this.z0) * rf0.l(f, dh4.c().getDisplayMetrics().density, 2, getWidth())) + a24.X(f * dh4.c().getDisplayMetrics().density);
        boolean z = this.B0 || this.K0;
        float f2 = dh4.c().getDisplayMetrics().density * 4.0f;
        if (this.K0) {
            f2 += dh4.c().getDisplayMetrics().density * 2.0f;
        }
        if (z) {
            canvas.save();
            float f3 = (dh4.c().getDisplayMetrics().density * 2.0f) + f2;
            width = fL < f3 ? f3 : fL;
            if (width > getWidth() - f3) {
                width = getWidth() - f3;
            }
        } else {
            width = 0.0f;
        }
        Paint paint = this.D0;
        if (!z) {
            canvas.drawPath(path, paint);
            return;
        }
        int iSave = canvas.save();
        try {
            canvas.clipRect(0.0f, 0.0f, fL, canvas.getHeight());
            canvas.drawPath(path, this.E0);
            canvas.restoreToCount(iSave);
            iSave = canvas.save();
            try {
                canvas.clipRect(fL, 0.0f, canvas.getWidth(), canvas.getHeight());
                canvas.drawPath(path, paint);
                canvas.restoreToCount(iSave);
                canvas.drawCircle(width, measuredHeight, this.w0 + f2, this.G0);
                canvas.drawCircle(width, measuredHeight, f2, this.F0);
            } finally {
            }
        } finally {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iIntValue;
        byte[] bArr = this.x0;
        if (bArr == 0) {
            super.onMeasure(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        byte[] bArr2 = this.y0;
        float f = this.o;
        float f2 = this.c;
        if (bArr2 == null || this.C0 != size) {
            int iX = (int) (((size + f2) - (a24.X(6 * dh4.c().getDisplayMetrics().density) * 2)) / (f2 + f));
            if (iX < 0) {
                udd.T("t60", "Width is very small " + size, new Object[0]);
                bArr = this.M0;
            } else if (bArr.length != 0) {
                IntEvaluator intEvaluator = new IntEvaluator();
                byte[] bArr3 = new byte[iX];
                for (int i3 = 0; i3 < iX; i3++) {
                    if (i3 == 0 || bArr.length == 1) {
                        iIntValue = bArr[0];
                    } else if (i3 == iX - 1) {
                        iIntValue = bArr[bArr.length - 1];
                    } else {
                        float length = (i3 / iX) * (bArr.length - 1);
                        int i4 = (int) length;
                        int i5 = i4 + 1;
                        iIntValue = (i4 >= bArr.length - 1 || i5 >= bArr.length - 1) ? 0 : intEvaluator.evaluate(length - i4, Integer.valueOf(bArr[i4]), Integer.valueOf(bArr[i5])).intValue();
                    }
                    bArr3[i3] = (byte) iIntValue;
                }
                bArr = bArr3;
            }
            this.y0 = bArr;
            this.C0 = size;
        }
        setMeasuredDimension(me4.c(6, dh4.c().getDisplayMetrics().density, getDataWidth()), View.MeasureSpec.getSize(i2));
        byte[] bArr4 = this.y0;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        Path path = this.H0;
        path.reset();
        if (bArr4 != null) {
            if (!(bArr4.length == 0)) {
                float fX = (f / 2.0f) + a24.X(r3 * dh4.c().getDisplayMetrics().density);
                for (byte b : bArr4) {
                    float measuredHeight2 = (getMeasuredHeight() / 127.0f) * b;
                    float f3 = this.b;
                    if (measuredHeight2 < f3) {
                        measuredHeight2 = f3;
                    }
                    float f4 = measuredHeight2 / 2.0f;
                    path.moveTo(fX, measuredHeight - f4);
                    path.lineTo(fX, f4 + measuredHeight);
                    fX = fX + f + f2;
                }
            }
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        boolean z = this.J0;
        s59 s59Var = km4.y0;
        dr0 dr0VarC = z ? s59Var.r(this).a().c() : s59Var.r(this).a().f();
        xq0 xq0Var = dr0VarC.a;
        this.D0.setColor(xq0Var.f);
        this.F0.setColor(xq0Var.e);
        this.G0.setColor(dr0VarC.d.b);
        this.E0.setColor(xq0Var.e);
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            r11 = this;
            boolean r0 = r11.B0
            if (r0 != 0) goto Le
            boolean r0 = r11.K0
            if (r0 == 0) goto L9
            goto Le
        L9:
            boolean r11 = super.onTouchEvent(r12)
            return r11
        Le:
            int r0 = r12.getAction()
            r1 = 1
            if (r0 == 0) goto L87
            r2 = 0
            if (r0 == r1) goto L4f
            r3 = 2
            if (r0 == r3) goto L20
            r3 = 3
            if (r0 == r3) goto L4f
            goto L99
        L20:
            boolean r0 = r11.K0
            if (r0 != 0) goto L26
            goto L99
        L26:
            boolean r0 = r11.I0
            if (r0 == 0) goto L2c
            r11.I0 = r2
        L2c:
            s60 r0 = r11.L0
            if (r0 == 0) goto L99
            float r11 = r11.a(r12)
            mod r0 = (defpackage.mod) r0
            java.lang.Object r12 = r0.b
            r40 r12 = (defpackage.r40) r12
            s16 r0 = r12.b
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L49
            goto L99
        L49:
            t60 r12 = r12.H0
            r12.c(r11, r1)
            goto L99
        L4f:
            r11.I0 = r2
            r11.K0 = r2
            s60 r0 = r11.L0
            if (r0 == 0) goto L7f
            float r12 = r11.a(r12)
            mod r0 = (defpackage.mod) r0
            java.lang.Object r0 = r0.b
            r40 r0 = (defpackage.r40) r0
            java.lang.Long r3 = r0.T0
            if (r3 == 0) goto L7f
            long r9 = r3.longValue()
            java.lang.Long r3 = r0.S0
            if (r3 == 0) goto L7f
            long r5 = r3.longValue()
            uv8 r3 = new uv8
            float r4 = (float) r9
            float r12 = r12 * r4
            long r7 = (long) r12
            r4 = r3
            r4.<init>(r5, r7, r9)
            u16 r12 = r0.a
            r12.invoke(r3)
        L7f:
            android.view.ViewParent r11 = r11.getParent()
            r11.requestDisallowInterceptTouchEvent(r2)
            goto L99
        L87:
            r11.I0 = r1
            r11.K0 = r1
            android.view.ViewParent r0 = r11.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            s60 r0 = r11.L0
            if (r0 == 0) goto L99
            r11.a(r12)
        L99:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t60.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setInInput(boolean z) {
    }

    public final void setIncomingMessage(boolean z) {
        this.J0 = z;
    }

    public final void setListener(s60 s60Var) {
        this.L0 = s60Var;
    }
}
