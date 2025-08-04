package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class uec extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zec Y;
    public final /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uec(zec zecVar, List list, Continuation continuation) {
        super(2, continuation);
        this.Y = zecVar;
        this.Z = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((uec) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new uec(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            dsd dsdVarA = this.Y.a();
            List<on7> list = this.Z;
            ArrayList arrayList = new ArrayList(q23.H(list, 10));
            for (on7 on7Var : list) {
                arrayList.add(new rqd(on7Var.c, on7Var.b, on7Var.X, on7Var.o));
            }
            this.X = 1;
            dsdVarA.getClass();
            if (r1g.h(dsdVarA.a, new bsd(dsdVarA, arrayList, 1), this) == pu3Var) {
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
