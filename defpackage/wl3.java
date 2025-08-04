package defpackage;

import kotlin.coroutines.Continuation;
import one.me.contactlist.ContactListWidget;

/* loaded from: classes.dex */
public final class wl3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ContactListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl3(ContactListWidget contactListWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = contactListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wl3) n((bk3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wl3 wl3Var = new wl3(this.Y, continuation);
        wl3Var.X = obj;
        return wl3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        bk3 bk3Var = (bk3) this.X;
        k77[] k77VarArr = ContactListWidget.S0;
        ContactListWidget contactListWidget = this.Y;
        contactListWidget.r0();
        CharSequence charSequenceM0 = contactListWidget.m0();
        jue jueVar = jue.a;
        cpf cpfVar = contactListWidget.Z;
        cpf cpfVar2 = contactListWidget.Y;
        cpf cpfVar3 = contactListWidget.X;
        if (charSequenceM0 == null || charSequenceM0.length() == 0) {
            cpfVar3.E(((bk3) contactListWidget.o0().B0.a.getValue()).a);
            cpfVar2.E(hw4.a);
            cpfVar.E(((bk3) contactListWidget.o0().B0.a.getValue()).c);
            return jueVar;
        }
        cpfVar3.E(bk3Var.a);
        cpfVar2.E(bk3Var.b);
        cpfVar.E(bk3Var.c);
        return jueVar;
    }
}
