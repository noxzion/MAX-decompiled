package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kt5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ qt5 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt5(qt5 qt5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = qt5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((kt5) n((List) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kt5 kt5Var = new kt5(this.Z, continuation);
        kt5Var.Y = obj;
        return kt5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws InterruptedException {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            List<dr5> list = (List) this.Y;
            s5a s5aVar = this.Z.X;
            ArrayList arrayList = new ArrayList(q23.H(list, 10));
            for (dr5 dr5Var : list) {
                arrayList.add(new r49(dr5Var.a, dr5Var.b, dr5Var.d, dr5Var.e));
            }
            fn6 fn6Var = udd.e;
            if (fn6Var != null) {
                s5aVar.getClass();
                if (fn6Var.c()) {
                    fn6Var.d(tn7.X, "OneMeInitialDataStorage", wn6.h(arrayList.size(), "updateFolders by count: "), null);
                }
            }
            ((AtomicReference) ((s49) s5aVar.c.getValue()).c).set(arrayList);
            ((s49) s5aVar.c.getValue()).G();
            grd grdVar = this.Z.w0;
            this.X = 1;
            grdVar.m(null, list);
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
