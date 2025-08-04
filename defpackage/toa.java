package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class toa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ voa Z;
    public final /* synthetic */ List w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public toa(ArrayList arrayList, voa voaVar, ArrayList arrayList2, Continuation continuation) {
        super(2, continuation);
        this.Y = arrayList;
        this.Z = voaVar;
        this.w0 = arrayList2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((toa) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        toa toaVar = new toa((ArrayList) this.Y, this.Z, (ArrayList) this.w0, continuation);
        toaVar.X = obj;
        return toaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        toa toaVar = this;
        wx3.H(obj);
        ou3 ou3Var = (ou3) toaVar.X;
        ArrayList arrayList = new ArrayList();
        for (ioa ioaVar : toaVar.Y) {
            if (!n1g.A(ou3Var)) {
                return hw4.a;
            }
            ioa ioaVarB = voa.b(toaVar.Z, ioaVar, toaVar.w0);
            if (ioaVarB == null || ioaVarB.equals(ioaVar)) {
                toaVar = this;
            } else {
                arrayList.add(new ioa(ioaVarB.b, ioaVarB.c, ioaVar.o, ioaVar.X, ioaVarB.Y, null, ioaVar.w0, ioaVar.x0, ioaVar.y0, hr1.t(hhd.f(ioaVar.X, ioaVarB.X) ? ioaVarB.z0 : ioaVar.z0)));
                toaVar = this;
                ou3Var = ou3Var;
            }
        }
        return arrayList;
    }
}
