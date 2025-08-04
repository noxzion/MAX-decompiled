package defpackage;

import androidx.work.WorkRequest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.http.cookie.ClientCookie;
import ru.ok.tamtam.upload.workers.UploadFileAttachWorker;

/* loaded from: classes2.dex */
public final class uc5 {
    public final mtf a;
    public final nj4 b;
    public final nj4 c;

    public uc5(mtf mtfVar, nj4 nj4Var, nj4 nj4Var2) {
        this.a = mtfVar;
        this.b = nj4Var;
        this.c = nj4Var2;
    }

    public final void a(long j) {
        int i = 3;
        int i2 = 2;
        try {
            List list = (List) new jx7(new au9(new lx7(new jx7(((ft8) this.c.get()).b(), i2, new f00(j, 24)), new dd9(i), 0), new be8(16), i).v(), i2, new be8(18)).d(hw4.a);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dr8 dr8Var = ((ys8) it.next()).a;
                this.a.c("UploadFileAttachWorker:" + dr8Var.b + ":" + dr8Var.a + ":" + dr8Var.c);
            }
            udd.p("uc5", "success! cancel attach %d uploads", Integer.valueOf(list.size()));
        } catch (Throwable th) {
            udd.s("uc5", "failure to cancel attach uploads", th);
        }
    }

    public final void b(long j) {
        int i = 2;
        try {
            phd phdVarA = ((om4) this.b.get()).a();
            le4 le4Var = new le4();
            le4Var.a = j;
            List list = (List) new jx7(new au9(new lx7(new jx7(phdVarA, i, le4Var), dr9.c, 0), smc.c, 3).v(), i, xhd.b).b();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    yl4 yl4Var = ((fm4) it.next()).a;
                    this.a.c("UploadDraftMediaWorker/" + yl4Var.a + ":" + yl4Var.b);
                }
            }
            udd.p("uc5", "success! cancel draft %d uploads", list != null ? Integer.valueOf(list.size()) : null);
        } catch (Exception e) {
            udd.s("uc5", "failure in cancelling draft uploads other workers", e);
        }
    }

    public final void c(o2 o2Var, long j, long j2, String str) {
        f3f f3fVar;
        int i = o2Var.a;
        int i2 = 7;
        if (i != 1) {
            i2 = i != 2 ? i != 3 ? i != 7 ? i != 10 ? i != 11 ? 1 : 9 : 8 : 5 : 2 : 6;
        } else if (!(o2Var instanceof r65)) {
            i2 = 3;
        }
        if (i2 == 1) {
            udd.t("FileAttachUploader", "upload: failed, unknown media type = %s", Integer.valueOf(i));
            return;
        }
        dr8 dr8Var = new dr8(j, str, j2);
        xs8 xs8Var = new xs8();
        xs8Var.a = dr8Var;
        xs8Var.d = i2;
        xs8Var.b = o2Var.a();
        xs8Var.c = lp.x(o2Var.a());
        if (o2Var instanceof g5f) {
            f3f f3fVar2 = ((g5f) o2Var).c;
            qjb qjbVar = f3fVar2.a;
            l10 l10Var = new l10(1);
            l10Var.a = qjbVar;
            l10Var.b = f3fVar2.b;
            l10Var.c = f3fVar2.c;
            l10Var.d = f3fVar2.d;
            f3fVar = new f3f(l10Var);
        } else {
            f3fVar = null;
        }
        xs8Var.e = f3fVar;
        d(new ys8(xs8Var));
    }

    public final void d(ys8 ys8Var) {
        udd.p("UploadFileAttachWorker", "start %s", ys8Var);
        StringBuilder sb = new StringBuilder("UploadFileAttachWorker:");
        dr8 dr8Var = ys8Var.a;
        sb.append(dr8Var.b);
        sb.append(":");
        long j = dr8Var.a;
        sb.append(j);
        sb.append(":");
        String str = dr8Var.c;
        sb.append(str);
        String string = sb.toString();
        bfa bfaVar = (bfa) ((bfa) ((bfa) new bfa(UploadFileAttachWorker.class).setExpedited(vga.a)).setBackoffCriteria(he0.b, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS)).addTag("UploadFileAttachWorker");
        HashMap map = new HashMap();
        map.put("workName", string);
        map.put("key.messageId", Long.valueOf(j));
        map.put("key.chatId", Long.valueOf(dr8Var.b));
        map.put("key.attachLocalId", str);
        map.put(ClientCookie.PATH_ATTR, ys8Var.b);
        map.put("lastModified", Long.valueOf(ys8Var.c));
        map.put("uploadType", sxe.q(ys8Var.d));
        map.put("attachLocalId", ys8Var.f);
        f3f f3fVar = ys8Var.e;
        if (f3fVar != null) {
            map.put("messageUpload.videoConvertOptions", true);
            map.put("messageUpload.videoConvertOptions.quality", f3fVar.a.name());
            map.put("messageUpload.videoConvertOptions.startTrimPosition", Float.valueOf(f3fVar.b));
            map.put("messageUpload.videoConvertOptions.endTrimPosition", Float.valueOf(f3fVar.c));
            map.put("messageUpload.videoConvertOptions.mute", Boolean.valueOf(f3fVar.d));
        }
        zy3 zy3Var = new zy3(map);
        zy3.f(zy3Var);
        cfa cfaVar = (cfa) ((bfa) bfaVar.setInputData(zy3Var)).build();
        this.a.b(string, a35.b, cfaVar, false).m();
    }
}
