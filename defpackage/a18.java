package defpackage;

import android.content.res.Resources;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes.dex */
public final class a18 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaBarWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a18(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        a18 a18Var = (a18) n((ez7) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        a18Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a18 a18Var = new a18(continuation, this.Y);
        a18Var.X = obj;
        return a18Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) throws Resources.NotFoundException {
        int i = 1;
        wx3.H(obj);
        ez7 ez7Var = (ez7) this.X;
        boolean z = ez7Var instanceof yy7;
        MediaBarWidget mediaBarWidget = this.Y;
        if (z) {
            k77[] k77VarArr = MediaBarWidget.h1;
            mediaBarWidget.v0().setText(mediaBarWidget.X.f.k);
            mediaBarWidget.C0((jxc) mediaBarWidget.A0().J0.a.getValue());
            boolean z2 = ((Boolean) mediaBarWidget.A0().H0.a.getValue()).booleanValue() || mediaBarWidget.A0().s();
            mediaBarWidget.v0().setVisibility(z2 ? 0 : 8);
            k77 k77Var = MediaBarWidget.h1[16];
            ((az1) mediaBarWidget.T0.getValue()).setVisibility(z2 ^ true ? 0 : 8);
            mediaBarWidget.D0((qz) mediaBarWidget.A0().w0.getValue());
            z0b z0bVarW0 = mediaBarWidget.w0();
            if (!z0bVarW0.isLaidOut() || z0bVarW0.isLayoutRequested()) {
                z0bVarW0.addOnLayoutChangeListener(new d18(mediaBarWidget, i));
            } else if (mediaBarWidget.A0().s()) {
                mediaBarWidget.w0().k();
            } else {
                mediaBarWidget.w0().setHalfScreen(null);
            }
            xg9.g(mediaBarWidget.o, mnc.CHAT_ATTACH_PICKER);
        } else if (ez7Var instanceof vy7) {
            if (((vy7) ez7Var).a) {
                k77[] k77VarArr2 = MediaBarWidget.h1;
                mediaBarWidget.v0().setText(null);
            }
            k77[] k77VarArr3 = MediaBarWidget.h1;
            mediaBarWidget.w0().j(true);
        } else if (ez7Var instanceof wy7) {
            k77[] k77VarArr4 = MediaBarWidget.h1;
            mediaBarWidget.v0().e(false);
        } else if (ez7Var instanceof zy7) {
            k77[] k77VarArr5 = MediaBarWidget.h1;
            mediaBarWidget.getClass();
            k77[] k77VarArr6 = BottomSheetWidget.B0;
            jc3 jc3VarC = rf0.c(k2a.B, 6, null);
            jc3VarC.a(new kc3(1, new hge(k2a.z), 1, false));
            jc3VarC.a(new kc3(2, new hge(k2a.A), 2, false));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
            confirmationBottomSheetE.setTargetController(mediaBarWidget);
            rr3 parentController = mediaBarWidget;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(mediaBarWidget);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else if (ez7Var instanceof uy7) {
            k77[] k77VarArr7 = MediaBarWidget.h1;
            taf.o(mediaBarWidget.t0().o, u46.a);
        } else if (ez7Var instanceof xy7) {
            k77[] k77VarArr8 = MediaBarWidget.h1;
            f56 f56VarT0 = mediaBarWidget.t0();
            qwc qwcVar = ((xy7) ez7Var).a;
            f56VarT0.getClass();
            taf.o(f56VarT0.o, new w46(qwcVar));
        } else if (ez7Var instanceof bz7) {
            bz7 bz7Var = (bz7) ez7Var;
            tk7 tk7VarN = kjd.N(bz7Var.a.a);
            k77[] k77VarArr9 = MediaBarWidget.h1;
            mediaBarWidget.B0(tk7VarN, bz7Var.b, "SELECTED_MEDIA_ALBUM");
        } else if (ez7Var instanceof cz7) {
            MediaBarWidget.l0(mediaBarWidget, i2a.k, k2a.V);
        } else if (ez7Var instanceof az7) {
            MediaBarWidget.l0(mediaBarWidget, i2a.j, k2a.U);
        } else {
            if (!(ez7Var instanceof dz7)) {
                throw new NoWhenBranchMatchedException();
            }
            MediaBarWidget.m0(mediaBarWidget, ((dz7) ez7Var).a);
        }
        return jue.a;
    }
}
