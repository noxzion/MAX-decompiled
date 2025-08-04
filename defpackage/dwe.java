package defpackage;

import java.io.File;
import one.me.sdk.transfer.domain.UploadException;

/* loaded from: classes2.dex */
public final /* synthetic */ class dwe implements of3, bid, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fwe b;

    public /* synthetic */ dwe(fwe fweVar, int i) {
        this.a = i;
        this.b = fweVar;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        udd.s("ewe", "removeUploadFromRepository: failed, data=" + this.b, (Throwable) obj);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 2:
                yxe yxeVar = (yxe) obj;
                fwe fweVar = this.b;
                String str = fweVar.a;
                yxeVar.getClass();
                pec pecVarA = pec.a(3, "SELECT * FROM uploads WHERE path=? AND upload_type=? AND last_modified=? LIMIT 1");
                if (str == null) {
                    pecVarA.W(1);
                } else {
                    pecVarA.f(1, str);
                }
                pecVarA.j(2, hr1.t(fweVar.c));
                pecVarA.j(3, fweVar.b);
                return new ox7(new wxe(yxeVar, pecVarA, 0));
            default:
                yxe yxeVar2 = (yxe) obj;
                fwe fweVar2 = this.b;
                String str2 = fweVar2.a;
                yxeVar2.getClass();
                return new y63(2, new xxe(yxeVar2, str2, fweVar2.c, fweVar2.b));
        }
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        Object kccVar;
        udd.q("ewe", "checkSourceFileChanged: started");
        fwe fweVar = this.b;
        try {
            kccVar = Long.valueOf(new File(fweVar.a).lastModified());
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            kccVar = 0L;
        }
        long jLongValue = ((Number) kccVar).longValue();
        boolean z = (jLongValue == 0 || jLongValue == fweVar.b) ? false : true;
        if (ihdVar.h()) {
            return;
        }
        if (z) {
            ihdVar.onError(new UploadException("failed to upload, file changed"));
        } else {
            udd.q("ewe", "checkSourceFileChanged: finished");
            ihdVar.a(fweVar);
        }
    }
}
