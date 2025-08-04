package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.inviteactions.invitebyphone.InviteByPhoneScreen;

/* loaded from: classes.dex */
public final class h17 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InviteByPhoneScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h17(Continuation continuation, InviteByPhoneScreen inviteByPhoneScreen) {
        super(2, continuation);
        this.Y = inviteByPhoneScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        h17 h17Var = (h17) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        h17Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        h17 h17Var = new h17(continuation, this.Y);
        h17Var.X = obj;
        return h17Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof a34) {
            z07.c.R1((a34) sg9Var);
        }
        InviteByPhoneScreen inviteByPhoneScreen = this.Y;
        bm3.p(inviteByPhoneScreen);
        View view = inviteByPhoneScreen.getView();
        if (view != null) {
            view.postDelayed(new eq6(1, inviteByPhoneScreen), 600L);
        }
        return jue.a;
    }
}
