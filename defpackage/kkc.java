package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kkc extends l5e implements i26 {
    public final /* synthetic */ File X;
    public final /* synthetic */ lkc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkc(File file, lkc lkcVar, Continuation continuation) {
        super(2, continuation);
        this.X = file;
        this.Y = lkcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((kkc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kkc(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        File file = this.X;
        di9 di9Var = new di9();
        di9Var.b = file;
        di9Var.c = Environment.DIRECTORY_MOVIES;
        di9Var.a = 8;
        di9Var.d = MediaStore.Video.Media.getContentUri("external_primary");
        lkc lkcVar = this.Y;
        return ((zd) lkcVar.a).c(di9Var, lkcVar.a.a());
    }
}
