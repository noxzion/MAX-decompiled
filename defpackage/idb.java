package defpackage;

import java.util.HashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class idb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ jdb Y;
    public final /* synthetic */ Map Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public idb(jdb jdbVar, HashMap map, Continuation continuation) {
        super(2, continuation);
        this.Y = jdbVar;
        this.Z = map;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((idb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new idb(this.Y, (HashMap) this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            jdb jdbVar = this.Y;
            if (((ed3) jdbVar.Z.getValue()).f()) {
                i22 i22Var = (i22) ((aw2) ((bv2) jdbVar.c.getValue())).m(jdbVar.b).a.getValue();
                if (i22Var == null) {
                    return jueVar;
                }
                pk pkVar = (pk) jdbVar.X.getValue();
                jdbVar.C0.set(((gy9) pkVar).l(i22Var.a, i22Var.b.a, 0, null, false, (HashMap) this.Z));
                return jueVar;
            }
            hcd hcdVar = jdbVar.x0;
            Boolean bool = Boolean.TRUE;
            this.X = 1;
            if (hcdVar.a(bool, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
