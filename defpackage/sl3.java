package defpackage;

import kotlin.coroutines.Continuation;
import one.me.contactlist.ContactListWidget;

/* loaded from: classes.dex */
public final class sl3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ContactListWidget Y;
    public final /* synthetic */ z96 Z;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl3(ContactListWidget contactListWidget, z96 z96Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = contactListWidget;
        this.Z = z96Var;
        this.w0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sl3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sl3(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        z96 z96Var = this.Z;
        ContactListWidget contactListWidget = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = ContactListWidget.S0;
            kl3 kl3VarO0 = contactListWidget.o0();
            uj3 uj3Var = z96Var.Y;
            this.X = 1;
            Object objU = xs7.U(((n3a) kl3VarO0.c).b(), new el3(kl3VarO0, uj3Var, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        contactListWidget.g(z96Var.a, this.w0);
        return jueVar;
    }
}
