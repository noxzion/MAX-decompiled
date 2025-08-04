package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xxd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kyd Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xxd(kyd kydVar, Continuation continuation) {
        super(2, continuation);
        this.Y = kydVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xxd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xxd(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        kyd kydVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = kyd.G0;
            au9 au9VarA = ((fa5) kydVar.Z.getValue()).a();
            this.X = 1;
            obj = e07.e(au9VarA, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                taf.o(kydVar.E0, new p6d(phc.x, new hge(sca.x)));
                return jueVar;
            }
            wx3.H(obj);
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(q23.H(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(new Long(((osd) it.next()).a));
        }
        if (arrayList.isEmpty()) {
            return jueVar;
        }
        k77[] k77VarArr2 = kyd.G0;
        j73 j73VarD = ((fa5) kydVar.Z.getValue()).d(arrayList);
        this.X = 2;
        if (e07.c(j73VarD, this) == pu3Var) {
            return pu3Var;
        }
        taf.o(kydVar.E0, new p6d(phc.x, new hge(sca.x)));
        return jueVar;
    }
}
