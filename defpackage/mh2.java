package defpackage;

import java.util.Collections;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.members.ChatMembersScreen;

/* loaded from: classes2.dex */
public final class mh2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMembersScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh2(Continuation continuation, ChatMembersScreen chatMembersScreen) {
        super(2, continuation);
        this.Y = chatMembersScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mh2 mh2Var = (mh2) n((kj8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mh2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mh2 mh2Var = new mh2(continuation, this.Y);
        mh2Var.X = obj;
        return mh2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kj8 kj8Var = (kj8) this.X;
        if (kj8Var instanceof gj8) {
            kdb.c.e2(((gj8) kj8Var).a);
        } else {
            boolean z = kj8Var instanceof fj8;
            ChatMembersScreen chatMembersScreen = this.Y;
            if (z) {
                fj8 fj8Var = (fj8) kj8Var;
                int i = fj8Var.a;
                k77[] k77VarArr = ChatMembersScreen.y0;
                chatMembersScreen.getClass();
                int i2 = j8a.s0;
                long j = fj8Var.b;
                if (i == i2) {
                    lj8 lj8VarN0 = chatMembersScreen.n0();
                    lj8VarN0.Z.m(null, Collections.singleton(Long.valueOf(j)));
                } else if (i == j8a.r0 || i == j8a.q0) {
                    di2 di2VarM0 = chatMembersScreen.m0();
                    taf.n(di2VarM0, ((n3a) ((pae) di2VarM0.Y.getValue())).b(), null, new zh2(di2VarM0, j, null), 2);
                }
            } else if (kj8Var instanceof hj8) {
                int i3 = ((hj8) kj8Var).a;
                if (i3 == j8a.u0) {
                    kdb kdbVar = kdb.c;
                    k77[] k77VarArr2 = ChatMembersScreen.y0;
                    kdbVar.Z1(chatMembersScreen.l0());
                } else if (i3 == j8a.D0) {
                    kdb kdbVar2 = kdb.c;
                    k77[] k77VarArr3 = ChatMembersScreen.y0;
                    kdbVar2.c2(chatMembersScreen.l0());
                }
            } else if (kj8Var instanceof ij8) {
                kdb.c.e2(((ij8) kj8Var).a);
            } else {
                if (!(kj8Var instanceof jj8)) {
                    throw new NoWhenBranchMatchedException();
                }
                hba hbaVar = new hba(chatMembersScreen);
                hbaVar.i(d8.u(chatMembersScreen.getContext(), cic.w2));
                hbaVar.j();
            }
        }
        return jue.a;
    }
}
