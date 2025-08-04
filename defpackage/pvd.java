package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.stickerssettings.stickersscreen.StickersScreen;

/* loaded from: classes2.dex */
public final class pvd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ StickersScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pvd(Continuation continuation, StickersScreen stickersScreen) {
        super(2, continuation);
        this.Y = stickersScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pvd pvdVar = (pvd) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pvdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pvd pvdVar = new pvd(continuation, this.Y);
        pvdVar.X = obj;
        return pvdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        q6d q6dVar = (q6d) this.X;
        k77[] k77VarArr = StickersScreen.z0;
        StickersScreen stickersScreen = this.Y;
        stickersScreen.getClass();
        if (q6dVar instanceof n6d) {
            n6d n6dVar = (n6d) q6dVar;
            k77[] k77VarArr2 = BottomSheetWidget.B0;
            jc3 jc3VarA = a24.a(n6dVar.a, null, 6);
            jc3VarA.f(n6dVar.b);
            n6dVar.c.forEach(new fh2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 12), 10));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
            confirmationBottomSheetE.setTargetController(stickersScreen);
            rr3 parentController = stickersScreen;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(stickersScreen);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else if (q6dVar instanceof p6d) {
            hba hbaVar = new hba(stickersScreen);
            p6d p6dVar = (p6d) q6dVar;
            hbaVar.f(new vba(p6dVar.a));
            CharSequence charSequenceA = p6dVar.b.a(stickersScreen.getContext());
            if (charSequenceA == null) {
                charSequenceA = "";
            }
            hbaVar.i(charSequenceA);
            hbaVar.j();
        }
        return jue.a;
    }
}
