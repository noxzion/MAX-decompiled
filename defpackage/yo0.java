package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes2.dex */
public final class yo0 extends ClickableSpan {
    public final String a;
    public final int b;
    public mf7 c;

    public yo0(String str, int i) {
        this.a = str;
        this.b = i;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        mf7 mf7Var = this.c;
        if (mf7Var != null) {
            mf7Var.a.b(view, this.a, sf7.c, (ClickableSpan) mf7Var.b);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.b);
        textPaint.setUnderlineText(true);
    }
}
