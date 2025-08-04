package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ji1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ aj1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji1(aj1 aj1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = aj1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ji1 ji1Var = (ji1) n((foc) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ji1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ji1 ji1Var = new ji1(this.Y, continuation);
        ji1Var.X = obj;
        return ji1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int iOrdinal = ((foc) this.X).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                taf.o(this.Y.Q0, wh1.q);
            } else if (iOrdinal != 2 && iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return jue.a;
    }
}
