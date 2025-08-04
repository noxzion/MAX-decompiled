package defpackage;

import androidx.work.WorkRequest;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker;

/* loaded from: classes2.dex */
public final class ylf extends l5e implements i26 {
    public final /* synthetic */ kmf X;
    public final /* synthetic */ zif Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylf(kmf kmfVar, zif zifVar, long j, Continuation continuation) {
        super(2, continuation);
        this.X = kmfVar;
        this.Y = zifVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ylf ylfVar = (ylf) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ylfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ylf(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kmf kmfVar = this.X;
        jc5 jc5Var = (jc5) kmfVar.C0.getValue();
        zif zifVar = this.Y;
        String str = zifVar.d;
        long j = this.Z;
        long j2 = kmfVar.b;
        String str2 = zifVar.c;
        dee deeVar = new dee(str2, str, j, j2);
        jc5Var.getClass();
        udd.p("ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker", "start %s", deeVar);
        String str3 = "ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker/" + deeVar;
        bfa bfaVar = (bfa) ((bfa) ((bfa) new bfa(DownloadFileFromWebAppWorker.class).setExpedited(vga.a)).setBackoffCriteria(he0.b, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS)).addTag("ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker");
        wia[] wiaVarArr = {new wia("taskName", str3), new wia("requestId", Long.valueOf(j)), new wia("botId", Long.valueOf(j2)), new wia("fileName", str), new wia("fileUrl", str2)};
        x3a x3aVar = new x3a(9);
        for (int i = 0; i < 5; i++) {
            wia wiaVar = wiaVarArr[i];
            x3aVar.H(wiaVar.b, (String) wiaVar.a);
        }
        vc7 vc7VarB = jc5Var.a.b(str3, a35.b, (cfa) ((bfa) bfaVar.setInputData(x3aVar.k())).build(), false);
        vc7VarB.m();
        ez3.f(ez3.h(new ym5(vc7VarB.t.r(), null)), -1, 2);
        yif yifVar = yif.DOWNLOADING;
        us0 us0Var = zifVar.a;
        if (!us0Var.p()) {
            us0Var.n(yifVar);
        }
        kmfVar.T0.put(new Long(this.Z), zifVar);
        return jue.a;
    }
}
