package defpackage;

import android.view.View;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.contactlist.ContactListWidget;

/* loaded from: classes.dex */
public final class xl3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ContactListWidget Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ View w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl3(ContactListWidget contactListWidget, long j, View view, Continuation continuation) {
        super(2, continuation);
        this.Y = contactListWidget;
        this.Z = j;
        this.w0 = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xl3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xl3(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        long j = this.Z;
        ContactListWidget contactListWidget = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = ContactListWidget.S0;
            kl3 kl3VarO0 = contactListWidget.o0();
            this.X = 1;
            obj = xs7.U(((n3a) kl3VarO0.c).a(), new dl3(kl3VarO0, j, null), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        List list = (List) (((List) obj).isEmpty() ? null : obj);
        if (list != null) {
            Long l = new Long(j);
            k77[] k77VarArr2 = ContactListWidget.S0;
            contactListWidget.getClass();
            k77 k77Var = ContactListWidget.S0[4];
            contactListWidget.M0.b(contactListWidget, l);
            pfa.a(2).e(list).j(this.w0).g(dh4.c().getDisplayMetrics().density * 12.0f).build().q(contactListWidget);
        }
        return jue.a;
    }
}
