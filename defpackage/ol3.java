package defpackage;

import kotlin.coroutines.Continuation;
import one.me.contactlist.ContactListWidget;

/* loaded from: classes.dex */
public final class ol3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ContactListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol3(ContactListWidget contactListWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = contactListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ol3 ol3Var = (ol3) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ol3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ol3 ol3Var = new ol3(this.Y, continuation);
        ol3Var.X = obj;
        return ol3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        ContactListWidget contactListWidget = this.Y;
        bm3.p(contactListWidget);
        if (sg9Var instanceof a34) {
            qo3.c.R1((a34) sg9Var);
        } else if (sg9Var instanceof hfa) {
            hba hbaVar = new hba(contactListWidget);
            hbaVar.i("Ещё не реализовано");
            hbaVar.j();
        } else if (sg9Var instanceof apd) {
            k77[] k77VarArr = ContactListWidget.S0;
            apd apdVar = (apd) sg9Var;
            ((iq1) contactListWidget.c.getValue()).e(gq1.CONTACT, apdVar.c);
            bm3.p(contactListWidget);
            we1 we1Var = (we1) contactListWidget.G0.getValue();
            long j = apdVar.b;
            boolean z = apdVar.c;
            we1Var.l(j, z, new nl3(j, z));
        }
        return jue.a;
    }
}
