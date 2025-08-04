package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zvd extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ cwd Z;
    public final /* synthetic */ xvd w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zvd(cwd cwdVar, xvd xvdVar, Continuation continuation) {
        super(2, continuation);
        this.Z = cwdVar;
        this.w0 = xvdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zvd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zvd zvdVar = new zvd(this.Z, this.w0, continuation);
        zvdVar.Y = obj;
        return zvdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Y;
            kvd kvdVar = (kvd) this.Z.o.getValue();
            xvd xvdVar = this.w0;
            String str = xvdVar.a;
            long j = xvdVar.b;
            this.Y = ou3Var2;
            this.X = 1;
            Object objB = kvdVar.b(str, j, 50, this);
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
        this.Z.A0.updateAndGet(new yvd(fvdVar, 0));
        String name = ou3Var.getClass().getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "Stickers search next page. finish, size:" + fvdVar.a.size() + "|marker:" + fvdVar.b, null);
        }
        List list = fvdVar.a;
        cwd cwdVar = this.Z;
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(cwd.q(cwdVar, (osd) it.next()));
        }
        this.Z.Z.m(null, new xrc(2, o23.i0(((xrc) this.Z.Z.getValue()).b, arrayList)));
        return jue.a;
    }
}
