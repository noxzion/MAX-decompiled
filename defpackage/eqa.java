package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class eqa extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ gqa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqa(gqa gqaVar, Continuation continuation) {
        super(2, continuation);
        this.Z = gqaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((eqa) n((jqa) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        eqa eqaVar = new eqa(this.Z, continuation);
        eqaVar.Y = obj;
        return eqaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            jqa jqaVar = (jqa) this.Y;
            boolean z = jqaVar instanceof hqa;
            gqa gqaVar = this.Z;
            if (z) {
                if (((hqa) jqaVar).a != gqaVar.i.get()) {
                    return jueVar;
                }
                hcd hcdVar = gqaVar.g;
                aqa aqaVar = aqa.a;
                this.X = 1;
                if (hcdVar.a(aqaVar, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (!(jqaVar instanceof iqa)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (((iqa) jqaVar).a != gqaVar.i.get()) {
                    return jueVar;
                }
                hcd hcdVar2 = gqaVar.g;
                bqa bqaVar = new bqa(gqaVar.a);
                this.X = 2;
                if (hcdVar2.a(bqaVar, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
