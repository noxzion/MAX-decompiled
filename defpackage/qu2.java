package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.chats.list.ChatsListWidget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes.dex */
public final class qu2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu2(Continuation continuation, ChatsListWidget chatsListWidget) {
        super(2, continuation);
        this.Y = chatsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qu2 qu2Var = (qu2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qu2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qu2 qu2Var = new qu2(continuation, this.Y);
        qu2Var.X = obj;
        return qu2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        View view;
        int i = 3;
        int i2 = 0;
        wx3.H(obj);
        jk3 jk3Var = (jk3) this.X;
        boolean z = jk3Var instanceof ced;
        ChatsListWidget chatsListWidget = this.Y;
        if (z) {
            ced cedVar = (ced) jk3Var;
            k77[] k77VarArr = ChatsListWidget.O0;
            chatsListWidget.getClass();
            k77[] k77VarArr2 = BottomSheetWidget.B0;
            jc3 jc3VarA = a24.a(cedVar.b, jjd.j(new wia("selected.contactId.Action", Long.valueOf(cedVar.a))), 4);
            jc3VarA.f(cedVar.c);
            cedVar.d.forEach(new fh2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 4), i));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
            confirmationBottomSheetE.setTargetController(chatsListWidget);
            rr3 parentController = chatsListWidget;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(chatsListWidget);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else if (jk3Var instanceof bed) {
            bed bedVar = (bed) jk3Var;
            k77[] k77VarArr3 = ChatsListWidget.O0;
            chatsListWidget.getClass();
            CharSequence charSequenceA = bedVar.a.a(chatsListWidget.getContext());
            if (charSequenceA != null) {
                hba hbaVar = new hba(chatsListWidget);
                hbaVar.i(charSequenceA);
                hbaVar.f(yba.a);
                hbaVar.g(aca.a);
                rr3 parentController2 = chatsListWidget.getParentController();
                hbaVar.c(new pba(0, (parentController2 == null || (view = parentController2.getView()) == null) ? 0 : view.getPaddingBottom(), 3));
                hbaVar.d(new hu2(bedVar, i2));
                hbaVar.j();
            }
        }
        return jue.a;
    }
}
