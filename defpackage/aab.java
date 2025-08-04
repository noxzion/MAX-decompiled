package defpackage;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import kotlin.coroutines.Continuation;
import ru.ok.messages.views.ActAvatarCrop;

/* loaded from: classes2.dex */
public final class aab extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ hab Y;
    public final /* synthetic */ Uri Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aab(hab habVar, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.Y = habVar;
        this.Z = uri;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        aab aabVar = (aab) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        aabVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        aab aabVar = new aab(this.Y, this.Z, continuation);
        aabVar.X = obj;
        return aabVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        Uri uri;
        jue jueVar = jue.a;
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        k77[] k77VarArr = hab.E0;
        hab habVar = this.Y;
        t97 t97Var = habVar.Y;
        t97 t97Var2 = habVar.Z;
        File fileQ = ((mg5) t97Var.getValue()).q((String) habVar.D0.get());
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
            habVar.t();
        }
        t97 t97Var3 = habVar.c;
        xzc xzcVar = (xzc) t97Var3.getValue();
        String absolutePath = fileQ.getAbsolutePath();
        at7.I(xzcVar, absolutePath, absolutePath);
        at7.H((xzc) t97Var3.getValue(), fileQ.getAbsolutePath());
        Intent intent = new Intent((Application) t97Var2.getValue(), (Class<?>) ActAvatarCrop.class);
        intent.putExtra("ru.ok.tamtam.extra.URI", Uri.fromFile(fileQ));
        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", fileQ.getAbsolutePath());
        intent.putExtra("ru.ok.tamtam.extra.SHOW_RECAPTURE", true);
        intent.putExtra("ru.ok.tamtam.extra.FOR_CHAT_BACKGROUND", false);
        taf.o(habVar.A0, new w8b(intent));
        return jueVar;
    }
}
