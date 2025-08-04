package defpackage;

import android.graphics.drawable.Drawable;
import android.text.BoringLayout;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class b2f extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ c2f o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2f(c2f c2fVar, int i) {
        super(9, (Object) null);
        this.c = i;
        switch (i) {
            case 1:
                Boolean bool = Boolean.FALSE;
                this.o = c2fVar;
                super(9, bool);
                break;
            case 2:
                Boolean bool2 = Boolean.TRUE;
                this.o = c2fVar;
                super(9, bool2);
                break;
            default:
                this.o = c2fVar;
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        Drawable drawableB;
        switch (this.c) {
            case 0:
                CharSequence charSequence = (CharSequence) obj2;
                if (!hhd.f((CharSequence) obj, charSequence) && charSequence != null && charSequence.length() != 0) {
                    c2f c2fVar = this.o;
                    BoringLayout.Metrics metrics = c2fVar.getMetrics();
                    TextPaint textPaint = c2f.I0;
                    metrics.width = a24.X(textPaint.measureText(charSequence, 0, charSequence.length()));
                    textPaint.setColor(c2fVar.A0);
                    c2fVar.E0 = c2fVar.a.a(charSequence, textPaint, metrics.width, 1, false, TextUtils.TruncateAt.END);
                    c2fVar.invalidate();
                    c2fVar.requestLayout();
                    break;
                }
                break;
            case 1:
                if (!hhd.f(obj, obj2)) {
                    ((Boolean) obj2).getClass();
                    ((Boolean) obj).getClass();
                    this.o.invalidate();
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    ((Boolean) obj).getClass();
                    c2f c2fVar2 = this.o;
                    if (zBooleanValue) {
                        drawableB = gq3.b(c2fVar2.getContext(), phc.k2);
                        int i = c2fVar2.c;
                        drawableB.setBounds(0, 0, i, i);
                        drawableB.setTint(c2fVar2.getDrawableColor());
                    } else {
                        drawableB = null;
                    }
                    c2fVar2.D0 = drawableB;
                    c2fVar2.requestLayout();
                    c2fVar2.invalidate();
                    break;
                }
                break;
        }
    }
}
