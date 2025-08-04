package defpackage;

import android.widget.ImageView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.invite.ProfileInviteScreen;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes2.dex */
public final class dbb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileInviteScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbb(ProfileInviteScreen profileInviteScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = profileInviteScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dbb) n((abb) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dbb dbbVar = new dbb(this.Y, continuation);
        dbbVar.X = obj;
        return dbbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        abb abbVar = (abb) this.X;
        boolean z = abbVar instanceof zab;
        jue jueVar = jue.a;
        ProfileInviteScreen profileInviteScreen = this.Y;
        if (z) {
            zab zabVar = (zab) abbVar;
            CharSequence charSequenceA = zabVar.a.a(profileInviteScreen.getContext());
            if (charSequenceA == null) {
                return jueVar;
            }
            hba hbaVar = new hba(profileInviteScreen);
            hbaVar.f(new vba(zabVar.b));
            hbaVar.i(charSequenceA);
            hbaVar.j();
        } else if (abbVar instanceof wab) {
            hhd.q(profileInviteScreen.getContext(), ((wab) abbVar).a);
        } else if (abbVar instanceof yab) {
            mq3 mq3VarE = pfa.a(1).e(((yab) abbVar).a);
            k77[] k77VarArr = ProfileInviteScreen.Y;
            profileInviteScreen.getClass();
            mq3VarE.j((ImageView) profileInviteScreen.X.T0(profileInviteScreen, ProfileInviteScreen.Y[0])).build().q(profileInviteScreen);
        } else {
            if (!(abbVar instanceof xab)) {
                throw new NoWhenBranchMatchedException();
            }
            k77[] k77VarArr2 = BottomSheetWidget.B0;
            xab xabVar = (xab) abbVar;
            jc3 jc3VarA = a24.a(xabVar.a, null, 6);
            jc3VarA.f(xabVar.b);
            xabVar.c.forEach(new fh2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 11), 9));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
            confirmationBottomSheetE.setTargetController(profileInviteScreen);
            rr3 parentController = profileInviteScreen;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(profileInviteScreen);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        }
        return jueVar;
    }
}
