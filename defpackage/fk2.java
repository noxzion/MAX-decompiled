package defpackage;

import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class fk2 extends LinearLayout implements of7, xz2 {
    public ek2 a;
    public final rf7 b;
    public final TextView c;

    public fk2(Context context) {
        super(context, null);
        yz2 yz2Var = new yz2(context, this);
        rf7 rf7Var = new rf7(this, new nl1(10, this), 4);
        this.b = rf7Var;
        TextView textView = new TextView(context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        nte.k.b(textView, yq4.b);
        textView.setMovementMethod(yz2Var);
        textView.setTransformationMethod(rf7Var);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        urd.B(new y9(3, null, 5), textView);
        textView.setGravity(16);
        this.c = textView;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setOrientation(1);
        float f = 12;
        setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        addView(textView);
    }

    @Override // defpackage.of7
    public final void c(String str, sf7 sf7Var, ClickableSpan clickableSpan) {
        ek2 ek2Var = this.a;
        if (ek2Var != null) {
            ((wwc) ((nfc) ek2Var).b).Z(str, sf7Var);
        }
    }

    @Override // defpackage.xz2
    public final boolean e(ClickableSpan clickableSpan, int i, int i2, String str, sf7 sf7Var, MotionEvent motionEvent) {
        ek2 ek2Var = this.a;
        if (ek2Var == null) {
            return false;
        }
        ((wwc) ((nfc) ek2Var).b).a0(str, sf7Var, motionEvent);
        return true;
    }

    public final ek2 getListener() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        CharSequence text = this.c.getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        if (spannable == null) {
            return;
        }
        this.b.c(spannable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CharSequence text = this.c.getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        if (spannable == null) {
            return;
        }
        this.b.getClass();
        rf7.a(spannable);
    }

    public final void setDescription(CharSequence charSequence) {
        TextView textView = this.c;
        CharSequence text = textView.getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        rf7 rf7Var = this.b;
        if (spannable != null) {
            rf7Var.getClass();
            rf7.a(spannable);
        }
        textView.setText(charSequence);
        textView.setTransformationMethod(rf7Var);
        CharSequence text2 = textView.getText();
        Spannable spannable2 = text2 instanceof Spannable ? (Spannable) text2 : null;
        if (spannable2 == null) {
            return;
        }
        rf7Var.c(spannable2);
    }

    public final void setListener(ek2 ek2Var) {
        this.a = ek2Var;
    }
}
