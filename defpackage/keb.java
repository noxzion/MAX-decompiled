package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profile.ProfileScreen;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes2.dex */
public final class keb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public keb(Continuation continuation, ProfileScreen profileScreen) {
        super(2, continuation);
        this.Y = profileScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        keb kebVar = (keb) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kebVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        keb kebVar = new keb(continuation, this.Y);
        kebVar.X = obj;
        return kebVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        cfb cfbVar = (cfb) this.X;
        boolean z = cfbVar instanceof xeb;
        ProfileScreen profileScreen = this.Y;
        if (z) {
            xeb xebVar = (xeb) cfbVar;
            k77[] k77VarArr = ProfileScreen.H0;
            profileScreen.getClass();
            k77[] k77VarArr2 = BottomSheetWidget.B0;
            jc3 jc3VarA = a24.a(xebVar.a, xebVar.d, 4);
            jc3VarA.f(xebVar.b);
            kc3[] kc3VarArr = (kc3[]) xebVar.c.toArray(new kc3[0]);
            jc3VarA.a((kc3[]) Arrays.copyOf(kc3VarArr, kc3VarArr.length));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
            confirmationBottomSheetE.setTargetController(profileScreen);
            rr3 parentController = profileScreen;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(profileScreen);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else if (cfbVar instanceof web) {
            CharSequence charSequenceA = ((web) cfbVar).a.a(profileScreen.getContext());
            if (charSequenceA != null) {
                hba hbaVar = new hba(profileScreen);
                hbaVar.f(yba.a);
                hbaVar.g(aca.a);
                hbaVar.i(charSequenceA);
                hbaVar.d(new x3a(21, cfbVar));
                hbaVar.j();
            }
        } else if (cfbVar instanceof yeb) {
            CharSequence charSequenceA2 = ((yeb) cfbVar).a.a(profileScreen.getContext());
            if (charSequenceA2 != null) {
                hba hbaVar2 = new hba(profileScreen);
                hbaVar2.f(new vba(zhc.v0));
                hbaVar2.i(charSequenceA2);
                hbaVar2.j();
            }
        } else if (cfbVar instanceof bfb) {
            hba hbaVar3 = new hba(profileScreen);
            bfb bfbVar = (bfb) cfbVar;
            Integer num = bfbVar.a;
            if (num != null) {
                hbaVar3.f(new vba(num.intValue()));
            }
            hbaVar3.h(bfbVar.b);
            hbaVar3.j();
        } else if (cfbVar instanceof teb) {
            String str = oyb.g;
            Context context = profileScreen.getContext();
            CharSequence charSequenceA3 = ((teb) cfbVar).a.a(profileScreen.getContext());
            if (charSequenceA3 == null) {
                charSequenceA3 = "";
            }
            oyb.R(context, charSequenceA3);
        } else if (cfbVar instanceof afb) {
            k77[] k77VarArr3 = ProfileScreen.H0;
            profileScreen.getClass();
            pfa.a(1).e(((afb) cfbVar).a).j((n7d) profileScreen.C0.T0(profileScreen, ProfileScreen.H0[9])).build().q(profileScreen);
        } else if (cfbVar instanceof zeb) {
            zeb zebVar = (zeb) cfbVar;
            Bundle bundleJ = jjd.j(new wia("profile:participant_id_for_action", new Long(zebVar.a)));
            k77[] k77VarArr4 = ProfileScreen.H0;
            b7c b7cVarM = profileScreen.p0().M(zebVar.c);
            View view = b7cVarM != null ? b7cVarM.a : null;
            if (view != null) {
                pfa.a(2).h(bundleJ).e(zebVar.b).j(view).g(dh4.c().getDisplayMetrics().density * 12.0f).build().q(profileScreen);
            }
        } else if (hhd.f(cfbVar, ueb.a)) {
            k77[] k77VarArr5 = ProfileScreen.H0;
            ((qna) profileScreen.E0.getValue()).g(new jrf(profileScreen, 1));
        } else {
            if (!(cfbVar instanceof veb)) {
                throw new NoWhenBranchMatchedException();
            }
            try {
                profileScreen.startActivityForResult(((veb) cfbVar).a, 333);
                xg9.g((xg9) profileScreen.F0.getValue(), mnc.AVATAR_PICKER_CAMERA);
            } catch (ActivityNotFoundException unused) {
                k77[] k77VarArr6 = ProfileScreen.H0;
                profileScreen.q0().z();
                udd.s(ProfileScreen.class.getName(), "failed open camera", null);
            }
        }
        return jue.a;
    }
}
