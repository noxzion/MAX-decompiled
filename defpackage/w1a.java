package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w1a extends l5e implements i26 {
    public int X;
    public final /* synthetic */ x1a Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1a(x1a x1aVar, Continuation continuation) {
        super(2, continuation);
        this.Y = x1aVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((w1a) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new w1a(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            x1a x1aVar = this.Y;
            bv2 bv2Var = (bv2) x1aVar.c.getValue();
            long j = x1aVar.b;
            this.X = 1;
            obj = bv2Var.d(j, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
