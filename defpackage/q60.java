package defpackage;

import android.animation.IntEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes2.dex */
public final class q60 extends View implements mhe {
    public static final IntEvaluator J0 = new IntEvaluator();
    public final Paint A0;
    public final Paint B0;
    public final Paint C0;
    public final Path D0;
    public lr E0;
    public Byte F0;
    public long G0;
    public boolean H0;
    public p60 I0;
    public final int[] a;
    public final float b;
    public final float c;
    public final float o;
    public byte[] w0;
    public long x0;
    public boolean y0;
    public boolean z0;

    public q60(Context context) {
        super(context, null, 0);
        this.a = new int[2];
        this.D0 = new Path();
        setLayerType(1, null);
        setPadding((int) ((dh4.c().getDisplayMetrics().density * 2.0f) + (dh4.c().getDisplayMetrics().density * 4.0f)), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        this.b = dh4.c().getDisplayMetrics().density * 4.0f;
        this.c = dh4.c().getDisplayMetrics().density * 2.0f;
        float f = dh4.c().getDisplayMetrics().density * 2.0f;
        this.o = f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(f);
        this.A0 = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        this.C0 = paint2;
        this.B0 = new Paint(paint);
        xy6.c(this);
        if (xy6.w(this)) {
            setScaleX(-1.0f);
        }
        onThemeChanged(km4.y0.r(this));
    }

    public final float a(MotionEvent motionEvent) {
        int[] iArr = this.a;
        getLocationOnScreen(iArr);
        float rawX = motionEvent.getRawX();
        int paddingLeft = getPaddingLeft() + iArr[0];
        int width = getWidth();
        if (width == 0) {
            return 0.0f;
        }
        if (rawX >= paddingLeft + width) {
            return 1.0f;
        }
        float f = paddingLeft;
        if (rawX <= f) {
            return 0.0f;
        }
        return (rawX - f) / width;
    }

    public final long getDuration() {
        return this.G0;
    }

    public final int getPeaksCount() {
        return (int) ((getMeasuredWidth() - getPaddingLeft()) / (this.c + this.o));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width;
        Path path = this.D0;
        if (path.isEmpty()) {
            return;
        }
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float width2 = ((this.x0 / this.G0) * getWidth()) + getPaddingLeft();
        boolean z = this.z0 || this.H0;
        float f = dh4.c().getDisplayMetrics().density * 4.0f;
        if (this.H0) {
            f += dh4.c().getDisplayMetrics().density * 2.0f;
        }
        if (z) {
            canvas.save();
            width = width2 > ((float) getWidth()) - f ? getWidth() - f : width2;
        } else {
            width = 0.0f;
        }
        Paint paint = this.A0;
        if (!z) {
            canvas.drawPath(path, paint);
            return;
        }
        int iSave = canvas.save();
        try {
            canvas.clipRect(0.0f, 0.0f, width2, canvas.getHeight());
            canvas.drawPath(path, this.B0);
            canvas.restoreToCount(iSave);
            iSave = canvas.save();
            try {
                canvas.clipRect(width2, 0.0f, canvas.getWidth(), canvas.getHeight());
                canvas.drawPath(path, paint);
                canvas.restoreToCount(iSave);
                canvas.drawCircle(width, measuredHeight, f, this.C0);
            } finally {
            }
        } finally {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.w0 == null) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        int iG;
        if (this.y0) {
            pdaVar.getIcon();
            iG = r1g.G(-1, 0.5f);
        } else {
            pdaVar.getIcon();
            iG = r1g.G(-16745729, 0.5f);
        }
        this.A0.setColor(iG);
        pdaVar.getIcon();
        this.C0.setColor(-1);
        this.B0.setColor(-1);
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.z0
            if (r0 != 0) goto Le
            boolean r0 = r7.H0
            if (r0 == 0) goto L9
            goto Le
        L9:
            boolean r7 = super.onTouchEvent(r8)
            return r7
        Le:
            int r0 = r8.getAction()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La7
            r3 = 3
            if (r0 == r2) goto L5b
            r4 = 2
            if (r0 == r4) goto L20
            if (r0 == r3) goto L5b
            goto Lb6
        L20:
            boolean r0 = r7.H0
            if (r0 != 0) goto L26
            goto Lb6
        L26:
            float r0 = r7.a(r8)
            long r3 = r7.G0
            float r1 = (float) r3
            float r0 = r0 * r1
            long r0 = (long) r0
            r7.x0 = r0
            p60 r0 = r7.I0
            if (r0 == 0) goto L57
            float r8 = r7.a(r8)
            d4b r0 = (defpackage.d4b) r0
            java.lang.Object r1 = r0.b
            q60 r1 = (defpackage.q60) r1
            long r3 = r1.getDuration()
            float r1 = (float) r3
            float r1 = r1 * r8
            long r3 = (long) r1
            java.lang.String r8 = defpackage.d8.b(r3)
            k77[] r1 = one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget.m1
            java.lang.Object r0 = r0.c
            one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget r0 = (one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget) r0
            android.widget.TextView r0 = r0.A0()
            r0.setText(r8)
        L57:
            r7.postInvalidate()
            goto La5
        L5b:
            r7.H0 = r1
            p60 r0 = r7.I0
            if (r0 == 0) goto L9e
            float r8 = r7.a(r8)
            d4b r0 = (defpackage.d4b) r0
            k77[] r4 = one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget.m1
            java.lang.Object r0 = r0.c
            one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget r0 = (one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget) r0
            y3c r0 = r0.L0()
            t0c r4 = r0.D0
            zqd r4 = r4.a
            java.lang.Object r4 = r4.getValue()
            java.lang.Long r4 = (java.lang.Long) r4
            if (r4 == 0) goto L9e
            long r4 = r4.longValue()
            bh7 r0 = r0.u()
            float r4 = (float) r4
            float r8 = r8 * r4
            long r4 = (long) r8
            e40 r0 = (defpackage.e40) r0
            va9 r8 = r0.b()
            nb9 r8 = (defpackage.nb9) r8
            r8.getClass()
            jb9 r0 = new jb9
            r6 = 0
            r0.<init>(r4, r8, r6)
            kotlinx.coroutines.internal.ContextScope r8 = r8.h
            defpackage.xs7.E(r8, r6, r6, r0, r3)
        L9e:
            android.view.ViewParent r7 = r7.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
        La5:
            r1 = r2
            goto Lb6
        La7:
            boolean r8 = r7.y0
            if (r8 != 0) goto Lac
            goto Lb6
        Lac:
            r7.H0 = r2
            android.view.ViewParent r7 = r7.getParent()
            r7.requestDisallowInterceptTouchEvent(r2)
            goto La5
        Lb6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q60.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setLinesColor(int i) {
        this.A0.setColor(i);
        invalidate();
    }

    public final void setListener(p60 p60Var) {
        this.I0 = p60Var;
    }
}
