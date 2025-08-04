package defpackage;

import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.members.list.MembersListWidget;

/* loaded from: classes2.dex */
public final class zj8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MembersListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj8(Continuation continuation, MembersListWidget membersListWidget) {
        super(2, continuation);
        this.Y = membersListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zj8 zj8Var = (zj8) n((dj8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zj8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zj8 zj8Var = new zj8(continuation, this.Y);
        zj8Var.X = obj;
        return zj8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        dj8 dj8Var = (dj8) this.X;
        boolean z = dj8Var instanceof bj8;
        MembersListWidget membersListWidget = this.Y;
        if (z) {
            k77[] k77VarArr = MembersListWidget.H0;
            uj8 uj8VarO0 = membersListWidget.o0();
            Collection collection = ((bj8) dj8Var).a;
            qod qodVar = uj8VarO0.z0;
            if (qodVar == null || !qodVar.isActive()) {
                uj8VarO0.z0 = taf.n(uj8VarO0, ((n3a) ((pae) uj8VarO0.Z.getValue())).a(), null, new sj8(uj8VarO0, collection, null), 2);
            }
        } else {
            if (!(dj8Var instanceof cj8)) {
                throw new NoWhenBranchMatchedException();
            }
            k77[] k77VarArr2 = MembersListWidget.H0;
            uj8 uj8VarO02 = membersListWidget.o0();
            pi8 pi8Var = new pi8(uj8VarO02.b, uj8VarO02.c, uj8VarO02.y0);
            xi8 xi8Var = uj8VarO02.Y;
            xi8Var.getClass();
            xs7.E(xi8Var.b, null, null, new wi8(xi8Var, pi8Var, null), 3);
            uj8VarO02.y0 = qw4.a;
        }
        return jue.a;
    }
}
