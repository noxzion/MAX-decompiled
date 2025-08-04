package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.avatars.ContactAvatarsScreen;

/* loaded from: classes2.dex */
public final class hg3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ContactAvatarsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg3(Continuation continuation, ContactAvatarsScreen contactAvatarsScreen) {
        super(2, continuation);
        this.Y = contactAvatarsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hg3 hg3Var = (hg3) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hg3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hg3 hg3Var = new hg3(continuation, this.Y);
        hg3Var.X = obj;
        return hg3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        ContactAvatarsScreen contactAvatarsScreen = this.Y;
        eg3 eg3Var = contactAvatarsScreen.A0;
        if (eg3Var.A0.isEmpty() && (!list.isEmpty())) {
            eg3Var.A0 = list;
            eg3Var.p(0, list.size());
        } else {
            ug4 ug4VarE = iu7.e(new l61(1, eg3Var.A0, list));
            eg3Var.A0 = list;
            ug4VarE.a(new c9(0, eg3Var));
        }
        ContactAvatarsScreen.t0(contactAvatarsScreen, contactAvatarsScreen.z0().getCurrentItem());
        return jue.a;
    }
}
