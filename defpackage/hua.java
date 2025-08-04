package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hua extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ kua Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hua(kua kuaVar, Continuation continuation) {
        super(2, continuation);
        this.Z = kuaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hua) n((List) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hua huaVar = new hua(this.Z, continuation);
        huaVar.Y = obj;
        return huaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            List listQ = (List) this.Y;
            k77[] k77VarArr = kua.w0;
            kua kuaVar = this.Z;
            if (kuaVar.r()) {
                listQ = kua.q(kuaVar, listQ);
            }
            this.X = 1;
            kuaVar.Y.setValue(listQ);
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
