package defpackage;

import android.app.DownloadManager;
import java.io.File;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class vd5 extends l5e implements i26 {
    public final /* synthetic */ File X;
    public final /* synthetic */ wd5 Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd5(File file, wd5 wd5Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.X = file;
        this.Y = wd5Var;
        this.Z = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vd5 vd5Var = (vd5) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vd5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vd5(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wd5 wd5Var = this.Y;
        File file = this.X;
        wx3.H(obj);
        try {
            String strS = js.s(file.getName());
            if (strS == null || strS.length() == 0) {
                strS = "*/*";
            }
            String str = strS;
            boolean z = this.Z;
            Object systemService = wd5Var.a.getSystemService("download");
            DownloadManager downloadManager = systemService instanceof DownloadManager ? (DownloadManager) systemService : null;
            if (downloadManager != null) {
                downloadManager.addCompletedDownload(file.getName(), file.getName(), false, str, file.getAbsolutePath(), file.length(), z);
            }
        } catch (Throwable th) {
            udd.s(wd5.g, "fail!", th);
            wd5Var.getClass();
            k77 k77Var = wd5.f[1];
            ((r4a) ((g15) wd5Var.b.get())).c(new HandledException(th), false);
        }
        return jue.a;
    }
}
