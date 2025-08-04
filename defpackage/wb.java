package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wb extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ cc Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(cc ccVar, Continuation continuation) {
        super(2, continuation);
        this.Z = ccVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wb) n((List) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wb wbVar = new wb(this.Z, continuation);
        wbVar.Y = obj;
        return wbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            List list = (List) this.Y;
            hcd hcdVar = this.Z.Y;
            this.X = 1;
            if (hcdVar.a(list, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
