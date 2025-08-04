package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hb1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ jb1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb1(jb1 jb1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = jb1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hb1) n((i61) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hb1 hb1Var = new hb1(this.Y, continuation);
        hb1Var.X = obj;
        return hb1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        SpannableStringBuilder spannableStringBuilder;
        wx3.H(obj);
        i61 i61Var = (i61) this.X;
        boolean z = i61Var instanceof g61;
        jue jueVar = jue.a;
        if (z) {
            Long l = this.Y.Y;
            g61 g61Var = (g61) i61Var;
            long j = g61Var.a.b;
            if (l == null || l.longValue() != j) {
                return jueVar;
            }
            this.Y.Y = null;
            this.Y.s(true, g61Var.a.X, null, null);
        } else {
            if (!(i61Var instanceof h61)) {
                throw new NoWhenBranchMatchedException();
            }
            Long l2 = this.Y.Y;
            long j2 = ((h61) i61Var).a;
            if (l2 == null || l2.longValue() != j2) {
                return jueVar;
            }
            this.Y.Y = null;
            jb1 jb1Var = this.Y;
            grd grdVar = jb1Var.Z;
            do {
                value = grdVar.getValue();
                nu7 nu7Var = jb1Var.c;
                nu7Var.getClass();
                int i = j1a.g;
                Context context = (Context) nu7Var.a;
                spannableStringBuilder = new SpannableStringBuilder(context.getString(i));
                spannableStringBuilder.setSpan(new whe(km4.y0.n(context).g(), new v81(nu7Var, 0)), 0, spannableStringBuilder.length(), 17);
            } while (!grdVar.b(value, za1.a((za1) value, null, null, new va1(new lge(spannableStringBuilder)), null, false, 499)));
        }
        return jueVar;
    }
}
