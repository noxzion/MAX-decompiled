package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qkd extends l5e implements i26 {
    public s16 X;
    public int Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ s16 w0;
    public final /* synthetic */ u16 x0;
    public final /* synthetic */ long y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qkd(ArrayList arrayList, s16 s16Var, u16 u16Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = arrayList;
        this.w0 = s16Var;
        this.x0 = u16Var;
        this.y0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qkd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qkd((ArrayList) this.Z, this.w0, this.x0, this.y0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        s16 s16Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            Iterator it = this.Z.iterator();
            while (it.hasNext()) {
                this.x0.invoke((hx6) it.next());
            }
            s16 s16Var2 = this.w0;
            if (s16Var2 != null) {
                this.X = s16Var2;
                this.Y = 1;
                if (ek8.q(this.y0, this) == pu3Var) {
                    return pu3Var;
                }
                s16Var = s16Var2;
            }
            return jue.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        s16Var = this.X;
        wx3.H(obj);
        s16Var.invoke();
        return jue.a;
    }
}
