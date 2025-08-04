package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class j4c extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ RecordControlsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4c(Continuation continuation, RecordControlsWidget recordControlsWidget) {
        super(2, continuation);
        this.Y = recordControlsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        j4c j4cVar = (j4c) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        j4cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j4c j4cVar = new j4c(continuation, this.Y);
        j4cVar.X = obj;
        return j4cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        l3c l3cVar = (l3c) this.X;
        boolean zF = hhd.f(l3cVar, j3c.a);
        RecordControlsWidget recordControlsWidget = this.Y;
        if (zF) {
            k77[] k77VarArr = RecordControlsWidget.m1;
            qna qnaVar = (qna) recordControlsWidget.o.getValue();
            String[] strArr = qna.h;
            boolean zB = qnaVar.b(strArr);
            t97 t97Var = recordControlsWidget.o;
            if (!zB) {
                qna qnaVar2 = (qna) t97Var.getValue();
                jrf jrfVar = new jrf(recordControlsWidget, 1);
                int i = baa.c;
                qnaVar2.getClass();
                int i2 = iub.permissions_audio_title;
                int i3 = baa.g;
                if (qna.i(jrfVar, strArr)) {
                    jrfVar.c(strArr, 160, i2, i, i3);
                } else {
                    qnaVar2.f(jrfVar, strArr, 160);
                }
            }
            if (!((qna) t97Var.getValue()).b(qna.l)) {
                ((qna) t97Var.getValue()).h(new jrf(recordControlsWidget, 1));
            }
        } else {
            if (!hhd.f(l3cVar, k3c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            k77[] k77VarArr2 = RecordControlsWidget.m1;
            recordControlsWidget.getClass();
            k77[] k77VarArr3 = BottomSheetWidget.B0;
            jc3 jc3VarC = rf0.c(z9a.d, 6, null);
            jc3VarC.f(new hge(z9a.c));
            jc3VarC.a(new kc3(1, new hge(z9a.a), 3, false));
            jc3VarC.a(new kc3(2, new hge(z9a.b), 2, false));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
            confirmationBottomSheetE.setTargetController(recordControlsWidget);
            rr3 parentController = recordControlsWidget;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(recordControlsWidget);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        }
        return jue.a;
    }
}
