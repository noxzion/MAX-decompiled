package defpackage;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class e4c extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ pda Y;
    public final /* synthetic */ RecordControlsWidget Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e4c(RecordControlsWidget recordControlsWidget, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = recordControlsWidget;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                e4c e4cVar = new e4c(this.Z, (Continuation) obj3, 0);
                e4cVar.Y = (pda) obj2;
                jue jueVar = jue.a;
                e4cVar.o(jueVar);
                return jueVar;
            case 1:
                e4c e4cVar2 = new e4c(this.Z, (Continuation) obj3, 1);
                e4cVar2.Y = (pda) obj2;
                jue jueVar2 = jue.a;
                e4cVar2.o(jueVar2);
                return jueVar2;
            default:
                e4c e4cVar3 = new e4c(this.Z, (Continuation) obj3, 2);
                e4cVar3.Y = (pda) obj2;
                jue jueVar3 = jue.a;
                e4cVar3.o(jueVar3);
                return jueVar3;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        jue jueVar = jue.a;
        RecordControlsWidget recordControlsWidget = this.Z;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                pda pdaVar = this.Y;
                k77[] k77VarArr = RecordControlsWidget.m1;
                ((GradientDrawable) recordControlsWidget.W0.getValue()).setColor(pdaVar.getText().b);
                break;
            case 1:
                wx3.H(obj);
                pda pdaVar2 = this.Y;
                k77[] k77VarArr2 = RecordControlsWidget.m1;
                ((GradientDrawable) recordControlsWidget.W0.getValue()).setColor(pdaVar2.getText().b);
                break;
            default:
                wx3.H(obj);
                pda pdaVar3 = this.Y;
                k77[] k77VarArr3 = RecordControlsWidget.m1;
                Drawable drawable = (Drawable) recordControlsWidget.P0.getValue();
                pdaVar3.getIcon();
                js.D(drawable, -1);
                js.D((Drawable) recordControlsWidget.O0.getValue(), -1);
                break;
        }
        return jueVar;
    }
}
