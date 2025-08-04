package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes2.dex */
public final class lf7 extends ClickableSpan implements uu7 {
    public int a;
    public final String b;
    public kf7 c;
    public final int o = 6;

    public lf7(String str, int i) {
        this.a = i;
        this.b = h0e.B0(str).toString();
    }

    @Override // defpackage.qt3
    public final qt3 copy() {
        return new lf7(this.b, this.a);
    }

    @Override // defpackage.uu7
    public final int getType() {
        return this.o;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        kf7 kf7Var = this.c;
        if (kf7Var != null) {
            kf7Var.b(view, this.b);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.a);
        textPaint.linkColor = this.a;
        textPaint.setUnderlineText(true);
    }
}
