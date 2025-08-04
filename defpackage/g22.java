package defpackage;

import android.text.SpannableString;
import android.text.style.URLSpan;
import java.util.Set;
import java.util.function.UnaryOperator;

/* loaded from: classes2.dex */
public final /* synthetic */ class g22 implements UnaryOperator {
    public final /* synthetic */ int a;
    public final /* synthetic */ i22 b;

    public /* synthetic */ g22(i22 i22Var, int i) {
        this.a = i;
        this.b = i22Var;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        i22 i22Var = this.b;
        switch (this.a) {
            case 0:
                yia yiaVar = (yia) obj;
                xm8 xm8Var = i22Var.X;
                bmd bmdVarF = null;
                if (xm8Var == null) {
                    return null;
                }
                vo8 vo8Var = xm8Var.a;
                if (yiaVar != null && ((Long) yiaVar.a).longValue() == vo8Var.b) {
                    return yiaVar;
                }
                ma2 ma2Var = (ma2) xm8Var.w0;
                ma2Var.getClass();
                xm8 xm8Var2 = i22Var.X;
                SpannableString spannableStringE = xm8Var2 == null ? null : ma2.e(ma2Var, i22Var, xm8Var2, 1);
                if (r1g.q(spannableStringE)) {
                    int i = bmd.a;
                    spannableStringE = oa2.F(spannableStringE, true);
                    for (Object obj2 : spannableStringE.getSpans(0, spannableStringE.length(), Object.class)) {
                        if ((obj2 instanceof URLSpan) || (obj2 instanceof uu7)) {
                            spannableStringE.removeSpan(obj2);
                        }
                    }
                }
                Long lValueOf = Long.valueOf(vo8Var.b);
                if (!r1g.p(spannableStringE)) {
                    int i2 = bmd.a;
                    bmdVarF = oa2.F(spannableStringE, true);
                }
                return new yia(lValueOf, bmdVarF);
            default:
                Set set = (Set) obj;
                set.add(i22Var);
                return set;
        }
    }
}
