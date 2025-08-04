package defpackage;

import android.view.View;
import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.members.list.MembersListWidget;

/* loaded from: classes2.dex */
public final class wj8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MembersListWidget Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj8(Continuation continuation, MembersListWidget membersListWidget, View view) {
        super(2, continuation);
        this.Y = membersListWidget;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wj8 wj8Var = (wj8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wj8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wj8 wj8Var = new wj8(continuation, this.Y, this.Z);
        wj8Var.X = obj;
        return wj8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        mj8 mj8Var = (mj8) this.X;
        boolean z = mj8Var.d;
        List listSingletonList = hw4.a;
        MembersListWidget membersListWidget = this.Y;
        List list = mj8Var.a;
        if (z) {
            membersListWidget.y0.E(listSingletonList);
            membersListWidget.z0.E(listSingletonList);
            i41 i41Var = membersListWidget.B0;
            if (list.isEmpty()) {
                listSingletonList = Collections.singletonList(nw4.a);
            }
            i41Var.E(listSingletonList);
        } else {
            membersListWidget.y0.E(mj8Var.b);
            membersListWidget.B0.E(listSingletonList);
            membersListWidget.z0.E(mj8Var.c);
        }
        k77[] k77VarArr = MembersListWidget.H0;
        membersListWidget.m0().setOverScrollMode(membersListWidget.o != null ? 2 : 1);
        membersListWidget.x0.E(list);
        if (this.Z != null) {
            membersListWidget.m0().setRefreshingNext(mj8Var.e);
        }
        return jue.a;
    }
}
