package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v17 extends l5e implements i26 {
    public final /* synthetic */ w17 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v17(w17 w17Var, Continuation continuation) {
        super(2, continuation);
        this.X = w17Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((v17) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new v17(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        w17 w17Var = this.X;
        Bitmap bitmap = ((mjb) w17Var.Z.getValue()).c;
        if (bitmap == null) {
            return null;
        }
        t97 t97Var = w17Var.o;
        File file = new File(((mg5) t97Var.getValue()).m(), "qr_tmp.png");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            Uri uriF = ((mg5) t97Var.getValue()).f((Context) w17Var.b.getValue(), file);
            urd.l(fileOutputStream, null);
            return uriF;
        } finally {
        }
    }
}
