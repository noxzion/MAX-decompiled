package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.UpdateAppearance;
import android.view.View;

/* loaded from: classes2.dex */
public final class s2e extends ClickableSpan implements UpdateAppearance, mhe {
    public static final /* synthetic */ int X = 0;
    public final x2e a;
    public final i26 b;
    public int c;
    public int o;

    public s2e(s16 s16Var, x2e x2eVar, i26 i26Var) {
        this.a = x2eVar;
        this.b = i26Var;
        ((pda) s16Var.invoke()).e();
        this.c = -16745729;
        ((pda) s16Var.invoke()).e();
        this.o = -16745729;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.b.invoke(view, this.a);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        pdaVar.e();
        this.c = -16745729;
        this.o = -16745729;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.c);
        textPaint.bgColor = j33.h(this.o, 80);
        textPaint.setUnderlineText(false);
    }
}
