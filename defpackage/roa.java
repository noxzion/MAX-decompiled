package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class roa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ voa Z;
    public final /* synthetic */ List w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public roa(List list, voa voaVar, List list2, Continuation continuation) {
        super(2, continuation);
        this.Y = list;
        this.Z = voaVar;
        this.w0 = list2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((roa) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        roa roaVar = new roa(this.Y, this.Z, this.w0, continuation);
        roaVar.X = obj;
        return roaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String str;
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        ArrayList arrayList = new ArrayList();
        for (ioa ioaVar : this.Y) {
            if (!n1g.A(ou3Var)) {
                return hw4.a;
            }
            ioa ioaVarB = voa.b(this.Z, ioaVar, this.w0);
            if (ioaVarB == null || (str = ioaVarB.X) == null || str.length() == 0) {
                arrayList.add(new ioa(ioaVar.b, ioaVar.c, ioaVar.o, null, ioaVar.Y, null, null, null, null, 0));
            }
        }
        return arrayList;
    }
}
