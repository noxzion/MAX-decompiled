package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.UploadDraftMediaWorker;

/* loaded from: classes2.dex */
public final class lwe extends l5e implements i26 {
    public int X;
    public final /* synthetic */ UploadDraftMediaWorker Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lwe(UploadDraftMediaWorker uploadDraftMediaWorker, Continuation continuation) {
        super(2, continuation);
        this.Y = uploadDraftMediaWorker;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((lwe) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new lwe(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        UploadDraftMediaWorker uploadDraftMediaWorker = this.Y;
        try {
            if (i == 0) {
                wx3.H(obj);
                w63 w63Var = new w63(((om4) uploadDraftMediaWorker.b.getValue()).a(), 2, new mb1(9, uploadDraftMediaWorker.d()));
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
            udd.q("UploadDraftMediaWorker", "storeDraftUpload: finish store upload = " + uploadDraftMediaWorker.d());
        } catch (Throwable th) {
            udd.s("UploadDraftMediaWorker", "storeDraftUpload: failed", th);
        }
        return jue.a;
    }
}
