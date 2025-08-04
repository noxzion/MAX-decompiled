package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public final class rsd implements jg9 {
    public final /* synthetic */ ssd a;

    public rsd(ssd ssdVar) {
        this.a = ssdVar;
    }

    @Override // defpackage.jg9
    public final void onFailed(Throwable th) {
        ssd ssdVar = this.a;
        ssdVar.b(ssdVar.f, th);
    }

    @Override // defpackage.jg9
    public final void onFinished(String str, File file, String str2) {
        ((x4a) this.a.c.getValue()).b().execute(new ncd(this, file, str2, 4));
    }
}
