package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dfb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ s30 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfb(s30 s30Var, Continuation continuation) {
        super(2, continuation);
        this.Y = s30Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        dfb dfbVar = (dfb) n((tf3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        dfbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dfb dfbVar = new dfb(this.Y, continuation);
        dfbVar.X = obj;
        return dfbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object bxaVar;
        wx3.H(obj);
        tf3 tf3Var = (tf3) this.X;
        String str = tf3Var != null ? tf3Var.a.c.c : null;
        CharSequence charSequenceM = tf3Var != null ? tf3Var.m() : null;
        long jN = tf3Var != null ? tf3Var.n() : 0L;
        if (!(!(str == null || str.length() == 0))) {
            if (!(!(charSequenceM == null || ((String) charSequenceM).length() == 0))) {
                bxaVar = cxa.a;
            } else {
                if (charSequenceM == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                bxaVar = new bxa(charSequenceM, jN);
            }
        } else {
            if (str == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            bxaVar = new exa(str);
        }
        ((grd) this.Y.X).m(null, bxaVar);
        return jue.a;
    }
}
