package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.mediapicker.MediaPickerScreen;

/* loaded from: classes2.dex */
public final class j98 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j98(Continuation continuation, MediaPickerScreen mediaPickerScreen) {
        super(2, continuation);
        this.Y = mediaPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        j98 j98Var = (j98) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        j98Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j98 j98Var = new j98(continuation, this.Y);
        j98Var.X = obj;
        return j98Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        float fIntValue;
        wx3.H(obj);
        ivc ivcVar = (ivc) this.X;
        boolean z = ivcVar instanceof hvc;
        MediaPickerScreen mediaPickerScreen = this.Y;
        if (z) {
            k77[] k77VarArr = MediaPickerScreen.F0;
            mediaPickerScreen.n0().setDropdownRotationProgress(0.0f);
            k77[] k77VarArr2 = MediaPickerScreen.F0;
            k77 k77Var = k77VarArr2[4];
            mediaPickerScreen.z0.b(mediaPickerScreen, 0);
            k77 k77Var2 = k77VarArr2[3];
            ((az1) mediaPickerScreen.y0.getValue()).setVisibility(8);
            k77 k77Var3 = k77VarArr2[7];
            ((View) mediaPickerScreen.C0.getValue()).setVisibility(8);
        } else if (ivcVar instanceof fvc) {
            k77[] k77VarArr3 = MediaPickerScreen.F0;
            mediaPickerScreen.getClass();
            k77[] k77VarArr4 = MediaPickerScreen.F0;
            k77 k77Var4 = k77VarArr4[4];
            if (((Number) mediaPickerScreen.z0.a(mediaPickerScreen)).intValue() > 0) {
                float f = ((fvc) ivcVar).a;
                k77 k77Var5 = k77VarArr4[4];
                fIntValue = f / ((Number) r2.a(mediaPickerScreen)).intValue();
            } else {
                fIntValue = 180.0f;
            }
            mediaPickerScreen.n0().setDropdownRotationProgress(fIntValue);
        }
        return jue.a;
    }
}
