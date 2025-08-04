package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bp3 extends l5e implements i26 {
    public final /* synthetic */ fp3 X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp3(fp3 fp3Var, String str, Continuation continuation) {
        super(2, continuation);
        this.X = fp3Var;
        this.Y = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bp3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bp3(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        z96 z96Var;
        wx3.H(obj);
        ud udVar = this.X.c;
        List<yib> list = (List) ((vs7) ((t97) udVar.o).getValue()).e(this.Y).e();
        ArrayList arrayList = new ArrayList();
        for (yib yibVar : list) {
            gn3 gn3Var = yibVar.c;
            if (gn3Var == null) {
                z96Var = null;
            } else {
                to1 to1Var = new to1((w6a) co3.a.getAccessor().c(w6a.class), yibVar, (Context) udVar.c, 5);
                uj3 uj3Var = gn3Var.a;
                String strA = uj3Var.a();
                q1b q1bVarA = (strA == null || strA.length() == 0) ^ true ? (q1b) to1Var.invoke(uj3Var.a()) : q1b.a();
                String strC = ehe.c(uj3Var.A0);
                gsc gscVarR = nqc.a.r();
                List list2 = yibVar.b;
                q1b q1bVarA2 = true ^ gscVarR.d(strC, list2).isEmpty() ? (q1b) to1Var.invoke(strC) : q1b.a();
                int i = fu7.l(gn3Var.o).a;
                if (i == 10 || i != 20) {
                }
                String strA2 = uj3Var.a();
                if (strA2 == null) {
                    strA2 = "";
                }
                z96Var = new z96(uj3Var.a, strA2, q1bVarA, q1bVarA2, at7.x(uj3Var.d(fj0.c)), uj3Var, (zy) list2, udVar.b);
            }
            if (z96Var != null) {
                arrayList.add(z96Var);
            }
        }
        return arrayList;
    }
}
