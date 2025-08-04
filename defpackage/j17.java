package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.inviteactions.invitebyphone.InviteByPhoneScreen;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class j17 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InviteByPhoneScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j17(Continuation continuation, InviteByPhoneScreen inviteByPhoneScreen) {
        super(2, continuation);
        this.Y = inviteByPhoneScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        j17 j17Var = (j17) n((f17) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        j17Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j17 j17Var = new j17(continuation, this.Y);
        j17Var.X = obj;
        return j17Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [rr3] */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [rr3] */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        f17 f17Var = (f17) this.X;
        k77[] k77VarArr = InviteByPhoneScreen.F0;
        InviteByPhoneScreen inviteByPhoneScreen = this.Y;
        OneMeButton oneMeButtonM0 = inviteByPhoneScreen.m0();
        oneMeButtonM0.setProgressEnabled(false);
        oneMeButtonM0.setClickable(true);
        if (f17Var instanceof b17) {
            InviteByPhoneScreen.l0(inviteByPhoneScreen, ((b17) f17Var).a.a(inviteByPhoneScreen.getContext()));
        } else {
            if (f17Var instanceof c17) {
                c17 c17Var = (c17) f17Var;
                mge mgeVar = c17Var.a;
                inviteByPhoneScreen.a.getClass();
                CharSequence charSequenceA = mgeVar.a(inviteByPhoneScreen.getContext());
                if (charSequenceA != null) {
                    mge mgeVar2 = c17Var.b;
                    CharSequence charSequenceA2 = mgeVar2 != null ? mgeVar2.a(inviteByPhoneScreen.getContext()) : null;
                    hba hbaVar = new hba(inviteByPhoneScreen);
                    hbaVar.i(charSequenceA);
                    hbaVar.b(charSequenceA2);
                    hbaVar.e(1);
                    hbaVar.j();
                }
            } else if (f17Var instanceof d17) {
                k77[] k77VarArr2 = BottomSheetWidget.B0;
                jc3 jc3VarC = rf0.c(v5a.d, 6, null);
                jc3VarC.f(new hge(v5a.c));
                jc3VarC.d(u5a.b, new hge(v5a.b));
                jc3VarC.d(u5a.a, new hge(v5a.a));
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
                confirmationBottomSheetE.setTargetController(inviteByPhoneScreen);
                ?? parentController = inviteByPhoneScreen;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                confirmationBottomSheetE.y0(inviteByPhoneScreen);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                }
            } else if (f17Var instanceof e17) {
                k77[] k77VarArr3 = BottomSheetWidget.B0;
                jc3 jc3VarC2 = rf0.c(i9a.c, 6, null);
                jc3VarC2.f(new hge(i9a.b));
                jc3VarC2.d(h9a.d, new hge(i9a.a));
                ConfirmationBottomSheet confirmationBottomSheetE2 = jc3VarC2.e();
                confirmationBottomSheetE2.setTargetController(inviteByPhoneScreen);
                ?? parentController2 = inviteByPhoneScreen;
                while (parentController2.getParentController() != null) {
                    parentController2 = parentController2.getParentController();
                }
                ygc ygcVar2 = parentController2 instanceof ygc ? (ygc) parentController2 : null;
                sgc sgcVarS2 = ygcVar2 != null ? ygcVar2.S() : null;
                confirmationBottomSheetE2.y0(inviteByPhoneScreen);
                if (sgcVarS2 != null) {
                    vgc vgcVar2 = new vgc(confirmationBottomSheetE2, null, null, null, false, -1);
                    rf0.k(false, vgcVar2, true, "BottomSheetWidget");
                    sgcVarS2.G(vgcVar2);
                }
            } else {
                if (f17Var != null) {
                    throw new NoWhenBranchMatchedException();
                }
                InviteByPhoneScreen.l0(inviteByPhoneScreen, null);
            }
        }
        return jue.a;
    }
}
