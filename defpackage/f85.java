package defpackage;

import androidx.appcompat.widget.AppCompatTextView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f85 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ AppCompatTextView Y;
    public /* synthetic */ pda Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f85(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                f85 f85Var = new f85(this.Y, (Continuation) obj3);
                f85Var.Z = (pda) obj2;
                jue jueVar = jue.a;
                f85Var.o(jueVar);
                return jueVar;
            case 1:
                f85 f85Var2 = new f85(3, (Continuation) obj3, 1);
                f85Var2.Y = (AppCompatTextView) obj;
                f85Var2.Z = (pda) obj2;
                jue jueVar2 = jue.a;
                f85Var2.o(jueVar2);
                return jueVar2;
            case 2:
                f85 f85Var3 = new f85(3, (Continuation) obj3, 2);
                f85Var3.Y = (AppCompatTextView) obj;
                f85Var3.Z = (pda) obj2;
                jue jueVar3 = jue.a;
                f85Var3.o(jueVar3);
                return jueVar3;
            case 3:
                f85 f85Var4 = new f85(3, (Continuation) obj3, 3);
                f85Var4.Y = (AppCompatTextView) obj;
                f85Var4.Z = (pda) obj2;
                jue jueVar4 = jue.a;
                f85Var4.o(jueVar4);
                return jueVar4;
            case 4:
                f85 f85Var5 = new f85(3, (Continuation) obj3, 4);
                f85Var5.Y = (AppCompatTextView) obj;
                f85Var5.Z = (pda) obj2;
                jue jueVar5 = jue.a;
                f85Var5.o(jueVar5);
                return jueVar5;
            default:
                f85 f85Var6 = new f85(3, (Continuation) obj3, 5);
                f85Var6.Y = (AppCompatTextView) obj;
                f85Var6.Z = (pda) obj2;
                jue jueVar6 = jue.a;
                f85Var6.o(jueVar6);
                return jueVar6;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                this.Y.setTextColor(this.Z.getText().e);
                break;
            case 1:
                wx3.H(obj);
                this.Y.setTextColor(this.Z.getText().b);
                break;
            case 2:
                wx3.H(obj);
                this.Y.setTextColor(this.Z.getText().e);
                break;
            case 3:
                wx3.H(obj);
                this.Y.setTextColor(this.Z.getText().f);
                break;
            case 4:
                wx3.H(obj);
                this.Y.setTextColor(this.Z.getText().g);
                break;
            default:
                wx3.H(obj);
                AppCompatTextView appCompatTextView = this.Y;
                this.Z.getText();
                appCompatTextView.setTextColor(-16745729);
                break;
        }
        return jue.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f85(AppCompatTextView appCompatTextView, Continuation continuation) {
        super(3, continuation);
        this.X = 0;
        this.Y = appCompatTextView;
    }
}
