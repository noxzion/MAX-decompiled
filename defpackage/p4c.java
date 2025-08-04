package defpackage;

import android.animation.IntEvaluator;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class p4c extends l5e implements i26 {
    public int X;
    public final /* synthetic */ byte[] Y;
    public final /* synthetic */ RecordControlsWidget Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4c(Continuation continuation, RecordControlsWidget recordControlsWidget, byte[] bArr) {
        super(2, continuation);
        this.Y = bArr;
        this.Z = recordControlsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((p4c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new p4c(continuation, this.Z, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int iIntValue;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            RecordControlsWidget recordControlsWidget = this.Z;
            byte[] bArr = this.Y;
            if (bArr != 0) {
                IntEvaluator intEvaluator = q60.J0;
                k77[] k77VarArr = RecordControlsWidget.m1;
                int peaksCount = recordControlsWidget.N0().getPeaksCount();
                if (bArr.length != 0) {
                    byte[] bArr2 = new byte[peaksCount];
                    for (int i2 = 0; i2 < peaksCount; i2++) {
                        if (i2 == 0 || bArr.length == 1) {
                            iIntValue = bArr[0];
                        } else if (i2 == peaksCount - 1) {
                            iIntValue = bArr[bArr.length - 1];
                        } else {
                            float length = (i2 / peaksCount) * (bArr.length - 1);
                            int i3 = (int) length;
                            int i4 = i3 + 1;
                            iIntValue = (i3 >= bArr.length - 1 || i4 >= bArr.length - 1) ? 0 : q60.J0.evaluate(length - i3, Integer.valueOf(bArr[i3]), Integer.valueOf(bArr[i4])).intValue();
                        }
                        bArr2[i2] = (byte) iIntValue;
                    }
                    bArr = bArr2;
                }
            } else {
                bArr = null;
            }
            k77[] k77VarArr2 = RecordControlsWidget.m1;
            zr7 zr7VarC = ((n3a) ((pae) recordControlsWidget.X.getValue())).c();
            o4c o4cVar = new o4c(null, recordControlsWidget, bArr);
            this.X = 1;
            if (xs7.U(zr7VarC, o4cVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
