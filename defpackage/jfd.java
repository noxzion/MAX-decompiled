package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Html;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.math.BigDecimal;
import java.text.NumberFormat;

/* loaded from: classes2.dex */
public final class jfd extends View {
    public int A0;
    public boolean A1;
    public int B0;
    public boolean B1;
    public int C0;
    public boolean C1;
    public int D0;
    public final Rect D1;
    public int E0;
    public final RectF E1;
    public boolean F0;
    public int F1;
    public boolean G0;
    public int G1;
    public boolean H0;
    public int H1;
    public int I0;
    public final Point I1;
    public int J0;
    public final Point J1;
    public int K0;
    public final Point K1;
    public int L0;
    public Paint L1;
    public boolean M0;
    public Paint M1;
    public int N0;
    public StaticLayout N1;
    public int O0;
    public final Path O1;
    public boolean P0;
    public final Path P1;
    public boolean Q0;
    public String Q1;
    public boolean R0;
    public boolean R1;
    public long S0;
    public TextPaint S1;
    public boolean T0;
    public NumberFormat T1;
    public boolean U0;
    public ifd U1;
    public float V0;
    public final zg4 V1;
    public int W0;
    public float W1;
    public boolean X0;
    public int Y0;
    public final int Z0;
    public ValueAnimator a;
    public int a1;
    public float b;
    public int b1;
    public float c;
    public int c1;
    public int d1;
    public int e1;
    public int f1;
    public int g1;
    public float h1;
    public float i1;
    public float j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final int n1;
    public float o;
    public boolean o1;
    public float p1;
    public float q1;
    public final Paint r1;
    public final Rect s1;
    public boolean t1;
    public float u1;
    public cfd v1;
    public boolean w0;
    public String[] w1;
    public int x0;
    public boolean x1;
    public int y0;
    public float y1;
    public int z0;
    public float z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfd(Context context) {
        super(context, null, 0);
        boolean z = false;
        this.K0 = -1;
        this.t1 = true;
        getContext();
        this.V1 = zg4.b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, zvb.SignSeekBar, 0, 0);
        this.b = typedArrayObtainStyledAttributes.getFloat(zvb.SignSeekBar_ssb_min, 0.0f);
        this.c = typedArrayObtainStyledAttributes.getFloat(zvb.SignSeekBar_ssb_max, 100.0f);
        this.o = typedArrayObtainStyledAttributes.getFloat(zvb.SignSeekBar_ssb_progress, this.b);
        this.w0 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_is_float_type, false);
        int i = (int) 2.0f;
        this.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_track_size, dh4.b(i));
        this.n1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_text_space, dh4.b(i));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_second_track_size, dh4.b(i) + this.x0);
        this.y0 = dimensionPixelSize;
        this.z0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_thumb_radius, dh4.b(i) + dimensionPixelSize);
        this.A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_thumb_radius, this.y0 * 2);
        this.W0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_sign_border_size, dh4.b((int) 1.0f));
        this.E0 = typedArrayObtainStyledAttributes.getInteger(zvb.SignSeekBar_ssb_section_count, 10);
        int i2 = zvb.SignSeekBar_ssb_track_color;
        int i3 = xhc.a;
        this.B0 = typedArrayObtainStyledAttributes.getColor(i2, hq3.a(context, i3));
        int color = typedArrayObtainStyledAttributes.getColor(zvb.SignSeekBar_ssb_second_track_color, hq3.a(context, i3));
        this.C0 = color;
        this.D0 = typedArrayObtainStyledAttributes.getColor(zvb.SignSeekBar_ssb_thumb_color, color);
        this.H0 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_show_section_text, false);
        this.I0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_section_text_size, (int) dh4.d(14.0f));
        this.J0 = typedArrayObtainStyledAttributes.getColor(zvb.SignSeekBar_ssb_section_text_color, this.B0);
        this.R0 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_seek_by_section, false);
        int integer = typedArrayObtainStyledAttributes.getInteger(zvb.SignSeekBar_ssb_section_text_position, -1);
        if (integer == 0) {
            this.K0 = 0;
        } else if (integer == 1) {
            this.K0 = 1;
        } else if (integer == 2) {
            this.K0 = 2;
        } else {
            this.K0 = -1;
        }
        this.L0 = typedArrayObtainStyledAttributes.getInteger(zvb.SignSeekBar_ssb_section_text_interval, 1);
        this.M0 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_show_thumb_text, false);
        this.N0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_thumb_text_size, (int) dh4.d(14.0f));
        this.O0 = typedArrayObtainStyledAttributes.getColor(zvb.SignSeekBar_ssb_thumb_text_color, this.C0);
        this.a1 = typedArrayObtainStyledAttributes.getColor(zvb.SignSeekBar_ssb_sign_color, this.C0);
        this.Y0 = typedArrayObtainStyledAttributes.getColor(zvb.SignSeekBar_ssb_sign_border_color, this.C0);
        this.Z0 = typedArrayObtainStyledAttributes.getColor(zvb.SignSeekBar_ssb_unusable_color, -7829368);
        this.b1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_sign_text_size, (int) dh4.d(14.0f));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_sign_height, dh4.b((int) 32.0f));
        this.e1 = dimensionPixelSize2;
        this.d1 = dimensionPixelSize2;
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_sign_width, dh4.b((int) 40.0f));
        this.g1 = dimensionPixelSize3;
        this.f1 = dimensionPixelSize3;
        int i4 = (int) 3.0f;
        this.F1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_sign_arrow_height, dh4.b(i4));
        this.G1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_sign_arrow_width, dh4.b((int) 5.0f));
        this.H1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(zvb.SignSeekBar_ssb_sign_round, dh4.b(i4));
        this.c1 = typedArrayObtainStyledAttributes.getColor(zvb.SignSeekBar_ssb_sign_text_color, -1);
        this.F0 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_show_section_mark, false);
        this.G0 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_auto_adjust_section_mark, false);
        this.P0 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_show_progress_in_float, false);
        int integer2 = typedArrayObtainStyledAttributes.getInteger(zvb.SignSeekBar_ssb_anim_duration, -1);
        this.S0 = integer2 < 0 ? 200L : integer2;
        this.Q0 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_touch_to_seek, false);
        this.X0 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_sign_show_border, false);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(zvb.SignSeekBar_ssb_sides_labels, 0);
        this.y1 = typedArrayObtainStyledAttributes.getFloat(zvb.SignSeekBar_ssb_thumb_bg_alpha, 0.2f);
        this.z1 = typedArrayObtainStyledAttributes.getFloat(zvb.SignSeekBar_ssb_thumb_ratio, 0.7f);
        this.A1 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_show_thumb_shadow, false);
        this.B1 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_show_sign, false);
        this.C1 = typedArrayObtainStyledAttributes.getBoolean(zvb.SignSeekBar_ssb_sign_arrow_autofloat, true);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.r1 = paint;
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setTextAlign(Paint.Align.CENTER);
        this.s1 = new Rect();
        if (resourceId > 0) {
            this.w1 = getResources().getStringArray(resourceId);
        }
        String[] strArr = this.w1;
        if (strArr != null && strArr.length > 0) {
            z = true;
        }
        this.x1 = z;
        this.E1 = new RectF();
        this.D1 = new Rect();
        this.I1 = new Point();
        this.J1 = new Point();
        this.K1 = new Point();
        Path path = new Path();
        this.O1 = path;
        path.setFillType(Path.FillType.EVEN_ODD);
        this.P1 = new Path();
        d();
        e();
    }

    private String getMaxText() {
        boolean z = this.w0;
        float f = this.c;
        return z ? String.valueOf(BigDecimal.valueOf(f).setScale(1, 4).floatValue()) : String.valueOf((int) f);
    }

    private String getMinText() {
        boolean z = this.w0;
        float f = this.b;
        return z ? String.valueOf(BigDecimal.valueOf(f).setScale(1, 4).floatValue()) : String.valueOf((int) f);
    }

    private int getSignAndThumbSpace() {
        this.V1.getClass();
        return dh4.b((int) 1.0f);
    }

    private int getSignOnTouchJumpHeight() {
        this.V1.getClass();
        return dh4.b((int) 10.0f) + this.A0;
    }

    public final void a(boolean z) {
        if (this.B1) {
            ValueAnimator valueAnimator = this.a;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.V0, z ? 1.0f : 0.0f);
            this.a = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(100L);
            this.a.addUpdateListener(new c00(17, this));
            this.a.start();
        }
    }

    public final void b() {
        ValueAnimator valueAnimatorOfFloat;
        float f = 0.0f;
        int i = 0;
        while (i <= this.E0) {
            float f2 = this.l1;
            f = (i * f2) + this.p1;
            float f3 = this.j1;
            if (f <= f3 && f3 - f <= f2) {
                break;
            } else {
                i++;
            }
        }
        boolean z = BigDecimal.valueOf((double) this.j1).setScale(1, 4).floatValue() == f;
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            valueAnimatorOfFloat = null;
        } else {
            float f4 = this.j1;
            float f5 = f4 - f;
            float f6 = this.l1;
            valueAnimatorOfFloat = f5 <= f6 / 2.0f ? ValueAnimator.ofFloat(f4, f) : ValueAnimator.ofFloat(f4, ((i + 1) * f6) + this.p1);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ti0(6, this));
        }
        if (!z) {
            animatorSet.setDuration(this.S0).playTogether(valueAnimatorOfFloat);
        }
        animatorSet.addListener(new gfd(this, 1));
        animatorSet.start();
    }

    public final void c() {
        String strValueOf;
        String str;
        if (this.P0) {
            float progressFloat = getProgressFloat();
            strValueOf = String.valueOf(progressFloat);
            NumberFormat numberFormat = this.T1;
            if (numberFormat != null) {
                strValueOf = numberFormat.format(progressFloat);
            }
        } else {
            int progress = getProgress();
            strValueOf = String.valueOf(progress);
            NumberFormat numberFormat2 = this.T1;
            if (numberFormat2 != null) {
                strValueOf = numberFormat2.format(progress);
            }
        }
        ifd ifdVar = this.U1;
        if (ifdVar != null) {
            strValueOf = ((w06) ifdVar).a(Float.parseFloat(strValueOf));
        } else if (strValueOf != null && (str = this.Q1) != null && !str.isEmpty()) {
            if (this.R1) {
                strValueOf = (" " + this.Q1 + " ").concat(strValueOf);
            } else {
                strValueOf = strValueOf.concat(" <small>" + this.Q1 + "</small> ");
            }
        }
        this.N1 = new StaticLayout(Html.fromHtml(strValueOf), this.S1, this.f1, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void d() {
        Paint paint = new Paint(1);
        this.L1 = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.L1.setAntiAlias(true);
        this.L1.setColor(this.a1);
        Paint paint2 = new Paint(1);
        this.M1 = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.M1.setStrokeWidth(this.W0);
        this.M1.setColor(this.Y0);
        this.M1.setAntiAlias(true);
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        textPaint.setStyle(style);
        this.S1.setTextSize(this.b1);
        this.S1.setColor(this.c1);
    }

    public final void e() {
        if (this.b == this.c) {
            this.b = 0.0f;
            this.c = 100.0f;
        }
        float f = this.b;
        float f2 = this.c;
        if (f > f2) {
            this.c = f;
            this.b = f2;
        }
        float f3 = this.o;
        float f4 = this.b;
        if (f3 < f4) {
            this.o = f4;
        }
        float f5 = this.o;
        float f6 = this.c;
        if (f5 > f6) {
            this.o = f6;
        }
        int i = this.y0;
        int i2 = this.x0;
        zg4 zg4Var = this.V1;
        if (i < i2) {
            zg4Var.getClass();
            this.y0 = dh4.b((int) 2.0f) + i2;
        }
        int i3 = this.z0;
        int i4 = this.y0;
        if (i3 <= i4) {
            zg4Var.getClass();
            this.z0 = dh4.b((int) 2.0f) + i4;
        }
        int i5 = this.A0;
        int i6 = this.y0;
        if (i5 <= i6) {
            this.A0 = i6 * 2;
        }
        if (this.E0 <= 0) {
            this.E0 = 10;
        }
        float f7 = this.c - this.b;
        this.h1 = f7;
        float f8 = f7 / this.E0;
        this.i1 = f8;
        if (f8 < 1.0f) {
            this.w0 = true;
        }
        if (this.w0) {
            this.P0 = true;
        }
        int i7 = this.K0;
        if (i7 != -1) {
            this.H0 = true;
        }
        if (this.H0) {
            if (i7 == -1) {
                this.K0 = 0;
            }
            if (this.K0 == 2) {
                this.F0 = true;
            }
        }
        if (this.L0 < 1) {
            this.L0 = 1;
        }
        if (this.G0 && !this.F0) {
            this.G0 = false;
        }
        if (this.R0) {
            this.u1 = this.o;
            this.F0 = true;
            this.G0 = true;
            this.Q0 = false;
        }
        setProgress(this.o);
        this.N0 = (this.w0 || this.R0 || (this.H0 && this.K0 == 2)) ? this.I0 : this.N0;
    }

    public final void f() {
        String strA = null;
        if (this.P0) {
            float progressFloat = getProgressFloat();
            ifd ifdVar = this.U1;
            if (ifdVar != null) {
                strA = ((w06) ifdVar).a(progressFloat);
            }
        } else {
            int progress = getProgress();
            ifd ifdVar2 = this.U1;
            if (ifdVar2 != null) {
                strA = ((w06) ifdVar2).a(progress);
            }
        }
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        TextPaint textPaint = this.S1;
        int length = strA.length();
        Rect rect = this.s1;
        textPaint.getTextBounds(strA, 0, length, rect);
        zg4 zg4Var = this.V1;
        zg4Var.getClass();
        int iB = dh4.b((int) 14.0f);
        zg4Var.getClass();
        int iB2 = dh4.b((int) 7.0f);
        int iWidth = rect.width() + iB + iB;
        int i = this.g1;
        if (iWidth > i) {
            this.f1 = iWidth;
        } else {
            this.f1 = i;
        }
        int iHeight = rect.height() + iB2 + this.F1 + iB2;
        int i2 = this.e1;
        if (iHeight > i2) {
            this.d1 = iHeight;
        } else {
            this.d1 = i2;
        }
    }

    public cfd getConfigBuilder() {
        if (this.v1 == null) {
            cfd cfdVar = new cfd();
            cfdVar.a = this;
            this.v1 = cfdVar;
        }
        cfd cfdVar2 = this.v1;
        cfdVar2.b = this.b;
        cfdVar2.c = this.c;
        cfdVar2.d = this.o;
        cfdVar2.e = this.w0;
        cfdVar2.f = this.x0;
        cfdVar2.g = this.y0;
        cfdVar2.h = this.z0;
        cfdVar2.i = this.A0;
        cfdVar2.j = this.B0;
        cfdVar2.k = this.C0;
        cfdVar2.l = this.D0;
        cfdVar2.m = this.E0;
        cfdVar2.n = this.F0;
        cfdVar2.o = this.G0;
        cfdVar2.p = this.H0;
        cfdVar2.q = this.I0;
        cfdVar2.r = this.J0;
        cfdVar2.s = this.K0;
        cfdVar2.t = this.L0;
        cfdVar2.u = this.M0;
        cfdVar2.v = this.N0;
        cfdVar2.w = this.O0;
        cfdVar2.x = this.P0;
        cfdVar2.y = this.S0;
        cfdVar2.z = this.Q0;
        cfdVar2.A = this.R0;
        cfdVar2.F = this.w1;
        cfdVar2.G = this.y1;
        cfdVar2.H = this.z1;
        cfdVar2.I = this.A1;
        cfdVar2.J = this.Q1;
        cfdVar2.U = this.R1;
        cfdVar2.T = this.T1;
        cfdVar2.B = this.a1;
        cfdVar2.C = this.b1;
        cfdVar2.D = this.c1;
        cfdVar2.E = this.B1;
        cfdVar2.K = this.F1;
        cfdVar2.L = this.G1;
        cfdVar2.M = this.H1;
        cfdVar2.N = this.d1;
        cfdVar2.O = this.f1;
        cfdVar2.Q = this.X0;
        cfdVar2.P = this.W0;
        cfdVar2.S = this.Y0;
        cfdVar2.R = this.C1;
        cfdVar2.V = this.T0;
        cfdVar2.W = this.U0;
        return cfdVar2;
    }

    public float getMax() {
        return this.c;
    }

    public float getMin() {
        return this.b;
    }

    public int getProgress() {
        if (!this.R0 || !this.o1) {
            return Math.round(this.o);
        }
        float f = this.i1;
        float f2 = f / 2.0f;
        float f3 = this.o;
        float f4 = this.u1;
        if (f3 >= f4) {
            if (f3 < f2 + f4) {
                return Math.round(f4);
            }
            float f5 = f4 + f;
            this.u1 = f5;
            return Math.round(f5);
        }
        if (f3 >= f4 - f2) {
            return Math.round(f4);
        }
        float f6 = f4 - f;
        this.u1 = f6;
        return Math.round(f6);
    }

    public float getProgressFloat() {
        return BigDecimal.valueOf(this.o).setScale(1, 4).floatValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x02bb, code lost:
    
        if (r1 != r21.c) goto L159;
     */
    /* JADX WARN: Removed duplicated region for block: B:203:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDraw(android.graphics.Canvas r22) {
        /*
            Method dump skipped, instructions count: 1492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jfd.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        String maxText;
        super.onMeasure(i, i2);
        int signOnTouchJumpHeight = this.A0 * 2;
        boolean z = this.M0;
        int i3 = this.n1;
        Paint paint = this.r1;
        Rect rect = this.s1;
        if (z) {
            paint.setTextSize(this.N0);
            paint.getTextBounds("j", 0, 1, rect);
            signOnTouchJumpHeight += rect.height() + i3;
        }
        if (this.H0 && this.K0 >= 1) {
            String str = this.x1 ? this.w1[0] : "j";
            paint.setTextSize(this.I0);
            paint.getTextBounds(str, 0, str.length(), rect);
            signOnTouchJumpHeight = Math.max(signOnTouchJumpHeight, rect.height() + (this.A0 * 2) + i3);
        }
        if (this.B1) {
            f();
            signOnTouchJumpHeight = signOnTouchJumpHeight + this.d1 + getSignOnTouchJumpHeight();
            if (this.X0) {
                signOnTouchJumpHeight += this.W0;
            }
        }
        setMeasuredDimension(View.resolveSize(getSuggestedMinimumWidth(), i), signOnTouchJumpHeight);
        this.p1 = getPaddingLeft() + this.A0;
        this.q1 = (getMeasuredWidth() - getPaddingRight()) - this.A0;
        if (this.H0) {
            paint.setTextSize(this.I0);
            int i4 = this.K0;
            if (i4 == 0) {
                String minText = getMinText();
                paint.getTextBounds(minText, 0, minText.length(), rect);
                this.p1 += rect.width() + i3;
                String maxText2 = getMaxText();
                paint.getTextBounds(maxText2, 0, maxText2.length(), rect);
                this.q1 -= rect.width() + i3;
            } else if (i4 >= 1) {
                String minText2 = this.x1 ? this.w1[0] : getMinText();
                paint.getTextBounds(minText2, 0, minText2.length(), rect);
                this.p1 = getPaddingLeft() + Math.max(this.A0, rect.width() / 2.0f) + i3;
                if (this.x1) {
                    String[] strArr = this.w1;
                    maxText = strArr[strArr.length - 1];
                } else {
                    maxText = getMaxText();
                }
                paint.getTextBounds(maxText, 0, maxText.length(), rect);
                this.q1 = ((getMeasuredWidth() - getPaddingRight()) - Math.max(this.A0, rect.width() / 2.0f)) - i3;
            }
        } else if (this.M0 && this.K0 == -1) {
            paint.setTextSize(this.N0);
            String minText3 = getMinText();
            paint.getTextBounds(minText3, 0, minText3.length(), rect);
            this.p1 = getPaddingLeft() + Math.max(this.A0, rect.width() / 2.0f) + i3;
            String maxText3 = getMaxText();
            paint.getTextBounds(maxText3, 0, maxText3.length(), rect);
            this.q1 = ((getMeasuredWidth() - getPaddingRight()) - Math.max(this.A0, rect.width() / 2.0f)) - i3;
        }
        if (this.B1 && !this.C1) {
            this.p1 = Math.max(this.p1, (this.f1 / 2) + getPaddingLeft() + this.W0);
            this.q1 = Math.min(this.q1, ((getMeasuredWidth() - getPaddingRight()) - (this.f1 / 2)) - this.W0);
        }
        float f = this.q1 - this.p1;
        this.k1 = f;
        this.l1 = (f * 1.0f) / this.E0;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.o = bundle.getFloat("progress");
        super.onRestoreInstanceState(bundle.getParcelable("save_instance"));
        setProgress(this.o);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("save_instance", super.onSaveInstanceState());
        bundle.putFloat("progress", this.o);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new ffd(this, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jfd.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setOnProgressChangedListener(hfd hfdVar) {
    }

    public void setProgress(float f) {
        this.o = f;
        postInvalidate();
    }

    public void setUnit(String str) {
        this.Q1 = str;
        c();
        invalidate();
        requestLayout();
    }

    public void setValueFormatListener(ifd ifdVar) {
        this.U1 = ifdVar;
    }
}
