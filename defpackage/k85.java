package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import one.me.webview.FaqWebViewWidget;

/* loaded from: classes2.dex */
public final class k85 extends WebViewClient {
    public final /* synthetic */ FaqWebViewWidget a;

    public k85(FaqWebViewWidget faqWebViewWidget) {
        this.a = faqWebViewWidget;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null) {
            String scheme = url.getScheme();
            FaqWebViewWidget faqWebViewWidget = this.a;
            if (scheme != null && h0e.R(scheme, "mailto", false)) {
                k77[] k77VarArr = FaqWebViewWidget.Z;
                faqWebViewWidget.c.o1(faqWebViewWidget, FaqWebViewWidget.Z[1], xs7.E(faqWebViewWidget.getViewLifecycleScope(), null, ru3.b, new m85(faqWebViewWidget, null), 1));
                return true;
            }
            String scheme2 = url.getScheme();
            if (scheme2 != null && h0e.R(scheme2, ((gg7) ((al) faqWebViewWidget.o.getValue())).b, false)) {
                k77[] k77VarArr2 = FaqWebViewWidget.Z;
                try {
                    faqWebViewWidget.startActivity(new Intent("android.intent.action.VIEW", url));
                } catch (ActivityNotFoundException e) {
                    udd.s(FaqWebViewWidget.class.getName(), "error handleUrl - " + url + ": " + e.getMessage(), e);
                }
                return true;
            }
        }
        return false;
    }
}
