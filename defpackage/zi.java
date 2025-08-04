package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zi extends l5e implements i26 {
    public int X;
    public final /* synthetic */ gj Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ Map w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi(gj gjVar, List list, Map map, Continuation continuation) {
        super(2, continuation);
        this.Y = gjVar;
        this.Z = list;
        this.w0 = map;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zi) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zi(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            if (gj.c(this.Y, this.Z, this.w0, this) == pu3Var) {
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
