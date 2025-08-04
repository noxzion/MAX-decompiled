package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o59 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ r59 Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ long w0 = 1000;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o59(r59 r59Var, List list, Continuation continuation) {
        super(2, continuation);
        this.Y = r59Var;
        this.Z = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o59) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new o59(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            int i2 = zp4.o;
            long jQ = mt0.Q(this.w0, eq4.SECONDS);
            this.X = 1;
            obj = this.Y.j(jQ, this.Z, this);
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
