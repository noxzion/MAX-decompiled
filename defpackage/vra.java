package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vra extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ wra Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vra(wra wraVar, Continuation continuation) {
        super(2, continuation);
        this.Z = wraVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vra) n((Set) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vra vraVar = new vra(this.Z, continuation);
        vraVar.Y = obj;
        return vraVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Set set = (Set) this.Y;
            boolean zIsEmpty = set.isEmpty();
            wra wraVar = this.Z;
            if (zIsEmpty) {
                wraVar.o.m(null, iw4.a);
            } else {
                CharSequence charSequence = (CharSequence) wraVar.x0.getValue();
                if (!(charSequence == null || charSequence.length() == 0)) {
                    taf.o(wraVar.w0, yra.a);
                }
                ArrayList arrayList = new ArrayList(q23.H(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(wraVar.b.d(((Number) it.next()).longValue()));
                }
                kf4 kf4Var = new kf4((pj5[]) o23.s0(arrayList).toArray(new pj5[0]), 4);
                tg9 tg9Var = new tg9(2, wraVar.o, mc9.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 5);
                this.X = 1;
                if (ez3.q(kf4Var, tg9Var, this) == pu3Var) {
                    return pu3Var;
                }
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
