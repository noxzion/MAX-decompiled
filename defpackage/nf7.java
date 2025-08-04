package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class nf7 extends URLSpan {
    public final p7 X;
    public of7 a;
    public int b;
    public final boolean c;
    public final boolean o;

    public nf7(String str, int i, boolean z, boolean z2) {
        super(str);
        this.a = null;
        this.b = i;
        this.c = z;
        this.o = z2;
        this.X = new p7(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        p7 p7Var = this.X;
        if (jCurrentTimeMillis - p7Var.c > p7Var.b) {
            p7Var.c = jCurrentTimeMillis;
            if (!(view instanceof TextView) || ((TextView) view).getLinksClickable()) {
                of7 of7Var = this.a;
                if (of7Var == null) {
                    of7Var = view instanceof of7 ? (of7) view : null;
                }
                if (of7Var != null) {
                    of7Var.c(getURL(), sf7.a, this);
                }
            }
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i = textPaint.bgColor;
        int i2 = this.b;
        if (i != i2) {
            textPaint.setColor(i2);
        }
        textPaint.setUnderlineText(this.c);
        if (this.o) {
            textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        }
    }
}
