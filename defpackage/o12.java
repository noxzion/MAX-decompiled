package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o12 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ kxc Z;
    public final /* synthetic */ Object w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o12(kxc kxcVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.Z = kxcVar;
        this.w0 = obj;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o12) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        o12 o12Var = new o12(this.Z, this.w0, continuation);
        o12Var.Y = obj;
        return o12Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        Object k12Var = jue.a;
        try {
            if (i == 0) {
                wx3.H(obj);
                kxc kxcVar = this.Z;
                Object obj2 = this.w0;
                this.X = 1;
                if (kxcVar.o(obj2, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            kccVar = k12Var;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (!(!(kccVar instanceof kcc))) {
            k12Var = new k12(mcc.a(kccVar));
        }
        return new m12(k12Var);
    }
}
