package defpackage;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;

/* loaded from: classes2.dex */
public final class g04 extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ h04 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g04(h04 h04Var, int i) {
        super(9, (Object) null);
        this.c = i;
        switch (i) {
            case 1:
                Boolean bool = Boolean.FALSE;
                this.o = h04Var;
                super(9, bool);
                break;
            default:
                this.o = h04Var;
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                CharSequence charSequence = (CharSequence) obj2;
                if (!hhd.f((CharSequence) obj, charSequence) && charSequence != null && charSequence.length() != 0) {
                    h04 h04Var = this.o;
                    BoringLayout.Metrics metrics = h04Var.getMetrics();
                    TextPaint textPaint = h04.I0;
                    metrics.width = a24.X(textPaint.measureText(charSequence, 0, charSequence.length()));
                    textPaint.setColor(h04Var.z0);
                    h04Var.D0 = BoringLayout.make(charSequence, textPaint, metrics.width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, metrics, false);
                    h04Var.invalidate();
                    h04Var.requestLayout();
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    ((Boolean) obj2).getClass();
                    ((Boolean) obj).getClass();
                    h04 h04Var2 = this.o;
                    h04Var2.d(h04Var2.B0);
                    h04Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
