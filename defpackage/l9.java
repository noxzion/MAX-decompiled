package defpackage;

import kotlin.coroutines.Continuation;
import one.me.profile.screens.addadmins.AddChatAdminsScreen;

/* loaded from: classes2.dex */
public final class l9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ AddChatAdminsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(Continuation continuation, AddChatAdminsScreen addChatAdminsScreen) {
        super(2, continuation);
        this.Y = addChatAdminsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        l9 l9Var = (l9) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        l9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        l9 l9Var = new l9(continuation, this.Y);
        l9Var.X = obj;
        return l9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kj8 kj8Var = (kj8) this.X;
        boolean z = kj8Var instanceof gj8;
        jue jueVar = jue.a;
        if (z) {
            kdb kdbVar = kdb.c;
            k77[] k77VarArr = AddChatAdminsScreen.B0;
            long jL0 = this.Y.l0();
            long j = ((gj8) kj8Var).a;
            kdbVar.getClass();
            StringBuilder sb = new StringBuilder(":profile/edit/admin_permission?chat_id=");
            sb.append(jL0);
            sb.append("&contact_id=");
            kdbVar.P1().b(wn6.k(sb, j, "&permissions_type=setup_new_admin"), null);
        }
        return jueVar;
    }
}
