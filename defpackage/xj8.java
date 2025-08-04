package defpackage;

import kotlin.coroutines.Continuation;
import one.me.members.list.MembersListWidget;

/* loaded from: classes2.dex */
public final class xj8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MembersListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj8(Continuation continuation, MembersListWidget membersListWidget) {
        super(2, continuation);
        this.Y = membersListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xj8 xj8Var = (xj8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xj8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xj8 xj8Var = new xj8(continuation, this.Y);
        xj8Var.X = obj;
        return xj8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i = 3;
        wx3.H(obj);
        k77[] k77VarArr = MembersListWidget.H0;
        MembersListWidget membersListWidget = this.Y;
        if (!membersListWidget.n0().r()) {
            tw2 tw2Var = membersListWidget.F0;
            if (tw2Var != null) {
                membersListWidget.m0().p0(tw2Var);
            }
            membersListWidget.F0 = null;
            u24 u24Var = membersListWidget.G0;
            if (u24Var != null) {
                membersListWidget.m0().r0(u24Var);
            }
            membersListWidget.G0 = null;
        } else if (membersListWidget.F0 == null) {
            e98 e98Var = new e98(i, membersListWidget);
            tw2 tw2Var2 = new tw2(new vj8(membersListWidget, 0), new ka(e98Var, 19, membersListWidget), new e12(i, e98Var), new e12(4, e98Var));
            membersListWidget.m0().j(tw2Var2);
            membersListWidget.F0 = tw2Var2;
            u24 u24Var2 = new u24(membersListWidget.m0());
            membersListWidget.m0().l(u24Var2);
            membersListWidget.G0 = u24Var2;
        }
        membersListWidget.m0().Y();
        return jue.a;
    }
}
