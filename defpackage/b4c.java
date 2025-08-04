package defpackage;

import android.graphics.drawable.InsetDrawable;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class b4c implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecordControlsWidget b;

    public /* synthetic */ b4c(RecordControlsWidget recordControlsWidget, int i) {
        this.a = i;
        this.b = recordControlsWidget;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        r7e r7eVarD;
        int i = 1;
        RecordControlsWidget recordControlsWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = RecordControlsWidget.m1;
                int iOrdinal = recordControlsWidget.K0().ordinal();
                if (iOrdinal == 0) {
                    xuf xufVar = xuf.a;
                    return new e40(xufVar.getAccessor().d(pae.class), xufVar.getAccessor().d(va9.class));
                }
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                xuf xufVar2 = xuf.a;
                return new e40(xufVar2.getAccessor().d(pae.class), xufVar2.getAccessor().d(va9.class));
            case 1:
                k77[] k77VarArr2 = RecordControlsWidget.m1;
                if (recordControlsWidget.K0() == z2c.b) {
                    return new o60();
                }
                return null;
            case 2:
                k77[] k77VarArr3 = RecordControlsWidget.m1;
                z2c z2cVarK0 = recordControlsWidget.K0();
                h3c h3cVar = (h3c) recordControlsWidget.b.getValue();
                int iOrdinal2 = recordControlsWidget.K0().ordinal();
                if (iOrdinal2 == 0) {
                    r7eVarD = xuf.a.getAccessor().d(r6f.class);
                } else {
                    if (iOrdinal2 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    r7eVarD = xuf.a.getAccessor().d(n50.class);
                }
                return new y3c(z2cVarK0, h3cVar, r7eVarD, new r7e(new b4c(recordControlsWidget, 0)), new r7e(new b4c(recordControlsWidget, i)));
            case 3:
                k77[] k77VarArr4 = RecordControlsWidget.m1;
                return gq3.b(recordControlsWidget.getContext(), phc.J1);
            case 4:
                k77[] k77VarArr5 = RecordControlsWidget.m1;
                return gq3.b(recordControlsWidget.getContext(), phc.I0);
            case 5:
                k77[] k77VarArr6 = RecordControlsWidget.m1;
                return gq3.b(recordControlsWidget.getContext(), phc.X0);
            case 6:
                k77[] k77VarArr7 = RecordControlsWidget.m1;
                return gq3.b(recordControlsWidget.getContext(), phc.T0);
            default:
                k77[] k77VarArr8 = RecordControlsWidget.m1;
                float f = 2;
                return new InsetDrawable(gq3.b(recordControlsWidget.getContext(), phc.o), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density));
        }
    }
}
