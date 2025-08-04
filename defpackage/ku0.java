package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.Size;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ku0 extends View {
    public final Paint A0;
    public final Paint B0;
    public final TextPaint C0;
    public iu0 D0;
    public yt0 E0;
    public eu0 F0;
    public final Drawable G0;
    public final Drawable H0;
    public final Drawable I0;
    public final Drawable J0;
    public ov6 K0;
    public final Path L0;
    public final RectF M0;
    public final float[] N0;
    public final Size O0;
    public boolean P0;
    public final GestureDetector Q0;
    public final int a;
    public final int b;
    public final float c;
    public final int o;
    public final int w0;
    public int x0;
    public ArrayList y0;
    public r77 z0;

    public ku0(Context context) {
        super(context, null);
        this.a = a24.X(40 * dh4.c().getDisplayMetrics().density);
        this.b = a24.X(2 * dh4.c().getDisplayMetrics().density);
        this.c = dh4.c().getDisplayMetrics().density * 6.0f;
        this.o = a24.X(20 * dh4.c().getDisplayMetrics().density);
        this.w0 = a24.X(16 * dh4.c().getDisplayMetrics().density);
        this.y0 = new ArrayList();
        this.L0 = new Path();
        this.M0 = new RectF();
        this.N0 = new float[8];
        this.Q0 = new GestureDetector(context, new tz(1, this));
        this.O0 = new Size(gwf.w(context).getWidth(), gwf.w(context).getHeight());
        int i = z6a.l;
        s59 s59Var = km4.y0;
        s59Var.r(this);
        this.G0 = js.q(i, -1, context);
        int i2 = z6a.k;
        s59Var.r(this);
        this.H0 = js.q(i2, -1, context);
        int i3 = z6a.b;
        s59Var.r(this);
        this.J0 = js.q(i3, -1, context);
        int i4 = z6a.a;
        s59Var.r(this);
        this.I0 = js.q(i4, -1, context);
        TextPaint textPaint = new TextPaint();
        this.C0 = textPaint;
        int i5 = s59Var.r(this).a().a(true).a.a.a;
        Paint paint = new Paint();
        paint.setColor(i5);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setAntiAlias(true);
        this.A0 = paint;
        int i6 = s59Var.r(this).a().a(true).a.a.c;
        Paint paint2 = new Paint();
        paint2.setColor(i6);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setAntiAlias(true);
        this.B0 = paint2;
        s59Var.r(this);
        textPaint.setColor(-1);
        nte.B.a(textPaint, getResources().getDisplayMetrics(), yq4.b);
        textPaint.setTextSize(dh4.c().getDisplayMetrics().density * 16.0f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        urd.B(new pf0(3, (Continuation) null, 1), this);
    }

    public final r77 getKeyboard() {
        return this.z0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        if (this.y0.isEmpty()) {
            return;
        }
        Iterator it = this.y0.iterator();
        while (it.hasNext()) {
            fp0 fp0Var = (fp0) it.next();
            d10 d10Var = fp0Var.b;
            RectF rectF = this.M0;
            rectF.set(d10Var.b, d10Var.c, d10Var.d, d10Var.e);
            yt0 yt0Var = this.E0;
            yt0 yt0Var2 = fp0Var.a;
            if (yt0Var2 == yt0Var) {
                int i = ju0.$EnumSwitchMapping$1[hr1.t(yt0Var2.c)];
                paint = this.B0;
            } else {
                int i2 = ju0.$EnumSwitchMapping$1[hr1.t(yt0Var2.c)];
                paint = this.A0;
            }
            d10 d10Var2 = fp0Var.b;
            float[] fArr = fp0Var.g;
            if (fArr != null) {
                Path path = this.L0;
                path.reset();
                float f = fArr[0];
                float[] fArr2 = this.N0;
                fArr2[0] = f;
                fArr2[1] = fArr[0];
                float f2 = fArr[1];
                fArr2[2] = f2;
                fArr2[3] = f2;
                float f3 = fArr[2];
                fArr2[4] = f3;
                fArr2[5] = f3;
                float f4 = fArr[3];
                fArr2[6] = f4;
                fArr2[7] = f4;
                path.addRoundRect(rectF, fArr2, Path.Direction.CCW);
                canvas.drawPath(path, paint);
            } else {
                rectF.set(d10Var2.b, d10Var2.c, d10Var2.d, d10Var2.e);
                float f5 = this.c;
                canvas.drawRoundRect(rectF, f5, f5, paint);
            }
            if (yt0Var2.w0) {
                ov6 ov6Var = this.K0;
                if (ov6Var != null) {
                    float f6 = d10Var2.b;
                    float f7 = d10Var2.d;
                    int i3 = this.o / 2;
                    float f8 = d10Var2.c;
                    float f9 = d10Var2.e;
                    ov6Var.setBounds(((int) ((f6 + f7) * 0.5f)) - i3, ((int) ((f8 + f9) * 0.5f)) - i3, ((int) ((f6 + f7) * 0.5f)) + i3, i3 + ((int) ((f8 + f9) * 0.5f)));
                }
                ov6 ov6Var2 = this.K0;
                if (ov6Var2 != null) {
                    ov6Var2.draw(canvas);
                }
            } else {
                String str = fp0Var.h;
                float f10 = (d10Var2.b + d10Var2.d) * 0.5f;
                float f11 = (d10Var2.c + d10Var2.e) * 0.5f;
                TextPaint textPaint = this.C0;
                canvas.drawText(str, f10, f11 - ((textPaint.ascent() + textPaint.descent()) / 2), textPaint);
            }
            int i4 = (int) d10Var2.d;
            int i5 = this.b;
            int i6 = i4 - i5;
            int i7 = this.w0;
            int i8 = i6 - i7;
            int i9 = ((int) d10Var2.c) + i5;
            int i10 = i7 + i9;
            int iOrdinal = yt0Var2.b.ordinal();
            Drawable drawable = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 5 ? null : this.G0 : this.J0 : this.I0 : this.H0;
            if (drawable != null) {
                drawable.setBounds(i8, i9, i6, i10);
                drawable.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        r77 r77Var = this.z0;
        if (this.y0.size() == 0 || r77Var == null) {
            super.onMeasure(i, i2);
            return;
        }
        int size = ((vw6) r77Var).a.size();
        int size2 = View.MeasureSpec.getSize(i);
        if (!this.P0) {
            double d = size2;
            Size size3 = this.O0;
            if (d > Math.min(size3.getWidth(), size3.getHeight())) {
                size2 = (int) ((size3.getWidth() * size2) / size3.getHeight());
            }
        }
        int i3 = this.a;
        int i4 = this.b;
        setMeasuredDimension(size2, (i3 + i4) * size);
        int i5 = 0;
        d10 d10Var = ((fp0) this.y0.get(0)).b;
        if ((d10Var.b == 0.0f && d10Var.c == 0.0f && d10Var.d == 0.0f && d10Var.e == 0.0f) || this.x0 != getMeasuredWidth()) {
            int measuredWidth = getMeasuredWidth();
            ArrayList arrayList = this.y0;
            l lVar = new l(14, this);
            Iterator it = arrayList.iterator();
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (it.hasNext()) {
                fp0 fp0Var = (fp0) it.next();
                int i9 = fp0Var.c;
                if (i9 != -1) {
                    i8 = (measuredWidth - (i9 * i4)) / i9;
                    i6 = i5;
                }
                boolean z = fp0Var.f;
                if (z) {
                    i8 += i4;
                }
                float f = i6;
                float f2 = i7;
                int i10 = fp0Var.d ? i6 + measuredWidth : i6 + i8;
                int i11 = i7 + i3;
                int i12 = measuredWidth;
                d10 d10Var2 = fp0Var.b;
                d10Var2.b = f;
                d10Var2.c = f2;
                d10Var2.d = i10;
                d10Var2.e = i11;
                lVar.invoke(fp0Var);
                i6 = i6 + i8 + i4;
                if (z) {
                    i7 = i11 + i4;
                }
                measuredWidth = i12;
                i5 = 0;
            }
        }
        this.x0 = getMeasuredWidth();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        this.Q0.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        yia yiaVar = null;
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            this.E0 = null;
            this.F0 = null;
            invalidate();
            return false;
        }
        ArrayList arrayList = this.y0;
        r77 r77Var = this.z0;
        List list = r77Var != null ? ((vw6) r77Var).a : null;
        if (list == null) {
            list = hw4.a;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (!arrayList.isEmpty() && !list.isEmpty()) {
            int y = (int) (motionEvent.getY() / (measuredHeight / list.size()));
            int size = list.size() - 1;
            if (y > size) {
                String name = gp0.class.getName();
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.w0, name, me4.g("Calculated wrong row index=", y, size, ", correct index="), null);
                }
                y = size;
            }
            fu0 fu0Var = (fu0) list.get(y);
            if (!fu0Var.isEmpty()) {
                int x = (int) (motionEvent.getX() / (measuredWidth / fu0Var.size()));
                int size2 = fu0Var.size() - 1;
                if (x > size2) {
                    String name2 = gp0.class.getName();
                    fn6 fn6Var2 = udd.e;
                    if (fn6Var2 != null && fn6Var2.c()) {
                        fn6Var2.d(tn7.w0, name2, me4.g("Calculated wrong column index=", x, size2, ", correct index="), null);
                    }
                    x = size2;
                }
                yiaVar = new yia(new eu0(y, x), fu0Var.get(x));
            }
        }
        if (yiaVar == null) {
            return true;
        }
        this.F0 = (eu0) yiaVar.a;
        this.E0 = (yt0) yiaVar.b;
        invalidate();
        return true;
    }

    public final void setClickListener(iu0 iu0Var) {
        this.D0 = iu0Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return (drawable instanceof ov6) || super.verifyDrawable(drawable);
    }
}
