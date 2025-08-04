package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;

/* loaded from: classes2.dex */
public final class x5b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileChangeLinkScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5b(Continuation continuation, ProfileChangeLinkScreen profileChangeLinkScreen) {
        super(2, continuation);
        this.Y = profileChangeLinkScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        x5b x5bVar = (x5b) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        x5bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        x5b x5bVar = new x5b(continuation, this.Y);
        x5bVar.X = obj;
        return x5bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (((sg9) this.X) instanceof v03) {
            k77[] k77VarArr = ProfileChangeLinkScreen.z0;
            rr3 rr3Var = this.Y;
            View view = rr3Var.getView();
            if (view != null) {
                view.clearFocus();
            }
            bm3.p(rr3Var);
            rr3Var.getRouter().B(rr3Var);
        }
        return jue.a;
    }
}
