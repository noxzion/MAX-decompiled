package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes2.dex */
public final class efb extends ClickableSpan {
    public final String a;
    public int b;
    public boolean c = true;
    public pf7 o;

    public efb(String str, int i) {
        this.a = str;
        this.b = i;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        pf7 pf7Var = this.o;
        if (pf7Var != null) {
            rf7 rf7Var = pf7Var.a;
            rf7Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            p7 p7Var = rf7Var.e;
            if (jCurrentTimeMillis - p7Var.c > p7Var.b) {
                p7Var.c = jCurrentTimeMillis;
                of7 of7Var = rf7Var.a;
                if (of7Var != null) {
                    of7Var.c(this.a, sf7.X, null);
                }
            }
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.b);
        textPaint.setUnderlineText(this.c);
    }
}
