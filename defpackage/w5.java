package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.ActChatPickerCompat;

/* loaded from: classes.dex */
public final class w5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ List Y = hw4.a;
    public final /* synthetic */ ActChatPickerCompat Z;
    public final /* synthetic */ t52 w0;
    public final /* synthetic */ ArrayList x0;
    public final /* synthetic */ ArrayList y0;
    public final /* synthetic */ String z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(ActChatPickerCompat actChatPickerCompat, t52 t52Var, ArrayList arrayList, ArrayList arrayList2, String str, Continuation continuation) {
        super(2, continuation);
        this.Z = actChatPickerCompat;
        this.w0 = t52Var;
        this.x0 = arrayList;
        this.y0 = arrayList2;
        this.z0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((w5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new w5(this.Z, this.w0, this.x0, this.y0, this.z0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            for (tf3 tf3Var : this.Y) {
                long jN = tf3Var.n();
                t52 t52Var = this.w0;
                i22 i22VarE = t52Var.E(jN);
                ArrayList arrayList = this.x0;
                ArrayList arrayList2 = this.y0;
                if (i22VarE != null) {
                    arrayList.add(new Long(i22VarE.a));
                    arrayList2.add(new Long(i22VarE.b.a));
                } else {
                    i22 i22VarB = t52Var.b(n62.a, hr1.o(tf3Var.n()), null, null);
                    arrayList.add(new Long(i22VarB.a));
                    arrayList2.add(new Long(i22VarB.b.a));
                }
            }
            int i2 = ActChatPickerCompat.P0;
            zr7 immediate = ((n3a) ((pae) this.Z.O0.getValue())).c().getImmediate();
            v5 v5Var = new v5(this.Z, this.x0, this.z0, this.y0, null);
            this.X = 1;
            if (xs7.U(immediate, v5Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
