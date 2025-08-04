package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hi9 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ii9 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi9(ii9 ii9Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ii9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hi9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hi9 hi9Var = new hi9(this.Z, continuation);
        hi9Var.Y = obj;
        return hi9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        kcc kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            ii9 ii9Var = this.Z;
            try {
                ii9Var.k = String.valueOf(System.currentTimeMillis());
                Uri uriFromFile = Uri.fromFile(((mg5) ii9Var.b.getValue()).q(ii9Var.k));
                String string = uriFromFile.toString();
                int i2 = js.d;
                if (!string.startsWith("content://")) {
                    uriFromFile = ((mg5) ii9Var.b.getValue()).f((Context) ii9Var.c.getValue(), gt0.N(uriFromFile));
                }
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                intent.putExtra("output", uriFromFile);
                intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
                kccVar = intent;
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            ii9 ii9Var2 = this.Z;
            Throwable thA = mcc.a(kccVar);
            if (thA != null) {
                udd.s(ou3Var.getClass().getName(), "capturePhoto: failed to capture photo", thA);
                ii9Var2.a();
            }
            ii9 ii9Var3 = this.Z;
            if (!(kccVar instanceof kcc)) {
                hcd hcdVar = ii9Var3.g;
                cc0 cc0Var = new cc0((Intent) kccVar);
                this.Y = kccVar;
                this.X = 1;
                if (hcdVar.a(cc0Var, this) == pu3Var) {
                    return pu3Var;
                }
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
