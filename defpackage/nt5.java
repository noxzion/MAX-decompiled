package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class nt5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ k7c Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt5(k7c k7cVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = k7cVar;
        this.w0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nt5) n((we6) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nt5 nt5Var = new nt5(this.Z, this.w0, continuation);
        nt5Var.Y = obj;
        return nt5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        we6 we6Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            we6 we6Var2 = (we6) this.Y;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.Z.a;
            long j = this.w0;
            if (jCurrentTimeMillis > j) {
                return we6Var2;
            }
            this.Y = we6Var2;
            this.X = 1;
            if (ek8.q(j - jCurrentTimeMillis, this) == pu3Var) {
                return pu3Var;
            }
            we6Var = we6Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            we6Var = (we6) this.Y;
            wx3.H(obj);
        }
        return we6Var;
    }
}
