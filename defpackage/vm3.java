package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vm3 extends l5e implements m26 {
    public final /* synthetic */ int X = 1;
    public /* synthetic */ List Y;
    public /* synthetic */ Object Z;
    public /* synthetic */ Object w0;

    public /* synthetic */ vm3(int i, Continuation continuation) {
        super(i, continuation);
    }

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.X) {
            case 0:
                vm3 vm3Var = new vm3((ym3) this.w0, (Continuation) obj4);
                vm3Var.Z = (tf3) obj;
                vm3Var.Y = (List) obj3;
                return vm3Var.o(jue.a);
            default:
                vm3 vm3Var2 = new vm3(4, (Continuation) obj4);
                vm3Var2.Y = (List) obj;
                vm3Var2.Z = (List) obj2;
                vm3Var2.w0 = (List) obj3;
                return vm3Var2.o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                tf3 tf3Var = (tf3) this.Z;
                List list = this.Y;
                wia wiaVarE = ((ym3) this.w0).E(tf3Var);
                return new g5b((l5b) wiaVarE.a, (List) wiaVarE.b, list);
            default:
                wx3.H(obj);
                List list2 = this.Y;
                List list3 = (List) this.Z;
                List list4 = (List) this.w0;
                cxd cxdVar = new cxd();
                cxdVar.a = list2;
                cxdVar.b = list3;
                cxdVar.c = list4;
                return cxdVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm3(ym3 ym3Var, Continuation continuation) {
        super(4, continuation);
        this.w0 = ym3Var;
    }
}
