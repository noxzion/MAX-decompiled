package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sr0 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ mw Y;
    public final /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr0(mw mwVar, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.Y = mwVar;
        this.Z = arrayList;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sr0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sr0(this.Y, (ArrayList) this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            i26 i26Var = (i26) this.Y.f;
            this.X = 1;
            if (i26Var.invoke(this.Z, this) == pu3Var) {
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
