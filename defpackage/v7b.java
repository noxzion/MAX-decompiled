package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes2.dex */
public final class v7b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileEditAdminPermissionsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7b(Continuation continuation, ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget) {
        super(2, continuation);
        this.Y = profileEditAdminPermissionsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        v7b v7bVar = (v7b) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        v7bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        v7b v7bVar = new v7b(continuation, this.Y);
        v7bVar.X = obj;
        return v7bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        v6b v6bVar = (v6b) this.X;
        boolean z = v6bVar instanceof t6b;
        ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget = this.Y;
        if (z) {
            bm3.p(profileEditAdminPermissionsWidget);
            k77[] k77VarArr = BottomSheetWidget.B0;
            t6b t6bVar = (t6b) v6bVar;
            jc3 jc3VarA = a24.a(t6bVar.a, null, 6);
            jc3VarA.f(t6bVar.b);
            t6bVar.c.forEach(new nl2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 9), 1));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
            confirmationBottomSheetE.setTargetController(profileEditAdminPermissionsWidget);
            rr3 parentController = profileEditAdminPermissionsWidget;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(profileEditAdminPermissionsWidget);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else {
            if (!(v6bVar instanceof u6b)) {
                throw new NoWhenBranchMatchedException();
            }
            gba gbaVar = profileEditAdminPermissionsWidget.A0;
            if (gbaVar != null) {
                gbaVar.a();
            }
            hba hbaVar = new hba(profileEditAdminPermissionsWidget);
            u6b u6bVar = (u6b) v6bVar;
            hbaVar.h(u6bVar.a);
            Integer num = u6bVar.b;
            if (num != null) {
                hbaVar.f(new vba(num.intValue()));
            }
            profileEditAdminPermissionsWidget.A0 = hbaVar.j();
        }
        return jue.a;
    }
}
