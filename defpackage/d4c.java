package defpackage;

import android.graphics.drawable.GradientDrawable;
import android.widget.FrameLayout;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class d4c extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ FrameLayout Y;
    public final /* synthetic */ RecordControlsWidget Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d4c(RecordControlsWidget recordControlsWidget, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = recordControlsWidget;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FrameLayout frameLayout = (FrameLayout) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                d4c d4cVar = new d4c(this.Z, continuation, 0);
                d4cVar.Y = frameLayout;
                jue jueVar = jue.a;
                d4cVar.o(jueVar);
                return jueVar;
            default:
                d4c d4cVar2 = new d4c(this.Z, continuation, 1);
                d4cVar2.Y = frameLayout;
                jue jueVar2 = jue.a;
                d4cVar2.o(jueVar2);
                return jueVar2;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        jue jueVar = jue.a;
        s59 s59Var = km4.y0;
        RecordControlsWidget recordControlsWidget = this.Z;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                FrameLayout frameLayout = this.Y;
                k77[] k77VarArr = RecordControlsWidget.m1;
                GradientDrawable gradientDrawable = (GradientDrawable) recordControlsWidget.U0.getValue();
                s59Var.r(frameLayout);
                gradientDrawable.setColor(-16745729);
                break;
            default:
                wx3.H(obj);
                FrameLayout frameLayout2 = this.Y;
                k77[] k77VarArr2 = RecordControlsWidget.m1;
                GradientDrawable gradientDrawable2 = (GradientDrawable) recordControlsWidget.T0.getValue();
                s59Var.r(frameLayout2);
                gradientDrawable2.setColor(r1g.G(-16745729, 0.2f));
                break;
        }
        return jueVar;
    }
}
