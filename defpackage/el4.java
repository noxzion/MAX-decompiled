package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker;

/* loaded from: classes2.dex */
public final class el4 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ DownloadFileFromWebAppWorker Y;
    public int Z;
    public DownloadFileFromWebAppWorker o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el4(DownloadFileFromWebAppWorker downloadFileFromWebAppWorker, Continuation continuation) {
        super(continuation);
        this.Y = downloadFileFromWebAppWorker;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.doForegroundWork(this);
    }
}
