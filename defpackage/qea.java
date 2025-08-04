package defpackage;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: classes2.dex */
public final class qea extends WebViewClient {
    public final /* synthetic */ rea a;
    public final /* synthetic */ sea b;

    public qea(rea reaVar, sea seaVar) {
        this.a = reaVar;
        this.b = seaVar;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        kmf kmfVar = this.a.a;
        kmfVar.getClass();
        taf.o(kmfVar.O0, new nlf(string));
        this.b.destroy();
        return true;
    }
}
