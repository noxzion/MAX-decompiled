package defpackage;

import androidx.work.WorkRequest;
import java.util.concurrent.TimeUnit;
import ru.ok.tamtam.upload.workers.DownloadFileAttachWorker;

/* loaded from: classes2.dex */
public final class jc5 {
    public final mtf a;

    public jc5(mtf mtfVar) {
        this.a = mtfVar;
    }

    public final void a(ude udeVar) {
        udd.p("ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", "start %s", udeVar);
        StringBuilder sb = new StringBuilder("TaskAttachDownloadData{messageId=");
        long j = udeVar.a;
        sb.append(j);
        sb.append(", attachId='");
        String str = udeVar.b;
        sb.append(str);
        sb.append("', videoId=");
        long j2 = udeVar.c;
        sb.append(j2);
        sb.append(", audioId=");
        long j3 = udeVar.d;
        sb.append(j3);
        sb.append(", mp4GifId=");
        long j4 = udeVar.e;
        sb.append(j4);
        sb.append(", stickerId=");
        long j5 = udeVar.f;
        sb.append(j5);
        sb.append(", fileId=");
        long j6 = udeVar.j;
        sb.append(j6);
        sb.append(", fileName='");
        String str2 = udeVar.k;
        String strH = rf0.h("ru.ok.tamtam.upload.workers.DownloadFileAttachWorker/", wn6.l(sb, str2, "'}"));
        bfa bfaVar = (bfa) ((bfa) ((bfa) new bfa(DownloadFileAttachWorker.class).setExpedited(vga.a)).setBackoffCriteria(he0.b, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS)).addTag("ru.ok.tamtam.upload.workers.DownloadFileAttachWorker");
        wia[] wiaVarArr = {new wia("taskName", strH), new wia("messageId", Long.valueOf(j)), new wia("attachId", str), new wia("videoId", Long.valueOf(j2)), new wia("audioId", Long.valueOf(j3)), new wia("mp4GifId", Long.valueOf(j4)), new wia("stickerId", Long.valueOf(j5)), new wia("url", udeVar.g), new wia("notifyProgress", Boolean.valueOf(udeVar.h)), new wia("checkAutoLoadConnection", Boolean.valueOf(udeVar.i)), new wia("fileId", Long.valueOf(j6)), new wia("fileName", str2), new wia("invalidateCount", Integer.valueOf(udeVar.l)), new wia("useOriginalExtension", Boolean.valueOf(udeVar.m)), new wia("notCopyVideoToGallery", Boolean.valueOf(udeVar.n))};
        x3a x3aVar = new x3a(9);
        for (int i = 0; i < 15; i++) {
            wia wiaVar = wiaVarArr[i];
            x3aVar.H(wiaVar.b, (String) wiaVar.a);
        }
        vc7 vc7VarB = this.a.b(strH, a35.b, (cfa) ((bfa) bfaVar.setInputData(x3aVar.k())).build(), false);
        vc7VarB.m();
        ez3.f(ez3.h(new ym5(vc7VarB.t.r(), null)), -1, 2);
    }
}
