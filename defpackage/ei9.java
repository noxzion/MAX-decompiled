package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import kotlin.coroutines.Continuation;
import ru.ok.messages.views.ActAvatarCrop;

/* loaded from: classes2.dex */
public final class ei9 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ii9 Z;
    public final /* synthetic */ Uri w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei9(ii9 ii9Var, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.Z = ii9Var;
        this.w0 = uri;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ei9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ei9 ei9Var = new ei9(this.Z, this.w0, continuation);
        ei9Var.Y = obj;
        return ei9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            File fileQ = ((mg5) this.Z.b.getValue()).q(this.Z.k);
            Uri uri = this.w0;
            ii9 ii9Var = this.Z;
            try {
                if (!fileQ.exists() && uri != null) {
                    ete.E(((Context) ii9Var.c.getValue()).getContentResolver().openInputStream(uri), fileQ);
                }
                kccVar = jueVar;
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            ii9 ii9Var2 = this.Z;
            Throwable thA = mcc.a(kccVar);
            if (thA != null) {
                udd.s(ou3Var.getClass().getName(), "failed to copy picked image, e:", thA);
                ii9Var2.b();
            }
            xzc xzcVar = (xzc) this.Z.d.getValue();
            String absolutePath = fileQ.getAbsolutePath();
            at7.I(xzcVar, absolutePath, absolutePath);
            at7.H((xzc) this.Z.d.getValue(), fileQ.getAbsolutePath());
            Intent intent = new Intent((Context) this.Z.c.getValue(), (Class<?>) ActAvatarCrop.class);
            intent.putExtra("ru.ok.tamtam.extra.URI", Uri.fromFile(fileQ));
            intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", fileQ.getAbsolutePath());
            intent.putExtra("ru.ok.tamtam.extra.SHOW_RECAPTURE", true);
            intent.putExtra("ru.ok.tamtam.extra.FOR_CHAT_BACKGROUND", false);
            hcd hcdVar = this.Z.g;
            dc0 dc0Var = new dc0(intent);
            this.X = 1;
            if (hcdVar.a(dc0Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
