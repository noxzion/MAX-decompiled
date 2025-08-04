package defpackage;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class an3 extends LinearLayout implements of7, xz2 {
    public zm3 a;
    public final yz2 b;
    public final rf7 c;
    public final TextView o;
    public final i55 w0;

    public an3(Context context) {
        super(context, null);
        this.b = new yz2(context, this);
        this.c = new rf7(this, new nl1(22, this), 4);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        nte.o.b(textView, yq4.b);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        urd.B(new y9(3, null, 10), textView);
        textView.setGravity(8388627);
        textView.setSingleLine(true);
        this.o = textView;
        i55 i55Var = new i55(context);
        i55Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setGravity(16);
        i55Var.setTypography(nte.E);
        i55Var.setCollapsedLines(5);
        i55Var.setExpandWithAnimation(true);
        i55Var.setOnTouchListener(new wd1(i55Var, 1, this));
        this.w0 = i55Var;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setOrientation(1);
        float f = 12;
        float f2 = 8;
        setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        addView(textView);
        addView(i55Var);
        ViewGroup.LayoutParams layoutParams = i55Var.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = a24.X(2 * dh4.c().getDisplayMetrics().density);
        i55Var.setLayoutParams(marginLayoutParams);
    }

    @Override // defpackage.of7
    public final void c(String str, sf7 sf7Var, ClickableSpan clickableSpan) {
        zm3 zm3Var = this.a;
        if (zm3Var != null) {
            ((wwc) ((u5g) zm3Var).b).Z(str, sf7Var);
        }
    }

    @Override // defpackage.xz2
    public final boolean e(ClickableSpan clickableSpan, int i, int i2, String str, sf7 sf7Var, MotionEvent motionEvent) {
        zm3 zm3Var = this.a;
        if (zm3Var == null) {
            return false;
        }
        ((wwc) ((u5g) zm3Var).b).a0(str, sf7Var, motionEvent);
        return true;
    }

    public final zm3 getListener() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        SpannableString text = this.w0.getText();
        if (!(text instanceof Spannable)) {
            text = null;
        }
        if (text == null) {
            return;
        }
        this.c.c(text);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SpannableString text = this.w0.getText();
        if (!(text instanceof Spannable)) {
            text = null;
        }
        if (text == null) {
            return;
        }
        this.c.getClass();
        rf7.a(text);
    }

    public final void setDescription(CharSequence charSequence) {
        i55 i55Var = this.w0;
        SpannableString text = i55Var.getText();
        if (!(text instanceof Spannable)) {
            text = null;
        }
        rf7 rf7Var = this.c;
        if (text != null) {
            rf7Var.getClass();
            rf7.a(text);
        }
        i55Var.setText(rf7Var.getTransformation(charSequence, i55Var));
        SpannableString text2 = i55Var.getText();
        SpannableString spannableString = text2 instanceof Spannable ? text2 : null;
        if (spannableString == null) {
            return;
        }
        rf7Var.c(spannableString);
    }

    public final void setListener(zm3 zm3Var) {
        this.a = zm3Var;
    }

    public final void setTitle(CharSequence charSequence) {
        this.o.setText(charSequence);
    }
}
