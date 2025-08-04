package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.UploadFileAttachWorker;

/* loaded from: classes2.dex */
public final class zwe extends l5e implements i26 {
    public int X;
    public final /* synthetic */ UploadFileAttachWorker Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zwe(UploadFileAttachWorker uploadFileAttachWorker, Continuation continuation) {
        super(2, continuation);
        this.Y = uploadFileAttachWorker;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zwe) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zwe(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        UploadFileAttachWorker uploadFileAttachWorker = this.Y;
        try {
            if (i == 0) {
                wx3.H(obj);
                udd.p("UploadFileAttachWorker", "save %s", uploadFileAttachWorker.c());
                w63 w63Var = new w63(((ft8) uploadFileAttachWorker.b.getValue()).b(), 2, new ss8(1, uploadFileAttachWorker.c()));
                this.X = 1;
                if (e07.c(w63Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            udd.p("UploadFileAttachWorker", "save finish %s", uploadFileAttachWorker.c());
        } catch (Throwable th) {
            udd.s("UploadFileAttachWorker", "save failed!", th);
        }
        return jue.a;
    }
}
