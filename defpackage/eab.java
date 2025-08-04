package defpackage;

import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class eab extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ hab Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eab(hab habVar, Continuation continuation) {
        super(2, continuation);
        this.Y = habVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        eab eabVar = (eab) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        eabVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        eab eabVar = new eab(this.Y, continuation);
        eabVar.X = obj;
        return eabVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        hab habVar = this.Y;
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        try {
            AtomicReference atomicReference = habVar.D0;
            t97 t97Var = habVar.Y;
            atomicReference.set(String.valueOf(System.currentTimeMillis()));
            Uri uriFromFile = Uri.fromFile(((mg5) t97Var.getValue()).q((String) habVar.D0.get()));
            String string = uriFromFile.toString();
            int i = js.d;
            if (!string.startsWith("content://")) {
                uriFromFile = ((mg5) t97Var.getValue()).f((Application) habVar.Z.getValue(), gt0.N(uriFromFile));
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
            habVar.s();
        }
        if (!(kccVar instanceof kcc)) {
            taf.o(habVar.A0, new b9b((Intent) kccVar));
        }
        return jue.a;
    }
}
