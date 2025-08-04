package defpackage;

import kotlin.coroutines.Continuation;
import one.me.profile.screens.addadmins.fromcontacts.AdminsFromContactsScreen;

/* loaded from: classes2.dex */
public final class tb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ AdminsFromContactsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(Continuation continuation, AdminsFromContactsScreen adminsFromContactsScreen) {
        super(2, continuation);
        this.Y = adminsFromContactsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tb tbVar = (tb) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        tb tbVar = new tb(continuation, this.Y);
        tbVar.X = obj;
        return tbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        String str = (String) this.X;
        k77[] k77VarArr = AdminsFromContactsScreen.y0;
        ((cc) this.Y.c.getValue()).Z.setValue(str);
        return jue.a;
    }
}
