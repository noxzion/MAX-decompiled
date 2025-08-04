package defpackage;

import android.graphics.Path;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class o4c extends l5e implements i26 {
    public final /* synthetic */ RecordControlsWidget X;
    public final /* synthetic */ byte[] Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4c(Continuation continuation, RecordControlsWidget recordControlsWidget, byte[] bArr) {
        super(2, continuation);
        this.X = recordControlsWidget;
        this.Y = bArr;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        o4c o4cVar = (o4c) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        o4cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new o4c(continuation, this.X, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = RecordControlsWidget.m1;
        q60 q60VarN0 = this.X.N0();
        q60VarN0.y0 = true;
        Path path = q60VarN0.D0;
        if (!path.isEmpty()) {
            path.reset();
        }
        byte[] bArr = this.Y;
        if (bArr != null) {
            float measuredHeight = q60VarN0.getMeasuredHeight() / 2.0f;
            path.reset();
            if (true ^ (bArr.length == 0)) {
                float width = q60VarN0.getWidth();
                float f = q60VarN0.o;
                float f2 = width - (f / 2.0f);
                int length = bArr.length - 1;
                if (length >= 0) {
                    while (true) {
                        int i = length - 1;
                        float measuredHeight2 = (q60VarN0.getMeasuredHeight() / 127.0f) * bArr[length];
                        float f3 = q60VarN0.b;
                        if (measuredHeight2 < f3) {
                            measuredHeight2 = f3;
                        }
                        float f4 = measuredHeight2 / 2.0f;
                        path.moveTo(f2, measuredHeight - f4);
                        path.lineTo(f2, f4 + measuredHeight);
                        f2 = (f2 - f) - q60VarN0.c;
                        if (i < 0) {
                            break;
                        }
                        length = i;
                    }
                }
            }
            q60VarN0.invalidate();
        }
        return jue.a;
    }
}
