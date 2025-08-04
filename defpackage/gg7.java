package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ru.ok.android.externcalls.sdk.stat.start.ConversationStartedStat;

/* loaded from: classes2.dex */
public final class gg7 implements al {
    public static final gg7 q;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;

    static {
        uf7 uf7Var = new uf7();
        uf7Var.a = "https";
        uf7Var.b = "max";
        uf7Var.c = "api.oneme.ru";
        uf7Var.d = "443";
        uf7Var.e = "max.ru";
        uf7Var.f = "api-test.oneme.ru";
        uf7Var.g = "api-tg.oneme.ru";
        uf7Var.h = "api";
        uf7Var.i = "chat";
        uf7Var.j = ConversationStartedStat.CALL_TYPE_JOIN;
        uf7Var.k = ConversationStartedStat.CALL_TYPE_JOIN;
        uf7Var.l = "joincall";
        uf7Var.m = "u";
        uf7Var.n = "stickerset";
        uf7Var.o = "startapp";
        uf7Var.p = ":folder";
        q = new gg7(uf7Var);
    }

    public gg7(uf7 uf7Var) {
        this.a = uf7Var.a;
        this.b = uf7Var.b;
        this.c = uf7Var.c;
        this.d = uf7Var.d;
        this.e = uf7Var.e;
        this.f = uf7Var.f;
        this.g = uf7Var.g;
        this.h = uf7Var.h;
        this.i = uf7Var.i;
        this.j = uf7Var.j;
        this.k = uf7Var.k;
        this.l = uf7Var.l;
        this.m = uf7Var.m;
        this.n = uf7Var.n;
        this.o = uf7Var.o;
        this.p = uf7Var.p;
    }

    public final String a(String str) {
        return new Uri.Builder().scheme(this.a).authority(this.e).appendPath(str.replace("@", "")).build().toString();
    }

    public final List b(t52 t52Var, Uri uri) {
        fg7 fg7VarC = c(uri, new tf7(this, 0));
        t52Var.e();
        ArrayList arrayList = null;
        for (i22 i22Var : t52Var.h.values()) {
            try {
                String str = i22Var.b.I;
                if (TextUtils.isEmpty(str) ? false : fg7VarC.equals(c(Uri.parse(str), new tf7(this, 0)))) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(i22Var);
                }
            } catch (Exception e) {
                udd.t("t52", "exception in traverse predicate: %s", e.getMessage());
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    public final fg7 c(Uri uri, v1b v1bVar) {
        boolean zTest;
        int i;
        List<String> pathSegments = e(uri).getPathSegments();
        int i2 = 0;
        String str = !pathSegments.isEmpty() ? pathSegments.get(0) : null;
        if (TextUtils.isEmpty(str)) {
            zTest = false;
        } else {
            try {
                zTest = v1bVar.test(str);
            } catch (Throwable th) {
                udd.s("gg7", "getLinkEntity: privacyPredicate fail", th);
            }
        }
        if (zTest) {
            while (true) {
                if (i2 >= pathSegments.size()) {
                    i = -1;
                    break;
                }
                if (pathSegments.get(i2).equals(this.j)) {
                    i = i2 + 1;
                    break;
                }
                i2++;
            }
            if (i != -1 && i < pathSegments.size()) {
                str = pathSegments.get(i);
            }
        }
        return new fg7(str, zTest);
    }

    public final boolean d(Uri uri) {
        if (uri == null) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        boolean zIsEmpty = TextUtils.isEmpty(uri.getScheme());
        String str = this.g;
        String str2 = this.f;
        String str3 = this.e;
        if (!zIsEmpty) {
            String host = uri.getHost();
            if (uri.getScheme().equalsIgnoreCase(this.b)) {
                if (TextUtils.isEmpty(host) || pathSegments.size() <= 0) {
                    return false;
                }
                if (!host.equalsIgnoreCase(this.i) && !host.equalsIgnoreCase(this.h)) {
                    return false;
                }
            } else {
                if (TextUtils.isEmpty(host) || pathSegments.size() <= 0) {
                    return false;
                }
                if (!host.equalsIgnoreCase(str3) && !host.equalsIgnoreCase(str2) && !host.equalsIgnoreCase(str)) {
                    return false;
                }
            }
        } else {
            if (pathSegments.isEmpty()) {
                return false;
            }
            String str4 = pathSegments.get(0);
            if (TextUtils.isEmpty(str4) || pathSegments.size() <= 1) {
                return false;
            }
            if (!str4.equalsIgnoreCase(str3) && !str4.equalsIgnoreCase(str2) && !str4.equalsIgnoreCase(str)) {
                return false;
            }
        }
        return true;
    }

    public final Uri e(Uri uri) {
        String string = uri.toString();
        boolean zStartsWith = string.startsWith(":");
        String str = this.b;
        if (!zStartsWith) {
            if (!string.startsWith(str + "://:")) {
                if (string.startsWith("@") || string.contains("://") || !TextUtils.isEmpty(uri.getScheme())) {
                    return uri;
                }
                return Uri.parse("https://" + uri);
            }
        }
        return am7.d(string.replace(str + "://:", ":"), str, null);
    }
}
