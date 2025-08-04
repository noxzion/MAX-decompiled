package defpackage;

import java.util.Collections;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes.dex */
public final class yk2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yk2 yk2Var = (yk2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yk2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yk2 yk2Var = new yk2(continuation, this.Y);
        yk2Var.X = obj;
        return yk2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        tt6 tt6Var;
        final int i = 1;
        final int i2 = 0;
        wx3.H(obj);
        fm2 fm2Var = (fm2) this.X;
        boolean z = fm2Var instanceof cm2;
        ChatScreen chatScreen = this.Y;
        if (z) {
            cm2 cm2Var = (cm2) fm2Var;
            List list = cm2Var.a;
            k77[] k77VarArr = ChatScreen.n1;
            chatScreen.getClass();
            pfa.a(1).e(list).h(cm2Var.b).j(cm2Var.c).b().build().q(chatScreen);
        } else if (fm2Var instanceof em2) {
            final em2 em2Var = (em2) fm2Var;
            chatScreen.Y.e(gq1.CHAT_HEAD, false);
            if (em2Var.a != 0) {
                chatScreen.z0().l(em2Var.a, false, new s16() { // from class: jk2
                    @Override // defpackage.s16
                    public final Object invoke() {
                        jue jueVar = jue.a;
                        em2 em2Var2 = em2Var;
                        switch (i2) {
                            case 0:
                                k77[] k77VarArr2 = ChatScreen.n1;
                                ul2.c.Z1(em2Var2.a, false);
                                break;
                            case 1:
                                k77[] k77VarArr3 = ChatScreen.n1;
                                ul2.c.P1().b(":call-join-link?link=".concat(em2Var2.c), null);
                                break;
                            default:
                                k77[] k77VarArr4 = ChatScreen.n1;
                                ul2.c.P1().b(wn6.k(new StringBuilder(":call-chat?chat_id="), em2Var2.b, "&video_enabled=false"), null);
                                break;
                        }
                        return jueVar;
                    }
                });
            } else {
                String str = em2Var.c;
                if (!(str == null || str.length() == 0)) {
                    we1 we1VarZ0 = chatScreen.z0();
                    if (str == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    we1VarZ0.j(str, true, false, false, new s16() { // from class: jk2
                        @Override // defpackage.s16
                        public final Object invoke() {
                            jue jueVar = jue.a;
                            em2 em2Var2 = em2Var;
                            switch (i) {
                                case 0:
                                    k77[] k77VarArr2 = ChatScreen.n1;
                                    ul2.c.Z1(em2Var2.a, false);
                                    break;
                                case 1:
                                    k77[] k77VarArr3 = ChatScreen.n1;
                                    ul2.c.P1().b(":call-join-link?link=".concat(em2Var2.c), null);
                                    break;
                                default:
                                    k77[] k77VarArr4 = ChatScreen.n1;
                                    ul2.c.P1().b(wn6.k(new StringBuilder(":call-chat?chat_id="), em2Var2.b, "&video_enabled=false"), null);
                                    break;
                            }
                            return jueVar;
                        }
                    });
                } else {
                    long j = em2Var.b;
                    if (j != 0) {
                        final int i3 = 2;
                        chatScreen.z0().i(j, false, new s16() { // from class: jk2
                            @Override // defpackage.s16
                            public final Object invoke() {
                                jue jueVar = jue.a;
                                em2 em2Var2 = em2Var;
                                switch (i3) {
                                    case 0:
                                        k77[] k77VarArr2 = ChatScreen.n1;
                                        ul2.c.Z1(em2Var2.a, false);
                                        break;
                                    case 1:
                                        k77[] k77VarArr3 = ChatScreen.n1;
                                        ul2.c.P1().b(":call-join-link?link=".concat(em2Var2.c), null);
                                        break;
                                    default:
                                        k77[] k77VarArr4 = ChatScreen.n1;
                                        ul2.c.P1().b(wn6.k(new StringBuilder(":call-chat?chat_id="), em2Var2.b, "&video_enabled=false"), null);
                                        break;
                                }
                                return jueVar;
                            }
                        });
                    }
                }
            }
        } else if (fm2Var instanceof dm2) {
            dm2 dm2Var = (dm2) fm2Var;
            ChatScreen.P0(this.Y, new Integer(dm2Var.a), null, dm2Var.b, dm2Var.c, 2);
        } else {
            if (fm2Var instanceof am2) {
                k77[] k77VarArr2 = BottomSheetWidget.B0;
                am2 am2Var = (am2) fm2Var;
                jc3 jc3VarA = a24.a(am2Var.a, null, 6);
                am2Var.b.forEach(new nl2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 1), 0));
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
                confirmationBottomSheetE.setTargetController(chatScreen);
                rr3 parentController = chatScreen;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                confirmationBottomSheetE.y0(chatScreen);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                }
            } else if (fm2Var instanceof bm2) {
                bm2 bm2Var = (bm2) fm2Var;
                k77[] k77VarArr3 = ChatScreen.n1;
                MessageWriteWidget messageWriteWidgetC0 = chatScreen.C0();
                if (messageWriteWidgetC0 != null) {
                    CharSequence charSequence = bm2Var.a;
                    messageWriteWidgetC0.p0().setText(charSequence);
                    if (charSequence != null && charSequence.length() != 0) {
                        messageWriteWidgetC0.p0().h(charSequence.length());
                    }
                }
                ((e3e) chatScreen.J0.getValue()).r(bm2Var.a);
                Long l = bm2Var.b;
                if (l != null) {
                    chatScreen.B0().D(l);
                } else {
                    Long l2 = bm2Var.c;
                    if (l2 != null) {
                        nu8.C(chatScreen.B0(), l2, null, null, 6);
                    }
                }
            } else if (fm2Var instanceof yl2) {
                yl2 yl2Var = (yl2) fm2Var;
                int i4 = yl2Var.a;
                k77[] k77VarArr4 = ChatScreen.n1;
                chatScreen.B0().D(null);
                if (!yl2Var.c) {
                    chatScreen.B0().s();
                }
                chatScreen.D0().q(null);
                t97 t97Var = chatScreen.k1;
                tt6 tt6Var2 = (tt6) t97Var.getValue();
                if (tt6Var2 != null) {
                    tt6Var2.f(Collections.singleton(new st6(qt6.b, i4)), mnc.CHAT);
                }
                gv5 gv5Var = yl2Var.b;
                if (gv5Var != null && (tt6Var = (tt6) t97Var.getValue()) != null) {
                    tt6Var.f(gv5Var.a, gv5Var.b);
                }
            } else if (fm2Var instanceof wl2) {
                k77[] k77VarArr5 = ChatScreen.n1;
                chatScreen.B0().s();
                if (!((wl2) fm2Var).a) {
                    chatScreen.getRouter().C();
                }
            } else {
                if (!hhd.f(fm2Var, zl2.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                k77[] k77VarArr6 = ChatScreen.n1;
                chatScreen.F0().r(true);
            }
        }
        return jue.a;
    }
}
