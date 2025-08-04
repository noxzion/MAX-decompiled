package defpackage;

import java.util.Collections;
import kotlin.coroutines.Continuation;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes.dex */
public final class ds2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsListSearchScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds2(Continuation continuation, ChatsListSearchScreen chatsListSearchScreen) {
        super(2, continuation);
        this.Y = chatsListSearchScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ds2) n((oq2) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ds2 ds2Var = new ds2(continuation, this.Y);
        ds2Var.X = obj;
        return ds2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i = 1;
        wx3.H(obj);
        oq2 oq2Var = (oq2) this.X;
        boolean z = oq2Var instanceof kpc;
        jue jueVar = jue.a;
        ChatsListSearchScreen chatsListSearchScreen = this.Y;
        if (z) {
            k77[] k77VarArr = ChatsListSearchScreen.N0;
            chatsListSearchScreen.p0();
            ((kpc) oq2Var).getClass();
            tt6 tt6Var = (tt6) tp2.a.getAccessor().e();
            if (tt6Var != null) {
                tt6Var.f(Collections.singleton(new st6(qt6.w0, 1)), mnc.CHATS_LIST_SEARCH_RESULT);
            }
        } else if (oq2Var instanceof med) {
            CharSequence charSequenceA = ((med) oq2Var).a.a(chatsListSearchScreen.getContext());
            if (charSequenceA == null) {
                return jueVar;
            }
            gba gbaVar = chatsListSearchScreen.M0;
            if (gbaVar != null) {
                gbaVar.a();
            }
            hba hbaVar = new hba(chatsListSearchScreen);
            hbaVar.i(charSequenceA);
            chatsListSearchScreen.M0 = hbaVar.j();
        } else if (oq2Var instanceof eed) {
            eed eedVar = (eed) oq2Var;
            k77[] k77VarArr2 = ChatsListSearchScreen.N0;
            chatsListSearchScreen.getClass();
            k77[] k77VarArr3 = BottomSheetWidget.B0;
            jc3 jc3VarA = a24.a(eedVar.b, jjd.j(new wia("selected.chatId.Action", Long.valueOf(eedVar.a))), 4);
            jc3VarA.f(eedVar.c);
            eedVar.d.forEach(new fh2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 2), i));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
            confirmationBottomSheetE.setTargetController(chatsListSearchScreen);
            rr3 parentController = chatsListSearchScreen;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(chatsListSearchScreen);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        }
        return jueVar;
    }
}
