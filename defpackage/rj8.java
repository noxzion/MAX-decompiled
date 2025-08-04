package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rj8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ uj8 Z;
    public final /* synthetic */ si8 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj8(si8 si8Var, uj8 uj8Var, List list, Continuation continuation) {
        super(2, continuation);
        this.Y = list;
        this.Z = uj8Var;
        this.w0 = si8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rj8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rj8(this.w0, this.Z, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        List<ei8> list = this.Y;
        if (i == 0) {
            wx3.H(obj);
            List listU = myc.U(new vqe(myc.L(new es(2, list), new e98(1, this.w0)), new xz6(12)));
            if (listU.isEmpty()) {
                return list;
            }
            this.X = 1;
            obj = this.Z.r(listU, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        Iterable iterable = (Iterable) obj;
        int iS = ju7.S(q23.H(iterable, 10));
        if (iS < 16) {
            iS = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
        for (Object obj2 : iterable) {
            linkedHashMap.put(new Long(((ei8) obj2).a), obj2);
        }
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        for (ei8 ei8Var : list) {
            ei8 ei8Var2 = (ei8) linkedHashMap.get(new Long(ei8Var.a));
            if (ei8Var2 != null) {
                ei8Var = ei8Var2;
            }
            arrayList.add(ei8Var);
        }
        return arrayList;
    }
}
