package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.InputStream;
import org.apache.http.HttpHost;

/* loaded from: classes2.dex */
public final class uea extends WebViewClient {
    public static final /* synthetic */ int d = 0;
    public final kmf a;
    public final ch5 b;
    public final r7e c = new r7e(new my9(29));

    public uea(kmf kmfVar, ch5 ch5Var) {
        this.a = kmfVar;
        this.b = ch5Var;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        Object kccVar;
        if (webView != null) {
            fyb fybVar = (fyb) this.c.getValue();
            Context context = webView.getContext();
            int i = wea.a;
            ThreadLocal threadLocal = fybVar.a;
            byte[] bArr = (byte[]) threadLocal.get();
            if (bArr == null) {
                bArr = new byte[65536];
                threadLocal.set(bArr);
            }
            try {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
                ThreadLocal threadLocal2 = fybVar.b;
                byte[] bArr2 = (byte[]) threadLocal2.get();
                if (bArr2 == null) {
                    bArr2 = new byte[4096];
                    threadLocal2.set(bArr2);
                }
                int i2 = 0;
                while (true) {
                    try {
                        int i3 = inputStreamOpenRawResource.read(bArr2, 0, bArr2.length);
                        if (i3 < 0) {
                            break;
                        }
                        int i4 = i2 + i3;
                        if (bArr.length < i4) {
                            byte[] bArr3 = new byte[bArr.length * 2];
                            System.arraycopy(bArr, 0, bArr3, 0, i2);
                            threadLocal.set(bArr3);
                            bArr = bArr3;
                        }
                        if (i3 > 0) {
                            System.arraycopy(bArr2, 0, bArr, i2, i3);
                            i2 = i4;
                        }
                    } finally {
                    }
                }
                urd.l(inputStreamOpenRawResource, null);
                kccVar = new String(bArr, 0, i2, e22.a);
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            String str2 = (String) (kccVar instanceof kcc ? null : kccVar);
            if (str2 != null) {
                webView.evaluateJavascript(str2, new tea(0));
            }
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        grd grdVar = this.a.H0;
        oia oiaVar = oia.a;
        oia oiaVar2 = oia.b;
        grdVar.getClass();
        grdVar.m(oiaVar, oiaVar2);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.a.H0.m(null, oia.a);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.a.H0.m(null, oia.o);
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        kmf kmfVar = this.a;
        if (((i03) kmfVar.Z).g.getBoolean("web_app:ssl_check", false)) {
            sslErrorHandler.proceed();
        } else {
            kmfVar.H0.m(null, oia.o);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        ch5 ch5Var = this.b;
        ch5Var.getClass();
        if (!hhd.f(url.getScheme(), HttpHost.DEFAULT_SCHEME_NAME) && !hhd.f(url.getScheme(), "https")) {
            try {
                ch5Var.a.startActivity(new Intent("android.intent.action.VIEW", url));
                return true;
            } catch (ActivityNotFoundException unused) {
                return true;
            } catch (Exception e) {
                udd.s("WebAppUrlInterceptor", "Unexpected exception when try to open activity by link", e);
            }
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }
}
