package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class eu6 extends l5e implements i26 {
    public ConcurrentHashMap X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ bv6 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu6(bv6 bv6Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = bv6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((eu6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        eu6 eu6Var = new eu6(this.w0, continuation);
        eu6Var.Z = obj;
        return eu6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        dde ddeVar;
        ConcurrentHashMap concurrentHashMap;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Z;
            String str = bv6.I0;
            dde ddeVar2 = new dde("fetchAlbums");
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            List<h46> list = h46.e;
            ArrayList arrayList = new ArrayList(q23.H(list, 10));
            for (h46 h46Var : list) {
                bv6 bv6Var = this.w0;
                arrayList.add(xs7.E(ou3Var, ((n3a) bv6Var.c).b(), null, new du6(h46Var, bv6Var, ddeVar2, concurrentHashMap2, null), 2));
            }
            this.Z = ddeVar2;
            this.X = concurrentHashMap2;
            this.Y = 1;
            if (lp.v(arrayList, this) == pu3Var) {
                return pu3Var;
            }
            ddeVar = ddeVar2;
            concurrentHashMap = concurrentHashMap2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            concurrentHashMap = this.X;
            ddeVar = (dde) this.Z;
            wx3.H(obj);
        }
        ddeVar.getClass();
        return o23.s0(concurrentHashMap.values());
    }
}
