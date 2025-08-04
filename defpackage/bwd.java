package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bwd extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ cwd w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwd(String str, cwd cwdVar, Continuation continuation) {
        super(2, continuation);
        this.Z = str;
        this.w0 = cwdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bwd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        bwd bwdVar = new bwd(this.Z, this.w0, continuation);
        bwdVar.Y = obj;
        return bwdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Y;
            String str = this.Z;
            if (str == null || str.length() == 0) {
                this.w0.A0.updateAndGet(new pb2(9));
                this.w0.Z.m(null, new xrc(2, (List) this.w0.z0.get()));
                return jueVar;
            }
            this.w0.A0.updateAndGet(new awd(this.Z, 0));
            kvd kvdVar = (kvd) this.w0.o.getValue();
            String str2 = this.Z;
            this.Y = ou3Var2;
            this.X = 1;
            Object objB = kvdVar.b(str2, 0L, 50, this);
            if (objB == pu3Var) {
                return pu3Var;
            }
            ou3Var = ou3Var2;
            obj = objB;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
        }
        fvd fvdVar = (fvd) obj;
        this.w0.A0.updateAndGet(new yvd(fvdVar, 1));
        String name = ou3Var.getClass().getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "Stickers search. finish, size:" + fvdVar.a.size() + "|marker:" + fvdVar.b, null);
        }
        List list = fvdVar.a;
        cwd cwdVar = this.w0;
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(cwd.q(cwdVar, (osd) it.next()));
        }
        this.w0.Z.m(null, new xrc(arrayList.isEmpty() ? 3 : 2, arrayList));
        return jueVar;
    }
}
