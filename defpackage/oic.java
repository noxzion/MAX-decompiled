package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class oic extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ nv9 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oic(nv9 nv9Var, Continuation continuation) {
        super(2, continuation);
        this.Z = nv9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((oic) n((d5b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        oic oicVar = new oic(this.Z, continuation);
        oicVar.Y = obj;
        return oicVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            d5b d5bVar = (d5b) this.Y;
            AtomicReference atomicReference = new AtomicReference();
            this.Z.a(new f2b(d5bVar, atomicReference, false, 4));
            ft3 ft3Var = new ft3(atomicReference, 3);
            this.X = 1;
            if (at7.d(d5bVar, ft3Var, this) == pu3Var) {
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
