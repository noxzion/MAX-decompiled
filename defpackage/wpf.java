package defpackage;

import android.webkit.JavascriptInterface;

/* loaded from: classes2.dex */
public final class wpf {
    public final kmf a;

    public wpf(kmf kmfVar) {
        this.a = kmfVar;
    }

    @JavascriptInterface
    public final void postEvent(String str, String str2) {
        b0d b0dVar = this.a.G0;
        xs7.E((ou3) b0dVar.b, ((n3a) ((pae) b0dVar.c)).a(), null, new k57(str, str2, b0dVar, null), 2);
    }

    @JavascriptInterface
    public final void resolveShare(String str, byte[] bArr, String str2, String str3) {
        kmf kmfVar = this.a;
        kmfVar.getClass();
        taf.n(kmfVar, null, null, new dmf(kmfVar, str, bArr, str2, str3, null), 3);
    }
}
