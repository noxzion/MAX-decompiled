package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class zh3 extends ClickableSpan {
    public final long a;
    public zx1 b;

    public zh3(long j) {
        this.a = j;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        lv1 lv1Var;
        zx1 zx1Var = this.b;
        if (zx1Var == null || (lv1Var = ((ir3) zx1Var.b).M0) == null) {
            return;
        }
        k77[] k77VarArr = MessagesListWidget.b1;
        ((MessagesListWidget) lv1Var.b).t0().E(this.a);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
