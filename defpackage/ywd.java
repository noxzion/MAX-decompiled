package defpackage;

import android.content.Intent;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.stickerssettings.StickersSettingsScreen;
import org.apache.http.protocol.HTTP;

/* loaded from: classes2.dex */
public final class ywd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ StickersSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ywd(Continuation continuation, StickersSettingsScreen stickersSettingsScreen) {
        super(2, continuation);
        this.Y = stickersSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ywd ywdVar = (ywd) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ywdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ywd ywdVar = new ywd(continuation, this.Y);
        ywdVar.X = obj;
        return ywdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        q6d q6dVar = (q6d) this.X;
        k77[] k77VarArr = StickersSettingsScreen.Y;
        StickersSettingsScreen stickersSettingsScreen = this.Y;
        stickersSettingsScreen.getClass();
        if (q6dVar instanceof o6d) {
            pfa.a(2).e(((o6d) q6dVar).a).k().build().q(stickersSettingsScreen);
        } else {
            if (q6dVar instanceof l6d) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", ((l6d) q6dVar).a);
                intent.setType(HTTP.PLAIN_TEXT_TYPE);
                vgc vgcVar = (vgc) o23.f0(stickersSettingsScreen.getRouter().e());
                vwd.c.Z1(intent, vgcVar != null ? vgcVar.b : null);
            } else if (q6dVar instanceof m6d) {
                String str = oyb.g;
                oyb.R(stickersSettingsScreen.getContext(), ((m6d) q6dVar).a);
            } else if (q6dVar instanceof n6d) {
                n6d n6dVar = (n6d) q6dVar;
                k77[] k77VarArr2 = BottomSheetWidget.B0;
                jc3 jc3VarA = a24.a(n6dVar.a, null, 6);
                jc3VarA.f(n6dVar.b);
                n6dVar.c.forEach(new fh2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 13), 11));
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
                confirmationBottomSheetE.setTargetController(stickersSettingsScreen);
                rr3 parentController = stickersSettingsScreen;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                confirmationBottomSheetE.y0(stickersSettingsScreen);
                if (sgcVarS != null) {
                    vgc vgcVar2 = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                    rf0.k(false, vgcVar2, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar2);
                }
            } else {
                if (!(q6dVar instanceof p6d)) {
                    throw new NoWhenBranchMatchedException();
                }
                hba hbaVar = new hba(stickersSettingsScreen);
                p6d p6dVar = (p6d) q6dVar;
                hbaVar.f(new vba(p6dVar.a));
                CharSequence charSequenceA = p6dVar.b.a(stickersSettingsScreen.getContext());
                if (charSequenceA == null) {
                    charSequenceA = "";
                }
                hbaVar.i(charSequenceA);
                hbaVar.j();
            }
        }
        return jue.a;
    }
}
