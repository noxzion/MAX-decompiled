package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes2.dex */
public final class ip8 extends ClickableSpan {
    public final fp8 a;
    public int b;
    public qf7 c;

    public ip8(fp8 fp8Var, int i) {
        this.a = fp8Var;
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        qf7 qf7Var = this.c;
        if (qf7Var != null) {
            rf7 rf7Var = qf7Var.a;
            rf7Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            p7 p7Var = rf7Var.e;
            if (jCurrentTimeMillis - p7Var.c > p7Var.b) {
                p7Var.c = jCurrentTimeMillis;
                of7 of7Var = rf7Var.a;
                if (of7Var == null) {
                    of7Var = view instanceof of7 ? (of7) view : null;
                }
                if (of7Var != null) {
                    of7Var.a(this.a);
                }
            }
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.b);
        textPaint.setUnderlineText(true);
    }
}
