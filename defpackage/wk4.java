package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.DownloadFileAttachWorker;

/* loaded from: classes2.dex */
public final class wk4 extends er3 {
    public vo8 X;
    public long Y;
    public /* synthetic */ Object Z;
    public DownloadFileAttachWorker o;
    public final /* synthetic */ DownloadFileAttachWorker w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk4(DownloadFileAttachWorker downloadFileAttachWorker, Continuation continuation) {
        super(continuation);
        this.w0 = downloadFileAttachWorker;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.h(null, null, 0, 0L, 0L, null, this);
    }
}
