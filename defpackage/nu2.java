package defpackage;

import android.view.View;
import java.util.Collections;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chats.list.ChatsListWidget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes.dex */
public final class nu2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu2(Continuation continuation, ChatsListWidget chatsListWidget) {
        super(2, continuation);
        this.Y = chatsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        nu2 nu2Var = (nu2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        nu2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nu2 nu2Var = new nu2(continuation, this.Y);
        nu2Var.X = obj;
        return nu2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [rr3] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [rr3] */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        sgc sgcVarS;
        View view;
        wx3.H(obj);
        oq2 oq2Var = (oq2) this.X;
        boolean z = oq2Var instanceof kpc;
        ChatsListWidget chatsListWidget = this.Y;
        if (z) {
            k77[] k77VarArr = ChatsListWidget.O0;
            chatsListWidget.n0().x0(0);
            ((kpc) oq2Var).getClass();
            tt6 tt6Var = (tt6) tp2.a.getAccessor().e();
            if (tt6Var != null) {
                tt6Var.f(Collections.singleton(new st6(qt6.w0, 1)), mnc.CHATS_LIST_TAB);
            }
        } else if (oq2Var instanceof med) {
            CharSequence charSequenceA = ((med) oq2Var).a.a(chatsListWidget.getContext());
            if (charSequenceA != null) {
                hba hbaVar = new hba(chatsListWidget);
                hbaVar.i(charSequenceA);
                hbaVar.j();
            }
        } else {
            if (oq2Var instanceof eed) {
                eed eedVar = (eed) oq2Var;
                k77[] k77VarArr2 = ChatsListWidget.O0;
                chatsListWidget.getClass();
                k77[] k77VarArr3 = BottomSheetWidget.B0;
                jc3 jc3VarA = a24.a(eedVar.b, jjd.j(new wia("selected.chatId.Action", Long.valueOf(eedVar.a))), 4);
                jc3VarA.f(eedVar.c);
                eedVar.d.forEach(new fh2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 3), 2));
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
                confirmationBottomSheetE.setTargetController(chatsListWidget);
                ?? parentController = chatsListWidget;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgcVarS = ygcVar != null ? ygcVar.S() : null;
                confirmationBottomSheetE.y0(chatsListWidget);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                }
            } else if (oq2Var instanceof aed) {
                CharSequence charSequenceA2 = ((aed) oq2Var).a.a(chatsListWidget.getContext());
                if (charSequenceA2 != null) {
                    hba hbaVar2 = new hba(chatsListWidget);
                    hbaVar2.f(yba.a);
                    hbaVar2.i(charSequenceA2);
                    hbaVar2.g(aca.a);
                    rr3 parentController2 = chatsListWidget.getParentController();
                    hbaVar2.c(new pba(0, (parentController2 == null || (view = parentController2.getView()) == null) ? 0 : view.getPaddingBottom(), 3));
                    hbaVar2.d(new wwc(8, oq2Var));
                    hbaVar2.j();
                }
            } else {
                if (!(oq2Var instanceof sz2)) {
                    throw new NoWhenBranchMatchedException();
                }
                k77[] k77VarArr4 = BottomSheetWidget.B0;
                jc3 jc3VarC = rf0.c(jtb.chat_list_confirm_clear_saved_messages_history_title, 6, null);
                jc3VarC.f(new hge(jtb.chat_list_confirm_clear_saved_messages_history_subtitle));
                jc3VarC.b(xob.oneme_saved_messages_clear_history, new hge(jtb.chat_list_confirm_clear_saved_messages_history_negative_button));
                jc3VarC.c(aic.a, new hge(cic.r));
                ConfirmationBottomSheet confirmationBottomSheetE2 = jc3VarC.e();
                confirmationBottomSheetE2.setTargetController(chatsListWidget);
                ?? parentController3 = chatsListWidget;
                while (parentController3.getParentController() != null) {
                    parentController3 = parentController3.getParentController();
                }
                ygc ygcVar2 = parentController3 instanceof ygc ? (ygc) parentController3 : null;
                sgcVarS = ygcVar2 != null ? ygcVar2.S() : null;
                confirmationBottomSheetE2.y0(chatsListWidget);
                if (sgcVarS != null) {
                    vgc vgcVar2 = new vgc(confirmationBottomSheetE2, null, null, null, false, -1);
                    rf0.k(false, vgcVar2, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar2);
                }
            }
        }
        return jue.a;
    }
}
