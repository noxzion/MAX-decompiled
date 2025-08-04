package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.UploadFileAttachWorker;

/* loaded from: classes2.dex */
public final class bxe extends l5e implements i26 {
    public final /* synthetic */ UploadFileAttachWorker X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxe(UploadFileAttachWorker uploadFileAttachWorker, Continuation continuation) {
        super(2, continuation);
        this.X = uploadFileAttachWorker;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bxe) n((bt8) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bxe(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return Boolean.valueOf(!(this.X.G0 instanceof dh7));
    }
}
