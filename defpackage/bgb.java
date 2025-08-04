package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bgb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fgb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgb(fgb fgbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = fgbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        bgb bgbVar = (bgb) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        bgbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        bgb bgbVar = new bgb(this.Y, continuation);
        bgbVar.X = obj;
        return bgbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        fgb fgbVar = this.Y;
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        try {
            AtomicReference atomicReference = fgbVar.U0;
            t97 t97Var = fgbVar.A0;
            Uri uriFromFile = Uri.fromFile(((mg5) t97Var.getValue()).q((String) atomicReference.updateAndGet(new pb2(7))));
            String string = uriFromFile.toString();
            int i = js.d;
            if (!string.startsWith("content://")) {
                uriFromFile = ((mg5) t97Var.getValue()).f(fgbVar.V0, gt0.N(uriFromFile));
            }
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", uriFromFile);
            intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
            kccVar = intent;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s(ou3Var.getClass().getName(), "capturePhoto: failed to capture photo", thA);
            fgbVar.z();
        }
        if (!(kccVar instanceof kcc)) {
            taf.o(fgbVar.E0, new veb((Intent) kccVar));
        }
        return jue.a;
    }
}
