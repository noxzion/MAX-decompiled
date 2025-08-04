package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.devmenu.DevMenuScreen;

/* loaded from: classes.dex */
public final class lf4 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ DevMenuScreen Y;
    public final /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf4(DevMenuScreen devMenuScreen, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.Y = devMenuScreen;
        this.Z = arrayList;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lf4 lf4Var = (lf4) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lf4Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lf4 lf4Var = new lf4(this.Y, (ArrayList) this.Z, continuation);
        lf4Var.X = obj;
        return lf4Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        g7d g7dVar = this.Y.X;
        lg7 lg7VarC = hwf.c();
        lg7VarC.addAll(this.Z);
        lg7VarC.addAll(list);
        g7dVar.E(hwf.a(lg7VarC));
        return jue.a;
    }
}
