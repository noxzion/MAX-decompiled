package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;

/* loaded from: classes2.dex */
public final class y5b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileChangeLinkScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5b(Continuation continuation, ProfileChangeLinkScreen profileChangeLinkScreen) {
        super(2, continuation);
        this.Y = profileChangeLinkScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        y5b y5bVar = (y5b) n((qz1) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        y5bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        y5b y5bVar = new y5b(continuation, this.Y);
        y5bVar.X = obj;
        return y5bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        qz1 qz1Var = (qz1) this.X;
        k77[] k77VarArr = ProfileChangeLinkScreen.z0;
        ProfileChangeLinkScreen profileChangeLinkScreen = this.Y;
        profileChangeLinkScreen.n0().setTitle(qz1Var.a);
        ProfileChangeLinkScreen.l0(profileChangeLinkScreen).setEnabled(qz1Var.c);
        ProfileChangeLinkScreen.l0(profileChangeLinkScreen).setProgressEnabled(qz1Var.d);
        int iOrdinal = profileChangeLinkScreen.m0().ordinal();
        if (iOrdinal == 0) {
            ProfileChangeLinkScreen.l0(profileChangeLinkScreen).setVisibility(0);
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            ProfileChangeLinkScreen.l0(profileChangeLinkScreen).setVisibility(qz1Var.b ? 0 : 8);
        }
        return jue.a;
    }
}
