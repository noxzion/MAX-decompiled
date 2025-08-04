package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class aj2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ Set Z;
    public final /* synthetic */ fj2 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj2(bs bsVar, fj2 fj2Var, Continuation continuation) {
        super(2, continuation);
        this.Z = bsVar;
        this.w0 = fj2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((aj2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        aj2 aj2Var = new aj2((bs) this.Z, this.w0, continuation);
        aj2Var.Y = obj;
        return aj2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            StringBuilder sb = new StringBuilder("getFcmHistory: chats=");
            Set set = this.Z;
            sb.append(set);
            udd.q("fj2", sb.toString());
            if (set.isEmpty()) {
                return fw4.a;
            }
            djc djcVar = new djc(new zi2(this.w0, set, null));
            this.X = 1;
            v2b v2bVarL = xy6.l(djcVar);
            a73 a73VarA = z3d.a();
            xs7.E(ou3Var, (hu3) v2bVarL.c, null, new nm5((pj5) v2bVarL.b, a73VarA, null), 2);
            obj = a73VarA.awaitInternal(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
