package defpackage;

import java.util.Collections;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.members.compact.ChatMembersCompactWidget;

/* loaded from: classes2.dex */
public final class gh2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMembersCompactWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh2(ChatMembersCompactWidget chatMembersCompactWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = chatMembersCompactWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gh2 gh2Var = (gh2) n((kj8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gh2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gh2 gh2Var = new gh2(this.Y, continuation);
        gh2Var.X = obj;
        return gh2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kj8 kj8Var = (kj8) this.X;
        if (kj8Var instanceof gj8) {
            kdb.c.e2(((gj8) kj8Var).a);
        } else {
            boolean z = kj8Var instanceof fj8;
            ChatMembersCompactWidget chatMembersCompactWidget = this.Y;
            if (z) {
                fj8 fj8Var = (fj8) kj8Var;
                int i = fj8Var.a;
                k77[] k77VarArr = ChatMembersCompactWidget.Z;
                chatMembersCompactWidget.getClass();
                int i2 = j8a.s0;
                long j = fj8Var.b;
                if (i == i2) {
                    lj8 lj8VarN0 = chatMembersCompactWidget.n0();
                    lj8VarN0.Z.m(null, Collections.singleton(Long.valueOf(j)));
                } else if (i == j8a.r0) {
                    di2 di2VarM0 = chatMembersCompactWidget.m0();
                    taf.n(di2VarM0, ((n3a) ((pae) di2VarM0.Y.getValue())).b(), null, new zh2(di2VarM0, j, null), 2);
                }
            } else if (kj8Var instanceof hj8) {
                int i3 = ((hj8) kj8Var).a;
                if (i3 == j8a.u0) {
                    kdb kdbVar = kdb.c;
                    k77[] k77VarArr2 = ChatMembersCompactWidget.Z;
                    kdbVar.Z1(chatMembersCompactWidget.l0());
                } else if (i3 == j8a.D0) {
                    kdb kdbVar2 = kdb.c;
                    k77[] k77VarArr3 = ChatMembersCompactWidget.Z;
                    kdbVar2.c2(chatMembersCompactWidget.l0());
                } else if (i3 == j8a.W0) {
                    kdb kdbVar3 = kdb.c;
                    k77[] k77VarArr4 = ChatMembersCompactWidget.Z;
                    kdbVar3.d2(chatMembersCompactWidget.l0(), "MEMBER");
                }
            } else if (kj8Var instanceof ij8) {
                kdb.c.e2(((ij8) kj8Var).a);
            } else {
                if (!(kj8Var instanceof jj8)) {
                    throw new NoWhenBranchMatchedException();
                }
                hba hbaVar = new hba(chatMembersCompactWidget);
                hbaVar.i(d8.u(chatMembersCompactWidget.getContext(), cic.w2));
                hbaVar.j();
            }
        }
        return jue.a;
    }
}
