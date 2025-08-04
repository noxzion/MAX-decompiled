package ru.ok.messages.video.fetcher.youtube.js;

import android.os.Handler;
import android.webkit.JavascriptInterface;
import androidx.annotation.Keep;
import defpackage.j8e;
import defpackage.nvf;
import defpackage.q36;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public class JavaScriptInterface {
    public final j8e a;

    public JavaScriptInterface(j8e j8eVar) {
        this.a = j8eVar;
    }

    @JavascriptInterface
    @Keep
    public void returnResultToJava(String str) {
        j8e j8eVar = this.a;
        nvf nvfVar = (nvf) ((AtomicReference) j8eVar.c).getAndSet(null);
        if (nvfVar == null) {
            return;
        }
        ((Handler) j8eVar.o).post(new q36(str, 7, nvfVar));
    }
}
