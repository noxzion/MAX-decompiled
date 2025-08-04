package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nxd extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ sxd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nxd(sxd sxdVar, Continuation continuation) {
        super(2, continuation);
        this.Z = sxdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nxd) n((wia) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nxd nxdVar = new nxd(this.Z, continuation);
        nxdVar.Y = obj;
        return nxdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            wia wiaVar = (wia) this.Y;
            List list = (List) wiaVar.a;
            nwd nwdVar = (nwd) wiaVar.b;
            this.X = 1;
            if (sxd.q(this.Z, list, nwdVar, this) == pu3Var) {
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
