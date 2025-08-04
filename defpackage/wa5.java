package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wa5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ab5 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa5(ab5 ab5Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = ab5Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wa5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new wa5(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        try {
            if (i == 0) {
                wx3.H(obj);
                ab5 ab5Var = this.Y;
                long j = this.Z;
                xp9 xp9Var = (xp9) ab5Var.Y.getValue();
                this.X = 1;
                obj = xp9Var.b(j, this);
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
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            udd.s("ab5", "failed to read fcm notifications", th);
            return hw4.a;
        }
    }
}
