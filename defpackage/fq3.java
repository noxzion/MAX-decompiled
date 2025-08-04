package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class fq3 implements t55, u97 {
    public static zzd c;
    public static zzd o;
    public final Object a;
    public volatile Object b;

    public /* synthetic */ fq3(Object obj) {
        this.a = obj;
    }

    public Uri a(fl flVar) {
        Uri uri = flVar.getUri();
        if (!hhd.f(uri.getScheme(), "ok")) {
            return uri;
        }
        Uri uriU = ((rl6) this.b).u(uri.getAuthority());
        Uri.Builder builderEncodedAuthority = uri.buildUpon().scheme(uriU.getScheme()).encodedAuthority(uriU.getEncodedAuthority());
        String encodedPath = uriU.getEncodedPath();
        String encodedPath2 = uri.getEncodedPath();
        if (encodedPath == null || encodedPath.length() == 0 || encodedPath.equals("/")) {
            encodedPath = encodedPath2;
        } else if (encodedPath2 != null && encodedPath2.length() != 0 && !encodedPath2.equals("/")) {
            if (encodedPath.charAt(encodedPath.length() - 1) == '/') {
                encodedPath = encodedPath.substring(0, encodedPath.length() - 1);
            }
            encodedPath = encodedPath.concat(encodedPath2);
        }
        Uri.Builder builderEncodedPath = builderEncodedAuthority.encodedPath(encodedPath);
        String encodedQuery = uriU.getEncodedQuery();
        String encodedQuery2 = uri.getEncodedQuery();
        if (encodedQuery != null && encodedQuery.length() != 0) {
            if (encodedQuery2 != null && encodedQuery.length() != 0) {
                encodedQuery = encodedQuery + '&' + encodedQuery2;
            }
            encodedQuery2 = encodedQuery;
        }
        return builderEncodedPath.encodedQuery(encodedQuery2).build();
    }

    public Logger b() {
        Logger logger = (Logger) this.b;
        if (logger != null) {
            return logger;
        }
        synchronized (this) {
            try {
                Logger logger2 = (Logger) this.b;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger((String) this.a);
                this.b = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.io.OutputStream r11, defpackage.fl r12, defpackage.wk r13, int r14) throws java.io.IOException, ru.ok.android.api.core.ApiRequestException {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fq3.c(java.io.OutputStream, fl, wk, int):void");
    }

    @Override // defpackage.t55
    public void e() {
        ((ya3) this.a).setSessionInfo(null);
        this.b = null;
    }

    @Override // defpackage.t55
    public ppc f() {
        String str;
        String str2;
        if (((ppc) this.b) == null) {
            xa3 sessionInfo = ((ya3) this.a).getSessionInfo();
            ppc ppcVarD = ppc.c.b(((ya3) this.a).getAppKey()).d(Uri.parse(((ya3) this.a).getBaseEndpoint()));
            if (sessionInfo != null && (str = sessionInfo.a) != null && (str2 = sessionInfo.b) != null) {
                ppcVarD = ppcVarD.c(str, str2);
            }
            this.b = ppcVarD;
        }
        return (ppc) this.b;
    }

    @Override // defpackage.t55
    public void g(ppc ppcVar) {
        this.b = ppcVar;
        Uri uriA = ((ppc) this.b).a();
        ((ya3) this.a).setSessionInfo(new xa3(((ppc) this.b).a.d, ((ppc) this.b).a.e, uriA == null ? null : uriA.toString(), ((ppc) this.b).a.c));
    }

    @Override // defpackage.u97
    public Object get() {
        Object obj = this.b;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.b;
                    if (obj == null) {
                        obj = ((r3e) this.a).get();
                        this.b = obj;
                    }
                } finally {
                }
            }
        }
        return obj;
    }

    public fq3(Class cls) {
        this.a = cls.getName();
    }

    public fq3(int i) {
        switch (i) {
            case 2:
                this.b = rl6.x;
                this.a = new ArrayList();
                break;
            default:
                this.a = new CopyOnWriteArraySet();
                break;
        }
    }
}
