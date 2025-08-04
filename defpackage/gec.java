package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gec extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nec Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Collection w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gec(nec necVar, long j, Collection collection, Continuation continuation) {
        super(2, continuation);
        this.Y = necVar;
        this.Z = j;
        this.w0 = collection;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gec) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gec(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            cw8 cw8VarD = this.Y.d();
            List listS0 = o23.s0(this.w0);
            this.X = 1;
            cw8VarD.getClass();
            if (r1g.h(cw8VarD.a, new lm4(cw8VarD, listS0, this.Z, 1), this) == pu3Var) {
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
