package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gu8 extends l5e implements i26 {
    public final /* synthetic */ nu8 X;
    public final /* synthetic */ CharSequence Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu8(nu8 nu8Var, CharSequence charSequence, Continuation continuation) {
        super(2, continuation);
        this.X = nu8Var;
        this.Y = charSequence;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gu8 gu8Var = (gu8) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gu8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gu8(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        nu8 nu8Var = this.X;
        i22 i22Var = (i22) nu8Var.b.getValue();
        Long l = i22Var != null ? new Long(i22Var.b.a) : null;
        CharSequence charSequence = this.Y;
        if (charSequence != null && charSequence.length() != 0 && l != null) {
            eha ehaVar = (eha) nu8Var.B0.getValue();
            long jLongValue = l.longValue();
            if (jLongValue == 0) {
                ehaVar.getClass();
            } else {
                ehaVar.f(jLongValue, null, 0L);
            }
        }
        return jue.a;
    }
}
