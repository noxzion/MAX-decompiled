package defpackage;

import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class fq6 {
    public final j2b a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public fq6(j2b j2bVar, t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = j2bVar;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
    }

    public static String a(Uri uri) {
        if (!uri.isHierarchical()) {
            return uri.toString();
        }
        String queryParameter = uri.getQueryParameter("bid");
        String queryParameter2 = uri.getQueryParameter("t");
        return (TextUtils.isEmpty(queryParameter) || TextUtils.isEmpty(queryParameter2)) ? uri.toString() : me4.j("ok-image-cache:bid=", queryParameter, "&t=", queryParameter2);
    }
}
