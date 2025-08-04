package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker;

/* loaded from: classes2.dex */
public final class fl4 extends l5e implements i26 {
    public final /* synthetic */ DownloadFileFromWebAppWorker X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl4(DownloadFileFromWebAppWorker downloadFileFromWebAppWorker, Continuation continuation) {
        super(2, continuation);
        this.X = downloadFileFromWebAppWorker;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fl4) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fl4(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.X;
        return ((mg5) ((bf5) downloadFileFromWebAppWorker.c.getValue())).i(downloadFileFromWebAppWorker.c().d);
    }
}
