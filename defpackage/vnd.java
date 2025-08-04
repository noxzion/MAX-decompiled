package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class vnd implements und {
    public final String a = vnd.class.getName().concat("(DEF_SSL)");
    public final Context b;
    public final wnd c;
    public final nfc d;

    public vnd(Context context) {
        this.b = context.getApplicationContext();
        wnd wndVar = new wnd();
        this.c = wndVar;
        this.d = new nfc(27, wndVar);
    }
}
