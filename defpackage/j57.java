package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j57 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ b0d Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j57(b0d b0dVar, Continuation continuation) {
        super(2, continuation);
        this.Z = b0dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((j57) n((h57) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j57 j57Var = new j57(this.Z, continuation);
        j57Var.Y = obj;
        return j57Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            h57 h57Var = (h57) this.Y;
            us0 us0Var = (us0) this.Z.X;
            this.X = 1;
            if (us0Var.o(h57Var, this) == pu3Var) {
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
