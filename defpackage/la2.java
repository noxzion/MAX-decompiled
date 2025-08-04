package defpackage;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;

/* loaded from: classes.dex */
public final class la2 extends kr7 {
    public final /* synthetic */ t97 g;
    public final /* synthetic */ t97 h;
    public final /* synthetic */ ma2 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la2(t97 t97Var, t97 t97Var2, ma2 ma2Var) {
        super(100);
        this.g = t97Var;
        this.h = t97Var2;
        this.i = ma2Var;
    }

    @Override // defpackage.kr7
    public final Object a(Object obj) {
        Object kccVar;
        ia2 ia2Var = (ia2) obj;
        t97 t97Var = this.g;
        t97 t97Var2 = this.h;
        ma2 ma2Var = this.i;
        try {
            String strD = ((iv6) t97Var.getValue()).d(ia2Var.a);
            if (strD != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append(((w6a) t97Var2.getValue()).j.e(p0e.I(strD)), new whe(km4.y0.n(ma2Var.a).g(), new hd1(14)), 33);
                udd.c(spannableStringBuilder, (char) 8203, new wld(a24.X(20 * dh4.c().getDisplayMetrics().density) + a24.X(4 * dh4.c().getDisplayMetrics().density)), 33);
                kccVar = new SpannedString(spannableStringBuilder);
            } else {
                kccVar = null;
            }
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s(ma2Var.u, "Fail process typing", thA);
        }
        return (CharSequence) (kccVar instanceof kcc ? null : kccVar);
    }
}
