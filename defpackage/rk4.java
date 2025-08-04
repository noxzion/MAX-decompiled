package defpackage;

import java.io.File;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.DownloadFileAttachWorker;

/* loaded from: classes2.dex */
public final class rk4 extends l5e implements i26 {
    public final /* synthetic */ DownloadFileAttachWorker X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk4(DownloadFileAttachWorker downloadFileAttachWorker, Continuation continuation) {
        super(2, continuation);
        this.X = downloadFileAttachWorker;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rk4) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rk4(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        v00 v00Var;
        String str;
        wx3.H(obj);
        DownloadFileAttachWorker downloadFileAttachWorker = this.X;
        if (downloadFileAttachWorker.g().c > 0) {
            return ((mg5) downloadFileAttachWorker.d()).s(downloadFileAttachWorker.g().c);
        }
        if (downloadFileAttachWorker.g().d > 0) {
            return ((mg5) downloadFileAttachWorker.d()).d(downloadFileAttachWorker.g().d);
        }
        if (downloadFileAttachWorker.g().e > 0) {
            return ((mg5) downloadFileAttachWorker.d()).k(downloadFileAttachWorker.g().e);
        }
        if (downloadFileAttachWorker.g().f > 0) {
            bf5 bf5VarD = downloadFileAttachWorker.d();
            long j = downloadFileAttachWorker.g().f;
            mg5 mg5Var = (mg5) bf5VarD;
            mg5Var.getClass();
            return new File(mg5.g(mg5Var.b(), "stickerCache"), us8.i(j, "sticker_"));
        }
        File file = null;
        if (downloadFileAttachWorker.g().j > 0) {
            vo8 vo8VarQ = downloadFileAttachWorker.e().q(downloadFileAttachWorker.g().a);
            if (vo8VarQ != null) {
                jj7 jj7Var = vo8VarQ.D0;
                if (jj7Var == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                o10 o10VarX = jj7Var.x(j10.y0);
                if (o10VarX != null && (v00Var = o10VarX.j) != null && (str = o10VarX.r) != null && str.length() != 0) {
                    File file2 = new File(str);
                    if (file2.exists() && file2.length() == v00Var.b && file2.lastModified() == o10VarX.v) {
                        file = file2;
                    }
                }
            }
            if (file == null) {
                return ((mg5) downloadFileAttachWorker.d()).i(downloadFileAttachWorker.g().k);
            }
        }
        return file;
    }
}
