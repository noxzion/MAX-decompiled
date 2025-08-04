package defpackage;

import java.io.File;
import ru.ok.tamtam.upload.workers.UploadExternalGifWorker;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class uwe implements bm6 {
    public final /* synthetic */ UploadExternalGifWorker a;

    public uwe(UploadExternalGifWorker uploadExternalGifWorker) {
        this.a = uploadExternalGifWorker;
    }

    @Override // defpackage.bm6
    public final void a() {
        udd.s("ru.ok.tamtam.upload.workers.UploadExternalGifWorker", "onFileDownloadFailed", null);
        this.a.D0 = hk9.Z;
    }

    @Override // defpackage.bm6
    public final void b() {
        udd.s("ru.ok.tamtam.upload.workers.UploadExternalGifWorker", "onUrlExpired", null);
        ((r4a) ((g15) this.a.A0.getValue())).c(new HandledException("Tenor gif url expired"), true);
        this.a.D0 = kk9.z0;
    }

    @Override // defpackage.bm6
    public final void d() {
        udd.q("ru.ok.tamtam.upload.workers.UploadExternalGifWorker", "onFileDownloadCancelled");
        this.a.D0 = gk9.Y;
    }

    @Override // defpackage.bm6
    public final void e(File file) throws IllegalArgumentException {
        udd.q("ru.ok.tamtam.upload.workers.UploadExternalGifWorker", "onFileDownloadCompleted");
        ((jee) this.a.w0.getValue()).d(this.a.d().a);
        UploadExternalGifWorker.c(this.a);
        vo8 vo8VarQ = ((to8) this.a.o.getValue()).q(this.a.d().d);
        if (vo8VarQ == null || vo8VarQ.z0 == ls8.DELETED) {
            udd.q("ru.ok.tamtam.upload.workers.UploadExternalGifWorker", "onFileDownloadCompleted: Message was deleted");
            this.a.D0 = qwe.a;
            return;
        }
        File fileL = ((mg5) ((bf5) this.a.c.getValue())).l(this.a.d().f);
        if (!lp.n(fileL)) {
            ((xh0) ((u98) this.a.x0.getValue())).b(file, fileL);
        }
        this.a.D0 = new pwe(new r65(file.getAbsolutePath(), 0, 0, null, null, null));
    }

    @Override // defpackage.bm6
    public final String getDownloadContext() {
        UploadExternalGifWorker uploadExternalGifWorker = this.a;
        return uploadExternalGifWorker.d().d + "_" + uploadExternalGifWorker.d().c;
    }

    @Override // defpackage.bm6
    public final void j() {
        udd.s("ru.ok.tamtam.upload.workers.UploadExternalGifWorker", "onFileDownloadInterrupted: Can't download video", null);
        ((jee) this.a.w0.getValue()).n(this.a.d().a, lee.c);
        this.a.D0 = jk9.z0;
    }

    @Override // defpackage.bm6
    public final void k(float f, long j) {
        udd.q("ru.ok.tamtam.upload.workers.UploadExternalGifWorker", "onFileDownloadProgress progress = %s " + f);
        long jNanoTime = System.nanoTime();
        if ((f > 0.0f || f < 100.0f) && Math.abs(jNanoTime - this.a.C0) < 500000000) {
            udd.q("ru.ok.tamtam.upload.workers.UploadExternalGifWorker", "Skip progress");
            return;
        }
        UploadExternalGifWorker uploadExternalGifWorker = this.a;
        uploadExternalGifWorker.C0 = jNanoTime;
        vo8 vo8VarQ = ((to8) uploadExternalGifWorker.o.getValue()).q(this.a.d().d);
        if (vo8VarQ != null && vo8VarQ.z0 != ls8.DELETED) {
            this.a.D0 = new rwe(f, vo8VarQ.o);
            return;
        }
        udd.q("ru.ok.tamtam.upload.workers.UploadExternalGifWorker", "onFileDownloadProgress: Message was deleted");
        ((cm6) this.a.Y.getValue()).a(((mg5) ((bf5) this.a.c.getValue())).n(this.a.d().f), this.a.d().f);
        ((jee) this.a.w0.getValue()).d(this.a.d().a);
        UploadExternalGifWorker.c(this.a);
    }
}
