package defpackage;

import android.view.View;
import java.util.Collections;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes2.dex */
public final class o09 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessagesListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o09(Continuation continuation, MessagesListWidget messagesListWidget) {
        super(2, continuation);
        this.Y = messagesListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        o09 o09Var = (o09) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        o09Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        o09 o09Var = new o09(continuation, this.Y);
        o09Var.X = obj;
        return o09Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [rr3] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [rr3] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        sgc sgcVarS;
        wx3.H(obj);
        zw8 zw8Var = (zw8) this.X;
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = this.Y;
        messagesListWidget.getClass();
        if (zw8Var instanceof ded) {
            ded dedVar = (ded) zw8Var;
            k77[] k77VarArr2 = BottomSheetWidget.B0;
            jc3 jc3VarA = a24.a(dedVar.b, jjd.j(new wia("selected.messageIds.Action", o23.t0(dedVar.a))), 4);
            jc3VarA.f(dedVar.c);
            dedVar.d.forEach(new fh2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 6), 6));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
            confirmationBottomSheetE.setTargetController(messagesListWidget);
            ?? parentController = messagesListWidget;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(messagesListWidget);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else if (zw8Var instanceof jed) {
            jed jedVar = (jed) zw8Var;
            k77[] k77VarArr3 = BottomSheetWidget.B0;
            jc3 jc3VarA2 = a24.a(jedVar.e, jjd.j(new wia("selected.messageIds.Action", new long[]{jedVar.a}), new wia("bot.shareContact.confirm.keyboardId", jedVar.b), new wia("bot.shareContact.confirm.button", jedVar.d), new wia("bot.shareContact.confirm.buttonPosition", jedVar.c)), 4);
            jc3VarA2.f(jedVar.f);
            jedVar.g.forEach(new fh2(new hh2(1, jc3VarA2, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 7), 5));
            ConfirmationBottomSheet confirmationBottomSheetE2 = jc3VarA2.e();
            confirmationBottomSheetE2.setTargetController(messagesListWidget);
            ?? parentController2 = messagesListWidget;
            while (parentController2.getParentController() != null) {
                parentController2 = parentController2.getParentController();
            }
            ygc ygcVar2 = parentController2 instanceof ygc ? (ygc) parentController2 : null;
            sgcVarS = ygcVar2 != null ? ygcVar2.S() : null;
            confirmationBottomSheetE2.y0(messagesListWidget);
            if (sgcVarS != null) {
                vgc vgcVar2 = new vgc(confirmationBottomSheetE2, null, null, null, false, -1);
                rf0.k(false, vgcVar2, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar2);
            }
        } else if (zw8Var instanceof ied) {
            nx8 nx8VarR0 = messagesListWidget.r0();
            long j = ((ied) zw8Var).a;
            nx8VarR0.getClass();
            taf.o(nx8VarR0.x0, new lx8(j));
        } else if (zw8Var instanceof fed) {
            nx8 nx8VarR02 = messagesListWidget.r0();
            long j2 = ((fed) zw8Var).a;
            nx8VarR02.getClass();
            taf.o(nx8VarR02.x0, new kx8(j2));
        } else if (zw8Var instanceof ked) {
            ked kedVar = (ked) zw8Var;
            CharSequence charSequenceA = kedVar.a.a(messagesListWidget.getContext());
            if (charSequenceA != null) {
                hba hbaVar = new hba(messagesListWidget);
                hbaVar.i(charSequenceA);
                hbaVar.a(kedVar.c);
                hbaVar.f(new vba(kedVar.b));
                hbaVar.j();
            }
        } else if (zw8Var instanceof qr8) {
            tt6 tt6Var = (tt6) xv8.a.getAccessor().e();
            if (tt6Var != null) {
                tt6Var.f(Collections.singleton(new st6(qt6.w0, 1)), mnc.CHAT);
            }
        } else if (zw8Var instanceof ba) {
            vzb vzbVar = messagesListWidget.a1;
            if (vzbVar != null) {
                ba baVar = (ba) zw8Var;
                vzbVar.e(baVar.c, baVar.a, baVar.b);
            }
        } else {
            if (!hhd.f(zw8Var, rma.a)) {
                throw new NoWhenBranchMatchedException();
            }
            View view = messagesListWidget.getView();
            if (view != null) {
                lp.K(view, ie6.CONFIRM);
            }
        }
        return jue.a;
    }
}
