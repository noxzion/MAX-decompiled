package defpackage;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import kotlin.coroutines.Continuation;
import ru.ok.messages.views.ActAvatarCrop;

/* loaded from: classes2.dex */
public final class o4d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ v4d Y;
    public final /* synthetic */ Uri Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4d(v4d v4dVar, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.Y = v4dVar;
        this.Z = uri;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        o4d o4dVar = (o4d) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        o4dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        o4d o4dVar = new o4d(this.Y, this.Z, continuation);
        o4dVar.X = obj;
        return o4dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        Uri uri;
        jue jueVar = jue.a;
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        k77[] k77VarArr = v4d.K0;
        v4d v4dVar = this.Y;
        t97 t97Var = v4dVar.w0;
        t97 t97Var2 = v4dVar.x0;
        File fileQ = ((mg5) t97Var.getValue()).q((String) v4dVar.H0.get());
        try {
            if (!fileQ.exists() && (uri = this.Z) != null) {
                ete.E(((Application) t97Var2.getValue()).getContentResolver().openInputStream(uri), fileQ);
            }
            kccVar = jueVar;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s(ou3Var.getClass().getName(), "failed to copy picked image, e:", thA);
            v4dVar.w();
        }
        yzc yzcVar = ((j2b) v4dVar.s()).b;
        String absolutePath = fileQ.getAbsolutePath();
        at7.I(yzcVar, absolutePath, absolutePath);
        at7.H(((j2b) v4dVar.s()).b, fileQ.getAbsolutePath());
        Intent intent = new Intent((Application) t97Var2.getValue(), (Class<?>) ActAvatarCrop.class);
        intent.putExtra("ru.ok.tamtam.extra.URI", Uri.fromFile(fileQ));
        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", fileQ.getAbsolutePath());
        intent.putExtra("ru.ok.tamtam.extra.SHOW_RECAPTURE", true);
        intent.putExtra("ru.ok.tamtam.extra.FOR_CHAT_BACKGROUND", false);
        taf.o(v4dVar.B0, new o8d(intent));
        return jueVar;
    }
}
