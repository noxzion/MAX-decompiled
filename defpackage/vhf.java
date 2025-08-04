package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vhf extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ lhf Z;
    public final /* synthetic */ gif w0;
    public final /* synthetic */ phf x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vhf(lhf lhfVar, phf phfVar, gif gifVar, Continuation continuation) {
        super(2, continuation);
        this.Z = lhfVar;
        this.w0 = gifVar;
        this.x0 = phfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vhf) n((jm0) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gif gifVar = this.w0;
        vhf vhfVar = new vhf(this.Z, this.x0, gifVar, continuation);
        vhfVar.Y = obj;
        return vhfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String strB;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        phf phfVar = this.x0;
        gif gifVar = this.w0;
        if (i == 0) {
            wx3.H(obj);
            jm0 jm0Var = (jm0) this.Y;
            boolean z = jm0Var.a;
            lhf lhfVar = this.Z;
            if (z) {
                String str = lhfVar.b;
                List list = gif.i;
                String strA = ((tf4) gifVar.d.getValue()).a();
                ohf ohfVar = new ohf(str, list, jm0Var.b, jm0Var.c, jm0Var.d, strA);
                r57 r57Var = gifVar.a;
                r57Var.getClass();
                strB = r57Var.b(ohf.Companion.serializer(), ohfVar);
            } else {
                pif pifVar = new pif(lhfVar.b);
                r57 r57Var2 = gifVar.a;
                r57Var2.getClass();
                strB = r57Var2.b(pif.Companion.serializer(), pifVar);
            }
            us0 us0Var = gifVar.g;
            f57 f57Var = new f57(phfVar.a, strB);
            this.X = 1;
            if (us0Var.o(f57Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        gif.e(gifVar, phfVar.a);
        return jue.a;
    }
}
