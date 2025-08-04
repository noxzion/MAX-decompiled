package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.startconversation.StartConversationScreen;
import ru.ok.android.externcalls.sdk.feature.ConversationFeatureManager;

/* loaded from: classes.dex */
public final class f5c extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Object Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5c(p46 p46Var, ewc ewcVar, Continuation continuation) {
        super(3, continuation);
        this.X = 3;
        this.Z = p46Var;
        this.w0 = ewcVar;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                f5c f5cVar = new f5c((h5c) this.w0, (Continuation) obj3, 0);
                f5cVar.Y = (bka) obj;
                f5cVar.Z = (eoc) obj2;
                return f5cVar.o(jue.a);
            case 1:
                f5c f5cVar2 = new f5c((xsc) this.w0, (Continuation) obj3, 1);
                f5cVar2.Y = (TextView) obj;
                f5cVar2.Z = (pda) obj2;
                jue jueVar = jue.a;
                f5cVar2.o(jueVar);
                return jueVar;
            case 2:
                f5c f5cVar3 = new f5c((xbb) this.w0, (Continuation) obj3, 2);
                f5cVar3.Y = (TextView) obj;
                f5cVar3.Z = (pda) obj2;
                jue jueVar2 = jue.a;
                f5cVar3.o(jueVar2);
                return jueVar2;
            case 3:
                f5c f5cVar4 = new f5c((p46) this.Z, (ewc) this.w0, (Continuation) obj3);
                f5cVar4.Y = (pda) obj2;
                jue jueVar3 = jue.a;
                f5cVar4.o(jueVar3);
                return jueVar3;
            case 4:
                f5c f5cVar5 = new f5c((fkd) this.w0, (Continuation) obj3, 4);
                f5cVar5.Y = (i22) obj;
                f5cVar5.Z = (tf3) obj2;
                return f5cVar5.o(jue.a);
            case 5:
                f5c f5cVar6 = new f5c((StartConversationScreen) this.w0, (Continuation) obj3, 5);
                f5cVar6.Y = (bk3) obj;
                f5cVar6.Z = (List) obj2;
                jue jueVar4 = jue.a;
                f5cVar6.o(jueVar4);
                return jueVar4;
            default:
                f5c f5cVar7 = new f5c((hea) ((jea) this.w0), (Continuation) obj3, 6);
                f5cVar7.Y = (ImageView) obj;
                f5cVar7.Z = (pda) obj2;
                jue jueVar5 = jue.a;
                f5cVar7.o(jueVar5);
                return jueVar5;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i;
        CharSequence charSequenceL0;
        jue jueVar = jue.a;
        Object obj2 = this.w0;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                bka bkaVar = (bka) this.Y;
                eoc eocVar = (eoc) this.Z;
                qja qjaVar = bkaVar.a;
                ConversationFeatureManager conversationFeatureManagerG = ((py0) ((vx0) ((h5c) obj2).Z.getValue())).g();
                break;
            case 1:
                wx3.H(obj);
                ((TextView) this.Y).setTextColor(((Number) ((xsc) obj2).b.invoke((pda) this.Z)).intValue());
                break;
            case 2:
                wx3.H(obj);
                ((TextView) this.Y).setTextColor(((Number) ((xbb) obj2).b.invoke((pda) this.Z)).intValue());
                break;
            case 3:
                wx3.H(obj);
                pda pdaVar = (pda) this.Y;
                if (((p46) this.Z).c) {
                    pdaVar.getText();
                    i = -16745729;
                } else {
                    i = pdaVar.getText().g;
                }
                ((ewc) obj2).L0.setTextColor(i);
                break;
            case 4:
                wx3.H(obj);
                i22 i22Var = (i22) this.Y;
                tf3 tf3Var = (tf3) this.Z;
                sg5 sg5VarM = myc.M(new es(2, i22Var.i()), new u1c(9));
                fkd fkdVar = (fkd) obj2;
                fkdVar.getClass();
                List listU = myc.U(myc.L(sg5VarM, new lxc(fkdVar, 3, i22Var)));
                if (i22Var.b0()) {
                    lg7 lg7VarC = hwf.c();
                    lg7VarC.add(tf3Var);
                    lg7VarC.addAll(listU);
                    break;
                }
                break;
            case 5:
                wx3.H(obj);
                bk3 bk3Var = (bk3) this.Y;
                List list = (List) this.Z;
                k77[] k77VarArr = StartConversationScreen.L0;
                StartConversationScreen startConversationScreen = (StartConversationScreen) obj2;
                CharSequence charSequenceL02 = startConversationScreen.l0();
                if (!(true ^ (charSequenceL02 == null || charSequenceL02.length() == 0))) {
                    startConversationScreen.D0.E(bk3Var.a);
                    hw4 hw4Var = hw4.a;
                    startConversationScreen.E0.E(hw4Var);
                    startConversationScreen.F0.E(bk3Var.c);
                    cpf cpfVar = startConversationScreen.G0;
                    if (cpfVar.j() == 0 && ((charSequenceL0 = startConversationScreen.l0()) == null || charSequenceL0.length() == 0)) {
                        cpfVar.E(ete.t());
                    }
                    bk3 bk3Var2 = bk3.d;
                    mr5 mr5Var = startConversationScreen.C0;
                    if (bk3Var != bk3Var2) {
                        mr5Var.E(list);
                        break;
                    } else {
                        mr5Var.E(hw4Var);
                        break;
                    }
                }
                break;
            default:
                wx3.H(obj);
                ((ImageView) this.Y).setColorFilter(((pda) this.Z).i(((hea) ((jea) obj2)).d));
                break;
        }
        return jueVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f5c(Object obj, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.w0 = obj;
    }
}
