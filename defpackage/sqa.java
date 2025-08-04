package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.startconversation.channel.PickSubscribersScreen;

/* loaded from: classes2.dex */
public final class sqa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickSubscribersScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sqa(PickSubscribersScreen pickSubscribersScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = pickSubscribersScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        sqa sqaVar = (sqa) n((cqa) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        sqaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sqa sqaVar = new sqa(this.Y, continuation);
        sqaVar.X = obj;
        return sqaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        cqa cqaVar = (cqa) this.X;
        boolean z = cqaVar instanceof bqa;
        PickSubscribersScreen pickSubscribersScreen = this.Y;
        if (z) {
            k77[] k77VarArr = PickSubscribersScreen.D0;
            pickSubscribersScreen.w0().setProgressEnabled(false);
            mpd.c.b2(new e98(pickSubscribersScreen, cqaVar, 13));
        } else {
            if (!hhd.f(cqaVar, aqa.a)) {
                throw new NoWhenBranchMatchedException();
            }
            k77[] k77VarArr2 = PickSubscribersScreen.D0;
            pickSubscribersScreen.w0().setProgressEnabled(false);
            mpd.c.b2(new oqa(pickSubscribersScreen, 1));
            hba hbaVar = new hba(pickSubscribersScreen);
            hbaVar.h(new hge(lca.a));
            hbaVar.f(new vba(phc.t1));
            hbaVar.j();
        }
        return jue.a;
    }
}
