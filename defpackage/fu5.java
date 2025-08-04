package defpackage;

import android.widget.TextView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class fu5 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ pda Y;
    public final /* synthetic */ TextView Z;
    public final /* synthetic */ TextView w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu5(TextView textView, TextView textView2, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = textView;
        this.w0 = textView2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                fu5 fu5Var = new fu5(this.Z, this.w0, (Continuation) obj3, 0);
                fu5Var.Y = (pda) obj2;
                jue jueVar = jue.a;
                fu5Var.o(jueVar);
                return jueVar;
            case 1:
                fu5 fu5Var2 = new fu5(this.Z, this.w0, (Continuation) obj3, 1);
                fu5Var2.Y = (pda) obj2;
                jue jueVar2 = jue.a;
                fu5Var2.o(jueVar2);
                return jueVar2;
            default:
                fu5 fu5Var3 = new fu5(this.Z, this.w0, (Continuation) obj3, 2);
                fu5Var3.Y = (pda) obj2;
                jue jueVar3 = jue.a;
                fu5Var3.o(jueVar3);
                return jueVar3;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                pda pdaVar = this.Y;
                this.Z.setTextColor(pdaVar.getText().e);
                this.w0.setTextColor(pdaVar.getText().e);
                break;
            case 1:
                wx3.H(obj);
                pda pdaVar2 = this.Y;
                this.Z.setTextColor(pdaVar2.getText().e);
                this.w0.setTextColor(pdaVar2.getText().f);
                break;
            default:
                wx3.H(obj);
                pda pdaVar3 = this.Y;
                this.Z.setTextColor(pdaVar3.getText().e);
                this.w0.setTextColor(pdaVar3.getText().h);
                break;
        }
        return jue.a;
    }
}
