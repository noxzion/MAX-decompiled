package defpackage;

import android.graphics.drawable.Drawable;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class i4c extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ RecordControlsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4c(Continuation continuation, RecordControlsWidget recordControlsWidget) {
        super(2, continuation);
        this.Y = recordControlsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        i4c i4cVar = (i4c) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        i4cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        i4c i4cVar = new i4c(continuation, this.Y);
        i4cVar.X = obj;
        return i4cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String strB;
        wx3.H(obj);
        ah7 ah7Var = (ah7) this.X;
        k77[] k77VarArr = RecordControlsWidget.m1;
        RecordControlsWidget recordControlsWidget = this.Y;
        recordControlsWidget.getClass();
        boolean z = ah7Var.b;
        Long l = (Long) recordControlsWidget.L0().D0.a.getValue();
        if (z) {
            recordControlsWidget.F0().setImageDrawable((Drawable) recordControlsWidget.P0.getValue());
        } else {
            recordControlsWidget.F0().setImageDrawable((Drawable) recordControlsWidget.O0.getValue());
        }
        Float f = ah7Var.a;
        if (f == null) {
            q60 q60VarN0 = recordControlsWidget.N0();
            if (!q60VarN0.H0) {
                q60VarN0.x0 = (long) (0.0f * q60VarN0.G0);
                q60VarN0.z0 = false;
                q60VarN0.postInvalidate();
            }
        } else {
            q60 q60VarN02 = recordControlsWidget.N0();
            float fFloatValue = f.floatValue();
            if (!q60VarN02.H0) {
                q60VarN02.x0 = (long) (fFloatValue * q60VarN02.G0);
                q60VarN02.z0 = true;
                q60VarN02.postInvalidate();
            }
        }
        if (!recordControlsWidget.N0().H0) {
            if (f == null || l == null) {
                strB = null;
            } else {
                strB = d8.b((long) (f.floatValue() * l.longValue()));
            }
            if (f == null && l != null) {
                strB = d8.b(l.longValue());
            }
            recordControlsWidget.A0().setText(strB);
        }
        return jue.a;
    }
}
