package defpackage;

import java.util.Collections;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hyd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ lyd Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hyd(lyd lydVar, Continuation continuation) {
        super(2, continuation);
        this.Y = lydVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hyd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hyd(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            v2c v2cVar = (v2c) this.Y.o.getValue();
            f73 f73VarK = new yt9(v2cVar.b().a(Collections.singletonList(r2c.STICKER)), new mb1(20, v2cVar)).k((qmc) v2cVar.c.getValue());
            this.X = 1;
            if (e07.c(f73VarK, this) == pu3Var) {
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
