package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.media.ChatMediaListWidget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes2.dex */
public final class tc2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc2(Continuation continuation, ChatMediaListWidget chatMediaListWidget) {
        super(2, continuation);
        this.Y = chatMediaListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws IOException {
        tc2 tc2Var = (tc2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tc2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        tc2 tc2Var = new tc2(continuation, this.Y);
        tc2Var.X = obj;
        return tc2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) throws IOException {
        wx3.H(obj);
        qd2 qd2Var = (qd2) this.X;
        if (qd2Var instanceof jd2) {
            kdb kdbVar = kdb.c;
            jd2 jd2Var = (jd2) qd2Var;
            long j = jd2Var.b;
            d34 d34VarP1 = kdbVar.P1();
            StringBuilder sbK = hr1.k(j, ":attach/viewer?chat_id=", "&attach_id=");
            sbK.append(jd2Var.d);
            sbK.append("&msg_id=");
            sbK.append(jd2Var.c);
            sbK.append("&single=");
            sbK.append(jd2Var.e);
            sbK.append("&desc=true");
            d34VarP1.b(sbK.toString(), null);
        } else if (qd2Var instanceof kd2) {
            kdb kdbVar2 = kdb.c;
            kd2 kd2Var = (kd2) qd2Var;
            Parcelable parcelable = kd2Var.b;
            kdbVar2.getClass();
            Bundle bundleJ = jjd.j(new wia("message", parcelable));
            kdbVar2.P1().b(":attach/fullscreen?attachment_id=" + kd2Var.c + "&single_attach=" + kd2Var.d + "&desc_order=true", bundleJ);
        } else {
            boolean z = qd2Var instanceof ld2;
            ChatMediaListWidget chatMediaListWidget = this.Y;
            if (z) {
                swb.G(chatMediaListWidget.getContext(), ((ld2) qd2Var).b);
            } else if (qd2Var instanceof md2) {
                kdb kdbVar3 = kdb.c;
                md2 md2Var = (md2) qd2Var;
                long j2 = md2Var.b;
                d34 d34VarP12 = kdbVar3.P1();
                StringBuilder sbK2 = hr1.k(j2, ":chats?id=", "&type=local&message_id=");
                sbK2.append(md2Var.c);
                d34VarP12.b(sbK2.toString(), null);
            } else if (qd2Var instanceof od2) {
                swb.O(chatMediaListWidget.getContext(), ((od2) qd2Var).b);
            } else if (qd2Var instanceof hd2) {
                hhd.q(chatMediaListWidget.getContext(), ((hd2) qd2Var).b);
            } else if (qd2Var instanceof nd2) {
                kdb kdbVar4 = kdb.c;
                nd2 nd2Var = (nd2) qd2Var;
                Long l = nd2Var.b;
                List listSingletonList = Collections.singletonList(new Long(nd2Var.c));
                if (l != null) {
                    kdbVar4.P1().b(":chats/forward?messages_ids=" + o23.c0(listSingletonList, ",", null, null, null, 62) + "&attach_id=" + l + "&is_forward_attach=" + nd2Var.d, null);
                } else {
                    kdbVar4.P1().b(":chats/forward?messages_ids=".concat(o23.c0(listSingletonList, ",", null, null, null, 62)), null);
                }
            } else if (qd2Var instanceof id2) {
                try {
                    chatMediaListWidget.getContext().startActivity(((id2) qd2Var).b);
                } catch (Exception unused) {
                    id2 id2Var = (id2) qd2Var;
                    id2Var.b.setDataAndType(id2Var.c, "*/*");
                    chatMediaListWidget.getContext().startActivity(id2Var.b);
                }
            } else {
                if (!(qd2Var instanceof pd2)) {
                    throw new NoWhenBranchMatchedException();
                }
                k77[] k77VarArr = BottomSheetWidget.B0;
                pd2 pd2Var = (pd2) qd2Var;
                mge mgeVar = pd2Var.c;
                rh8 rh8Var = pd2Var.b;
                jc3 jc3VarA = a24.a(mgeVar, jjd.j(new wia("selected_message_id", new Long(rh8Var.j())), new wia("selected_attach_id", new Long(rh8Var.h()))), 4);
                jc3VarA.f(pd2Var.d);
                Iterator it = pd2Var.e.iterator();
                while (it.hasNext()) {
                    jc3VarA.a((kc3) it.next());
                }
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
                confirmationBottomSheetE.setTargetController(chatMediaListWidget);
                rr3 parentController = chatMediaListWidget;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                confirmationBottomSheetE.y0(chatMediaListWidget);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                }
            }
        }
        return jue.a;
    }
}
