package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.contactlist.ContactListWidget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes.dex */
public final class pl3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ContactListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl3(ContactListWidget contactListWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = contactListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pl3 pl3Var = (pl3) n((jk3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pl3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pl3 pl3Var = new pl3(this.Y, continuation);
        pl3Var.X = obj;
        return pl3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i = 1;
        int i2 = 4;
        wx3.H(obj);
        jk3 jk3Var = (jk3) this.X;
        boolean z = jk3Var instanceof t9;
        jue jueVar = jue.a;
        ContactListWidget contactListWidget = this.Y;
        if (z) {
            k77[] k77VarArr = ContactListWidget.S0;
            if (contactListWidget.l0().b(qna.e)) {
                xg9.g((xg9) contactListWidget.b.getValue(), mnc.CONTACTS_ADD);
                qo3 qo3Var = qo3.c;
                qo3Var.getClass();
                qo3Var.P1().b(":contact-list/create-contact", null);
            } else {
                contactListWidget.q0();
            }
        } else if (jk3Var instanceof ced) {
            ced cedVar = (ced) jk3Var;
            k77[] k77VarArr2 = ContactListWidget.S0;
            contactListWidget.getClass();
            k77[] k77VarArr3 = BottomSheetWidget.B0;
            jc3 jc3VarA = a24.a(cedVar.b, jjd.j(new wia("selected.contactId.Action", Long.valueOf(cedVar.a))), 4);
            jc3VarA.f(cedVar.c);
            cedVar.d.forEach(new fh2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 5), i2));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
            confirmationBottomSheetE.setTargetController(contactListWidget);
            rr3 parentController = contactListWidget;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(contactListWidget);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else if (jk3Var instanceof bed) {
            bed bedVar = (bed) jk3Var;
            k77[] k77VarArr4 = ContactListWidget.S0;
            contactListWidget.getClass();
            CharSequence charSequenceA = bedVar.a.a(contactListWidget.getContext());
            if (charSequenceA != null) {
                hba hbaVar = new hba(contactListWidget);
                hbaVar.i(charSequenceA);
                hbaVar.f(yba.a);
                hbaVar.g(aca.a);
                hbaVar.d(new hu2(bedVar, i));
                hbaVar.j();
            }
        } else {
            if (!(jk3Var instanceof zv3)) {
                throw new NoWhenBranchMatchedException();
            }
            qo3 qo3Var2 = qo3.c;
            qo3Var2.getClass();
            qo3Var2.P1().b(":start-conversation/chat", null);
        }
        return jueVar;
    }
}
