package defpackage;

import android.net.Uri;
import android.os.Message;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* loaded from: classes2.dex */
public final class rea extends WebChromeClient {
    public final kmf a;

    public rea(kmf kmfVar) {
        this.a = kmfVar;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        sea seaVar = new sea(webView.getContext(), null, 0, 14);
        seaVar.setWebViewClient(new qea(this, seaVar));
        ((WebView.WebViewTransport) (message != null ? message.obj : null)).setWebView(seaVar);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        sea seaVar = webView instanceof sea ? (sea) webView : null;
        if (seaVar == null) {
            return false;
        }
        ValueCallback<Uri[]> filePathCallback = seaVar.getFilePathCallback();
        if (filePathCallback != null) {
            filePathCallback.onReceiveValue(null);
        }
        seaVar.setFilePathCallback(valueCallback);
        kmf kmfVar = this.a;
        kmfVar.getClass();
        taf.o(kmfVar.O0, new slf(fileChooserParams));
        return true;
    }
}
