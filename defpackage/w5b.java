package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.widget.ImageView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import org.apache.http.protocol.HTTP;

/* loaded from: classes2.dex */
public final class w5b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileChangeLinkScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5b(Continuation continuation, ProfileChangeLinkScreen profileChangeLinkScreen) {
        super(2, continuation);
        this.Y = profileChangeLinkScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((w5b) n((g6b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        w5b w5bVar = new w5b(continuation, this.Y);
        w5bVar.X = obj;
        return w5bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        CharSequence charSequenceA;
        wx3.H(obj);
        g6b g6bVar = (g6b) this.X;
        boolean z = g6bVar instanceof e6b;
        jue jueVar = jue.a;
        ProfileChangeLinkScreen profileChangeLinkScreen = this.Y;
        if (z) {
            bm3.p(profileChangeLinkScreen);
            pfa.a(1).e(((e6b) g6bVar).b).j((ImageView) profileChangeLinkScreen.Z.T0(profileChangeLinkScreen, ProfileChangeLinkScreen.z0[2])).build().q(profileChangeLinkScreen);
        } else {
            if (g6bVar instanceof f6b) {
                f6b f6bVar = (f6b) g6bVar;
                mge mgeVar = f6bVar.b;
                if (mgeVar == null || (charSequenceA = mgeVar.a(profileChangeLinkScreen.getContext())) == null) {
                    return jueVar;
                }
                mge mgeVar2 = f6bVar.c;
                CharSequence charSequenceA2 = mgeVar2 != null ? mgeVar2.a(profileChangeLinkScreen.getContext()) : null;
                hba hbaVar = new hba(profileChangeLinkScreen);
                hbaVar.i(charSequenceA);
                hbaVar.b(charSequenceA2);
                hbaVar.e(f6bVar.d ? 1 : 2);
                hbaVar.c(new pba(0, ProfileChangeLinkScreen.l0(profileChangeLinkScreen).getVisibility() == 0 ? (a24.X(12 * dh4.c().getDisplayMetrics().density) * 2) + ProfileChangeLinkScreen.l0(profileChangeLinkScreen).getMeasuredHeight() : 0, 3));
                Integer num = f6bVar.e;
                hbaVar.f(num != null ? new vba(num.intValue()) : wba.a);
                hbaVar.j();
            } else if (g6bVar instanceof c6b) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", ((c6b) g6bVar).b.a(profileChangeLinkScreen.getContext()));
                intent.setType(HTTP.PLAIN_TEXT_TYPE);
                s8b.c.P1().b(":chats/share", jjd.j(new wia("ru.ok.tamtam.extra.DATA", intent), new wia("ru.ok.tamtam.extra.SHARE_TITLE", d8.u(profileChangeLinkScreen.getContext(), i8a.Q1)), new wia("tag", ProfileChangeLinkScreen.class.getName())));
            } else if (g6bVar instanceof z5b) {
                ((ClipboardManager) profileChangeLinkScreen.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Copied Text", ((z5b) g6bVar).b));
            } else if (g6bVar instanceof d6b) {
                k77[] k77VarArr = BottomSheetWidget.B0;
                d6b d6bVar = (d6b) g6bVar;
                jc3 jc3VarA = a24.a(d6bVar.b, null, 6);
                jc3VarA.f(d6bVar.c);
                d6bVar.d.forEach(new fh2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 8), 7));
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
                confirmationBottomSheetE.setTargetController(profileChangeLinkScreen);
                rr3 parentController = profileChangeLinkScreen;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                confirmationBottomSheetE.y0(profileChangeLinkScreen);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                }
            } else if (g6bVar instanceof a6b) {
                String str = oyb.g;
                Context context = profileChangeLinkScreen.getContext();
                CharSequence charSequenceA3 = ((a6b) g6bVar).b.a(profileChangeLinkScreen.getContext());
                if (charSequenceA3 == null) {
                    charSequenceA3 = "";
                }
                oyb.R(context, charSequenceA3);
            } else {
                if (!(g6bVar instanceof b6b)) {
                    throw new NoWhenBranchMatchedException();
                }
                s8b.c.P1().e(new r8b(0, new e98(profileChangeLinkScreen, g6bVar, 23)));
            }
        }
        return jueVar;
    }
}
