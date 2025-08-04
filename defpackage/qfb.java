package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import kotlin.coroutines.Continuation;
import ru.ok.messages.views.ActAvatarCrop;

/* loaded from: classes2.dex */
public final class qfb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fgb Y;
    public final /* synthetic */ Uri Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfb(fgb fgbVar, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.Y = fgbVar;
        this.Z = uri;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qfb qfbVar = (qfb) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qfbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qfb qfbVar = new qfb(this.Y, this.Z, continuation);
        qfbVar.X = obj;
        return qfbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        Uri uri;
        jue jueVar = jue.a;
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        k77[] k77VarArr = fgb.X0;
        fgb fgbVar = this.Y;
        t97 t97Var = fgbVar.A0;
        Context context = fgbVar.V0;
        File fileQ = ((mg5) t97Var.getValue()).q((String) fgbVar.U0.get());
        try {
            if (!fileQ.exists() && (uri = this.Z) != null) {
                ete.E(context.getContentResolver().openInputStream(uri), fileQ);
            }
            kccVar = jueVar;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s(ou3Var.getClass().getName(), "failed to copy picked image, e:", thA);
            fgbVar.D();
        }
        t97 t97Var2 = fgbVar.z0;
        xzc xzcVar = (xzc) t97Var2.getValue();
        String absolutePath = fileQ.getAbsolutePath();
        at7.I(xzcVar, absolutePath, absolutePath);
        at7.H((xzc) t97Var2.getValue(), fileQ.getAbsolutePath());
        Intent intent = new Intent(context, (Class<?>) ActAvatarCrop.class);
        intent.putExtra("ru.ok.tamtam.extra.URI", Uri.fromFile(fileQ));
        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", fileQ.getAbsolutePath());
        intent.putExtra("ru.ok.tamtam.extra.SHOW_RECAPTURE", true);
        intent.putExtra("ru.ok.tamtam.extra.FOR_CHAT_BACKGROUND", false);
        taf.o(fgbVar.F0, new qdb(intent));
        return jueVar;
    }
}
