package defpackage;

import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u4d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ v4d Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4d(v4d v4dVar, Continuation continuation) {
        super(2, continuation);
        this.Y = v4dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        u4d u4dVar = (u4d) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        u4dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        u4d u4dVar = new u4d(this.Y, continuation);
        u4dVar.X = obj;
        return u4dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        v4d v4dVar = this.Y;
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        try {
            AtomicReference atomicReference = v4dVar.H0;
            t97 t97Var = v4dVar.w0;
            atomicReference.set(String.valueOf(System.currentTimeMillis()));
            Uri uriFromFile = Uri.fromFile(((mg5) t97Var.getValue()).q((String) v4dVar.H0.get()));
            String string = uriFromFile.toString();
            int i = js.d;
            if (!string.startsWith("content://")) {
                uriFromFile = ((mg5) t97Var.getValue()).f((Application) v4dVar.x0.getValue(), gt0.N(uriFromFile));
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
            v4dVar.v();
        }
        if (!(kccVar instanceof kcc)) {
            taf.o(v4dVar.B0, new r8d((Intent) kccVar));
        }
        return jue.a;
    }
}
