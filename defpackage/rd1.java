package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class rd1 extends l5e implements i26 {
    public final /* synthetic */ td1 X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd1(td1 td1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.X = td1Var;
        this.Y = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        rd1 rd1Var = (rd1) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        rd1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rd1(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        td1 td1Var = this.X;
        String str = this.Y;
        td1Var.A0 = str;
        bka bkaVar = (bka) ((oka) td1Var.c).A0.a.getValue();
        if (!h0e.c0(str)) {
            lg7 lg7VarC = hwf.c();
            t97 t97Var = td1Var.Z;
            if (((gsc) t97Var.getValue()).h(bkaVar.a.b.getName(), str)) {
                lg7VarC.add(bkaVar.a);
            }
            Collection collectionValues = bkaVar.c.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collectionValues) {
                if (((gsc) t97Var.getValue()).h(((qja) obj2).b.getName(), str)) {
                    arrayList.add(obj2);
                }
            }
            lg7VarC.addAll(arrayList);
            td1.q(td1Var, hwf.a(lg7VarC), bkaVar.g);
        } else {
            lg7 lg7VarC2 = hwf.c();
            lg7VarC2.add(bkaVar.a);
            lg7VarC2.addAll(bkaVar.c.values());
            td1.q(td1Var, hwf.a(lg7VarC2), bkaVar.g);
        }
        return jue.a;
    }
}
