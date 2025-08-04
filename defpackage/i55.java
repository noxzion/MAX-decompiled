package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class i55 extends View implements mhe {
    public static final /* synthetic */ k77[] G0;
    public Layout A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Integer E0;
    public mo0 F0;
    public final p97 a;
    public final CharSequence b;
    public final yj c;
    public final TextPaint o;
    public SpannableString w0;
    public int x0;
    public Layout y0;
    public Layout z0;

    static {
        hc9 hc9Var = new hc9(i55.class, "typography", "getTypography()Lone/me/sdk/design/TextStyle;");
        m7c.a.getClass();
        G0 = new k77[]{hc9Var};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i55(Context context) {
        super(context);
        p97 p97Var = (p97) i6b.a.getAccessor().c(p97.class);
        this.a = p97Var;
        String strC = new hge(l8a.l).c(this);
        this.b = strC == null ? "" : strC;
        this.c = new yj(8, this, nte.E);
        TextPaint textPaint = new TextPaint(1);
        getTypography().a(textPaint, getResources().getDisplayMetrics(), yq4.b);
        s59 s59Var = km4.y0;
        textPaint.setColor(s59Var.r(this).getText().e);
        this.o = textPaint;
        this.x0 = Integer.MAX_VALUE;
        onThemeChanged(s59Var.r(this));
    }

    public final Layout a(int i, CharSequence charSequence) {
        int i2 = bmd.a;
        return this.a.a(oa2.F(charSequence, true), this.o, i, Integer.MAX_VALUE, false, TextUtils.TruncateAt.END);
    }

    public final void b(int i) {
        Layout layoutA;
        CharSequence charSequenceSubSequence;
        CharSequence charSequence = this.w0;
        if (charSequence == null) {
            return;
        }
        Layout layoutA2 = a(i, charSequence);
        this.A0 = layoutA2;
        if (layoutA2.getLineCount() <= this.x0) {
            layoutA = this.A0;
        } else {
            StringBuilder sb = new StringBuilder("… ");
            CharSequence charSequence2 = this.b;
            sb.append((Object) charSequence2);
            String string = sb.toString();
            TextPaint textPaint = this.o;
            float fMeasureText = textPaint.measureText(string);
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(charSequence).append((CharSequence) string);
            Layout layoutA3 = a(i, spannableStringBuilderAppend);
            int lineCount = layoutA3.getLineCount();
            int i2 = this.x0;
            if (lineCount > i2) {
                int lineStart = layoutA3.getLineStart(i2 - 1);
                CharSequence charSequenceSubSequence2 = spannableStringBuilderAppend.subSequence(0, layoutA3.getLineEnd(this.x0 - 1));
                while (layoutA3.getWidth() <= textPaint.measureText(charSequenceSubSequence2, lineStart, charSequenceSubSequence2.length()) + fMeasureText) {
                    int length = charSequenceSubSequence2.length() - 1;
                    if (length < 0) {
                        length = 0;
                    }
                    charSequenceSubSequence2 = h0e.x0(length, charSequenceSubSequence2);
                }
                int length2 = charSequenceSubSequence2.length() - 1;
                if (length2 >= 0) {
                    while (true) {
                        int i3 = length2 - 1;
                        if (charSequenceSubSequence2.charAt(length2) != '\n') {
                            charSequenceSubSequence = charSequenceSubSequence2.subSequence(0, length2 + 1);
                            break;
                        } else if (i3 < 0) {
                            break;
                        } else {
                            length2 = i3;
                        }
                    }
                    charSequenceSubSequence = "";
                    spannableStringBuilderAppend = (SpannableStringBuilder) charSequenceSubSequence;
                } else {
                    charSequenceSubSequence = "";
                    spannableStringBuilderAppend = (SpannableStringBuilder) charSequenceSubSequence;
                }
            }
            layoutA = a(i, new SpannableStringBuilder(mt0.F(spannableStringBuilderAppend)).append((CharSequence) "… ").append(charSequence2, new ay6(2, this), 33));
        }
        this.z0 = layoutA;
        if (this.D0) {
            layoutA = this.A0;
        }
        this.y0 = layoutA;
    }

    public final void c() {
        if (isAttachedToWindow() && getMeasuredWidth() > 0) {
            b(getMeasuredWidth());
            this.B0 = true;
            requestLayout();
        } else {
            if (this.F0 != null) {
                return;
            }
            this.F0 = new mo0(1, this);
            getViewTreeObserver().addOnPreDrawListener(this.F0);
        }
    }

    public final SpannableString getText() {
        return this.w0;
    }

    public final Layout getTextLayout() {
        return this.y0;
    }

    public final nge getTypography() {
        k77 k77Var = G0[0];
        return (nge) this.c.b;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        mo0 mo0Var = this.F0;
        if (mo0Var != null) {
            if (getViewTreeObserver().isAlive()) {
                getViewTreeObserver().removeOnPreDrawListener(mo0Var);
            }
            this.F0 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        int iSave = canvas.save();
        canvas.translate(paddingLeft, paddingTop);
        try {
            Layout layout = this.y0;
            if (layout != null) {
                layout.draw(canvas);
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0008 A[PHI: r2
  0x0008: PHI (r2v9 java.lang.Integer) = (r2v1 java.lang.Integer), (r2v4 java.lang.Integer) binds: [B:3:0x0006, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r1, int r2) {
        /*
            r0 = this;
            int r1 = android.view.View.MeasureSpec.getSize(r1)
            java.lang.Integer r2 = r0.E0
            if (r2 == 0) goto Ld
        L8:
            int r2 = r2.intValue()
            goto L1f
        Ld:
            android.text.Layout r2 = r0.y0
            if (r2 == 0) goto L1a
            int r2 = r2.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L1b
        L1a:
            r2 = 0
        L1b:
            if (r2 == 0) goto L1e
            goto L8
        L1e:
            r2 = 0
        L1f:
            r0.setMeasuredDimension(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i55.onMeasure(int, int):void");
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        Object[] spans;
        this.o.setColor(pdaVar.getText().e);
        SpannableString spannableString = this.w0;
        if (spannableString != null) {
            try {
                spans = spannableString.getSpans(0, spannableString.length(), nf7.class);
            } catch (Throwable unused) {
                spans = null;
            }
            nf7[] nf7VarArr = (nf7[]) spans;
            if (nf7VarArr != null) {
                for (nf7 nf7Var : nf7VarArr) {
                    km4.y0.r(this);
                    nf7Var.b = -16745729;
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        CharSequence text;
        if (motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        Layout layout = this.y0;
        if (layout == null || (text = layout.getText()) == null) {
            return super.onTouchEvent(motionEvent);
        }
        Layout layout2 = this.y0;
        if (layout2 == null) {
            return super.onTouchEvent(motionEvent);
        }
        int offsetForHorizontal = layout2.getOffsetForHorizontal(layout2.getLineForVertical((int) (motionEvent.getY() - getPaddingTop())), motionEvent.getX() - getPaddingLeft());
        float f = 2;
        int iP = me4.p(f, dh4.c().getDisplayMetrics().density, offsetForHorizontal);
        if (iP < 0) {
            iP = 0;
        }
        int iC = me4.c(f, dh4.c().getDisplayMetrics().density, offsetForHorizontal);
        int length = text.length();
        if (iC > length) {
            iC = length;
        }
        Object[] spans = null;
        try {
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned != null) {
                spans = spanned.getSpans(iP, iC, ClickableSpan.class);
            }
        } catch (Throwable unused) {
        }
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spans;
        if (clickableSpanArr == null) {
            return super.onTouchEvent(motionEvent);
        }
        if (!(!(clickableSpanArr.length == 0))) {
            return super.onTouchEvent(motionEvent);
        }
        clickableSpanArr[0].onClick(this);
        return true;
    }

    public final void setCollapsedLines(int i) {
        this.x0 = i;
    }

    public final void setExpandWithAnimation(boolean z) {
        this.C0 = z;
    }

    public final void setText(SpannableString spannableString) {
        this.w0 = spannableString;
    }

    public final void setTextColor(int i) {
        this.o.setColor(i);
        invalidate();
    }

    public final void setTypography(nge ngeVar) {
        this.c.o1(this, G0[0], ngeVar);
    }

    public final void setText(CharSequence charSequence) {
        bmd bmdVarF;
        km4.y0.r(this);
        Spannable spannableL = lu7.l(charSequence, -16745729, (24 & 4) != 0, false, null);
        if (spannableL != null) {
            int i = bmd.a;
            bmdVarF = oa2.F(spannableL, true);
        } else {
            bmdVarF = null;
        }
        this.w0 = bmdVarF;
        this.D0 = false;
        this.B0 = false;
        c();
    }
}
