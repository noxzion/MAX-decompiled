package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j9d extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ t9d Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9d(t9d t9dVar, Continuation continuation) {
        super(2, continuation);
        this.Z = t9dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((j9d) n((ma3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j9d j9dVar = new j9d(this.Z, continuation);
        j9dVar.Y = obj;
        return j9dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            if (!hhd.f((ma3) this.Y, ma3.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.X = 1;
            if (t9d.q(this.Z, this) == pu3Var) {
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
