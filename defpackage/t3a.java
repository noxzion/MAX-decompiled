package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.Interpolator;
import java.text.DecimalFormat;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class t3a extends View implements mhe, rt5 {
    public static final /* synthetic */ k77[] S0 = {new hc9(t3a.class, "textFont", "getTextFont()Lone/me/sdk/design/dynamicfont/DynamicFont;"), c3d.g(m7c.a, t3a.class, "typography", "getTypography()Lone/me/sdk/design/TextStyle;"), new hc9(t3a.class, "appearance", "getAppearance()Lone/me/common/counter/OneMeCounter$Appearance;"), new hc9(t3a.class, "hasBackgroundStroke", "getHasBackgroundStroke()Z"), new hc9(t3a.class, "hasBackground", "getHasBackground()Z")};
    public int A0;
    public int B0;
    public final int C0;
    public final int D0;
    public final int E0;
    public final GradientDrawable F0;
    public boolean G0;
    public final s3a H0;
    public final s3a I0;
    public final TextPaint J0;
    public final s3a K0;
    public final s3a L0;
    public final s3a M0;
    public long N0;
    public Interpolator O0;
    public int P0;
    public int Q0;
    public int R0;
    public boolean a;
    public int b;
    public ValueAnimator c;
    public float o;
    public StaticLayout w0;
    public StaticLayout x0;
    public StaticLayout y0;
    public StaticLayout z0;

    public t3a(Context context) {
        super(context, null);
        this.b = -1;
        this.Q0 = 4;
        this.o = 1.0f;
        float f = 20;
        this.C0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.D0 = a24.X(f * dh4.c().getDisplayMetrics().density);
        this.E0 = a24.X(6 * dh4.c().getDisplayMetrics().density);
        float f2 = dh4.c().getDisplayMetrics().density * 20.0f;
        GradientDrawable gradientDrawableM = swb.M(null, null, null, new float[]{f2, f2, f2, f2, f2, f2, f2, f2});
        this.F0 = gradientDrawableM;
        this.H0 = new s3a(this, 0);
        this.I0 = new s3a(nte.n, this);
        TextPaint textPaint = new TextPaint(1);
        getTypography().a(textPaint, getResources().getDisplayMetrics(), yq4.b);
        this.J0 = textPaint;
        this.K0 = new s3a(this, 2);
        this.L0 = new s3a(this, 3);
        this.M0 = new s3a(this, 4);
        this.N0 = 400L;
        this.P0 = 255;
        this.R0 = 2;
        setBackground(gradientDrawableM);
        f(km4.y0.r(this));
    }

    public static String e(int i) {
        String str;
        String str2;
        long j = i;
        DecimalFormat decimalFormat = a0e.a;
        if (j >= 1000000000) {
            str = decimalFormat.format(j / 1.0E9d);
            str2 = "B";
        } else if (j >= 1000000) {
            str = decimalFormat.format(j / 1000000.0d);
            str2 = "M";
        } else {
            if (j < 1000) {
                StringBuilder sb = new StringBuilder();
                sb.append(j);
                return sb.toString();
            }
            str = decimalFormat.format(j / 1000.0d);
            str2 = "K";
        }
        return hr1.g(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final yq4 getTextFont() {
        k77 k77Var = S0[0];
        return (yq4) this.H0.b;
    }

    private final nge getTypography() {
        k77 k77Var = S0[1];
        return (nge) this.I0.b;
    }

    private final void setCounterWithoutAnimation(int i) {
        this.b = i;
        this.B0 = this.A0;
        String strE = e(i);
        int iMeasureText = (int) this.J0.measureText(strE);
        this.A0 = iMeasureText;
        this.w0 = i(iMeasureText, strE);
        if (this.A0 != this.B0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    private final void setTextFont(yq4 yq4Var) {
        this.H0.o1(this, S0[0], yq4Var);
    }

    private final void setTypographyInternal(nge ngeVar) {
        this.I0.o1(this, S0[1], ngeVar);
    }

    @Override // defpackage.rt5
    public final void a(yq4 yq4Var) {
        this.G0 = true;
        setTextFont(yq4Var);
        getTypography().a(this.J0, getResources().getDisplayMetrics(), yq4Var);
        int iT = hr1.t(this.R0);
        if (iT == 0) {
            int i = this.b;
            this.b = -1;
            ValueAnimator valueAnimator = this.c;
            g(i, valueAnimator != null && valueAnimator.isStarted());
        } else if (iT == 1) {
            this.R0 = 2;
            ValueAnimator valueAnimator2 = this.c;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            this.b = 0;
            this.w0 = null;
            requestLayout();
        } else {
            if (iT != 2) {
                throw new NoWhenBranchMatchedException();
            }
            h();
        }
        this.G0 = false;
        requestLayout();
        invalidate();
    }

    public final int c(String str) {
        if (str.length() == 0) {
            throw new NoSuchElementException();
        }
        String strValueOf = String.valueOf(str.charAt(0));
        TextPaint textPaint = this.J0;
        float fMeasureText = textPaint.measureText(strValueOf);
        int iV = h0e.V(str);
        int i = 1;
        if (1 <= iV) {
            while (true) {
                fMeasureText = Math.max(fMeasureText, textPaint.measureText(String.valueOf(str.charAt(i))));
                if (i == iV) {
                    break;
                }
                i++;
            }
        }
        return (int) fMeasureText;
    }

    public final void d(Canvas canvas) {
        StaticLayout staticLayout = this.w0;
        if (staticLayout != null) {
            int iSave = canvas.save();
            canvas.translate((canvas.getWidth() - this.A0) / 2.0f, (getHeight() - staticLayout.getHeight()) / 2.0f);
            try {
                staticLayout.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(defpackage.pda r11) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t3a.f(pda):void");
    }

    public final void g(int i, boolean z) {
        int i2;
        int i3;
        int i4 = 0;
        if (i == this.b || hhd.f(e(i), e(this.b))) {
            return;
        }
        this.R0 = 1;
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z || this.R0 == 2 || ((i2 = this.b) == 0 && i > 0)) {
            setCounterWithoutAnimation(i);
            return;
        }
        if (i2 < 0) {
            this.J0.setAlpha(0);
            this.F0.setAlpha(0);
            i3 = 1;
        } else {
            i3 = 3;
        }
        this.Q0 = i3;
        this.o = 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        int i5 = this.Q0;
        int[] iArr = r3a.$EnumSwitchMapping$0;
        valueAnimatorOfFloat.setInterpolator(iArr[hr1.t(i5)] == 1 ? this.O0 : null);
        valueAnimatorOfFloat.setDuration(iArr[hr1.t(this.Q0)] == 1 ? this.N0 : 150L);
        valueAnimatorOfFloat.addUpdateListener(new c00(13, this));
        valueAnimatorOfFloat.addListener(new eh(valueAnimatorOfFloat, i4, new qk8(12, this)));
        this.c = valueAnimatorOfFloat;
        String strE = e(i);
        String strE2 = e(this.b);
        if (this.w0 != null) {
            if (strE2.length() == strE.length()) {
                int iC = c(strE2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strE2);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strE);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strE);
                int length = strE2.length();
                for (int i6 = 0; i6 < length; i6++) {
                    if (strE2.charAt(i6) == strE.charAt(i6)) {
                        int i7 = i6 + 1;
                        spannableStringBuilder.setSpan(new p3a(), i6, i7, 0);
                        spannableStringBuilder2.setSpan(new p3a(), i6, i7, 0);
                        spannableStringBuilder3.setSpan(new q3a(iC), i6, i7, 0);
                    } else {
                        int i8 = i6 + 1;
                        spannableStringBuilder.setSpan(new q3a(iC), i6, i8, 0);
                        spannableStringBuilder2.setSpan(new q3a(iC), i6, i8, 0);
                        spannableStringBuilder3.setSpan(new p3a(), i6, i8, 0);
                    }
                }
                int length2 = strE2.length() * iC;
                this.x0 = i(length2, spannableStringBuilder);
                this.z0 = i(length2, spannableStringBuilder3);
                this.y0 = i(length2, spannableStringBuilder2);
            } else {
                this.x0 = this.w0;
            }
        }
        this.B0 = this.A0;
        this.a = i > this.b;
        ValueAnimator valueAnimator2 = this.c;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
        if (i >= 0) {
            int iC2 = c(strE);
            this.A0 = strE.length() * iC2;
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(strE);
            int length3 = strE.length();
            int i9 = 0;
            while (i9 < length3) {
                int i10 = i9 + 1;
                spannableStringBuilder4.setSpan(new q3a(iC2), i9, i10, 0);
                i9 = i10;
            }
            this.w0 = i(this.A0, spannableStringBuilder4);
        }
        this.b = i;
        if (this.A0 != this.B0) {
            requestLayout();
        }
    }

    public final o3a getAppearance() {
        k77 k77Var = S0[2];
        return (o3a) this.K0.b;
    }

    public final boolean getHasBackground() {
        k77 k77Var = S0[4];
        return ((Boolean) this.M0.b).booleanValue();
    }

    public final boolean getHasBackgroundStroke() {
        k77 k77Var = S0[3];
        return ((Boolean) this.L0.b).booleanValue();
    }

    public final long getReplaceDuration() {
        return this.N0;
    }

    public final Interpolator getReplaceInterpolator() {
        return this.O0;
    }

    public final void h() {
        this.R0 = 3;
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        this.b = 0;
        int iMeasureText = (int) this.J0.measureText("!");
        this.A0 = iMeasureText;
        this.w0 = i(iMeasureText, "!");
        if (this.A0 != this.B0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final StaticLayout i(int i, CharSequence charSequence) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.J0, i).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(false).setMaxLines(1).build();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave;
        int i;
        super.onDraw(canvas);
        float f = this.o;
        boolean z = !(f == 1.0f);
        TextPaint textPaint = this.J0;
        if (z && ((i = this.Q0) == 1 || i == 2)) {
            d(canvas);
            this.F0.setAlpha((int) (this.o * 255));
            textPaint.setAlpha((int) (this.o * this.P0));
            return;
        }
        if (!(!(f == 1.0f)) || this.Q0 != 3) {
            if (!(f == 1.0f)) {
                return;
            }
            d(canvas);
            return;
        }
        float f2 = f * 2;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        canvas.save();
        StaticLayout staticLayout = this.y0;
        if (staticLayout != null) {
            float height = ((getHeight() - staticLayout.getHeight()) / 2.0f) + ((1.0f - f2) * a24.X((this.a ? 13 : -13) * dh4.c().getDisplayMetrics().density));
            iSave = canvas.save();
            canvas.translate((canvas.getWidth() - this.A0) / 2.0f, height);
            try {
                textPaint.setAlpha((int) (this.P0 * f2));
                staticLayout.draw(canvas);
                canvas.restoreToCount(iSave);
            } finally {
            }
        } else {
            StaticLayout staticLayout2 = this.w0;
            if (staticLayout2 != null) {
                float height2 = ((getHeight() - staticLayout2.getHeight()) / 2.0f) + ((1.0f - f2) * a24.X((this.a ? 13 : -13) * dh4.c().getDisplayMetrics().density));
                iSave = canvas.save();
                canvas.translate((canvas.getWidth() - this.A0) / 2.0f, height2);
                try {
                    textPaint.setAlpha((int) (this.P0 * f2));
                    staticLayout2.draw(canvas);
                    canvas.restoreToCount(iSave);
                } finally {
                }
            }
        }
        StaticLayout staticLayout3 = this.x0;
        if (staticLayout3 != null) {
            float height3 = ((getHeight() - staticLayout3.getHeight()) / 2.0f) + (a24.X((this.a ? -13 : 13) * dh4.c().getDisplayMetrics().density) * f2);
            iSave = canvas.save();
            canvas.translate((canvas.getWidth() - this.A0) / 2.0f, height3);
            try {
                textPaint.setAlpha((int) ((1.0f - f2) * this.P0));
                staticLayout3.draw(canvas);
                canvas.restoreToCount(iSave);
            } finally {
            }
        }
        StaticLayout staticLayout4 = this.z0;
        if (staticLayout4 != null) {
            iSave = canvas.save();
            canvas.translate((canvas.getWidth() - this.A0) / 2.0f, (getHeight() - this.z0.getHeight()) / 2.0f);
            try {
                textPaint.setAlpha(this.P0);
                staticLayout4.draw(canvas);
            } finally {
            }
        }
        textPaint.setAlpha(this.P0);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        String strE = e(this.b);
        int iC = c(strE) * strE.length();
        if (getHasBackground()) {
            int i3 = this.C0;
            iC = iC > i3 / 2 ? iC + (this.E0 * 2) : i3;
        }
        Paint.FontMetrics fontMetrics = this.J0.getFontMetrics();
        setMeasuredDimension(iC, Math.max((int) Math.ceil(fontMetrics.descent - fontMetrics.ascent), this.D0));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        f(pdaVar);
    }

    public final void setAppearance(o3a o3aVar) {
        this.K0.o1(this, S0[2], o3aVar);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        f(km4.y0.r(this));
    }

    public final void setHasBackground(boolean z) {
        this.M0.o1(this, S0[4], Boolean.valueOf(z));
    }

    public final void setHasBackgroundStroke(boolean z) {
        this.L0.o1(this, S0[3], Boolean.valueOf(z));
    }

    public final void setReplaceDuration(long j) {
        this.N0 = j;
    }

    public final void setReplaceInterpolator(Interpolator interpolator) {
        this.O0 = interpolator;
    }

    public final void setTextColor(int i) {
        TextPaint textPaint = this.J0;
        textPaint.setColor(n1g.c0(i, 1.0f));
        this.P0 = textPaint.getAlpha();
        invalidate();
    }

    public final void setTypography(nge ngeVar) {
        setTypographyInternal(ngeVar);
    }
}
