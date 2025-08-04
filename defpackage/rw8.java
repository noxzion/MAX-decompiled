package defpackage;

import android.text.TextPaint;

/* loaded from: classes2.dex */
public final class rw8 extends kr7 {
    public final /* synthetic */ t97 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw8(int i, t97 t97Var) {
        super(i);
        this.g = t97Var;
    }

    @Override // defpackage.kr7
    public final Object a(Object obj) {
        wia wiaVar = (wia) obj;
        int iIntValue = ((Number) wiaVar.a).intValue();
        float fFloatValue = ((Number) wiaVar.b).floatValue();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setAntiAlias(true);
        textPaint.setColor(iIntValue);
        textPaint.setTextSize(fFloatValue);
        textPaint.linkColor = km4.y0.n(((p0a) ((jr0) this.g.getValue())).a).g().a().a(true).b.b;
        return textPaint;
    }
}
