package defpackage;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class yae implements wzc {
    public static final /* synthetic */ int j = 0;
    public final rf4 a;
    public final g15 b;
    public volatile boolean c;
    public final boolean d;
    public final t97 e;
    public volatile String f;
    public volatile List g;
    public final String h;
    public qw9 i;

    public yae(rf4 rf4Var, g15 g15Var, xzc xzcVar, r7e r7eVar) {
        this.a = rf4Var;
        this.b = g15Var;
        vqc vqcVar = (vqc) xzcVar;
        vqcVar.getClass();
        this.d = t14.a((int) vqcVar.o(PmsKey.f24debugmode, (long) 0)) != t14.DISABLED;
        this.e = r7eVar;
        f(ete.c(vqcVar.v(PmsKey.proxy, null)));
        List listG = vqcVar.g(PmsKey.f93proxydomains.name(), hw4.a);
        synchronized (this) {
            this.g = listG;
        }
        StringBuilder sb = new StringBuilder("OKMessages/");
        sb.append(rf4Var.h().b);
        sb.append(" (");
        sb.append(rf4Var.h().e);
        sb.append("; ");
        sb.append(rf4Var.h().h);
        sb.append("; ");
        String strL = wn6.l(sb, rf4Var.h().i, ")");
        try {
            this.h = URLEncoder.encode(strL, Charset.defaultCharset().name());
        } catch (UnsupportedEncodingException unused) {
            this.h = strL;
        }
    }

    public static void c(yae yaeVar, u93 u93Var, boolean z) {
        if (r1g.p(yaeVar.f)) {
            yaeVar.b.a(new IllegalStateException("proxy is null or empty!"));
            u93Var.k(z ? 443 : 80);
        } else {
            u93Var.h(yaeVar.f);
            u93Var.k(z ? 443 : 80);
        }
    }

    @Override // defpackage.wzc
    public final void a(String str, String str2) {
        f(str2);
    }

    @Override // defpackage.wzc
    public final void b(List list, List list2) {
        synchronized (this) {
            this.g = list2;
        }
    }

    public final boolean d(String str) {
        if (r1g.p(str)) {
            return false;
        }
        for (String str2 : this.g) {
            if (str.equals(str2)) {
                return true;
            }
            if (str.endsWith("." + str2)) {
                return true;
            }
        }
        return false;
    }

    public final qw9 e() {
        int i = 1;
        if (this.i == null) {
            pw9 pw9Var = new pw9();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            pw9Var.y = nze.b(timeUnit);
            pw9Var.z = nze.b(timeUnit);
            ExecutorService executorService = (ExecutorService) this.e.getValue();
            stf stfVar = new stf(7);
            stfVar.a = executorService;
            pw9Var.a = stfVar;
            pw9Var.x = nze.b(timeUnit);
            pw9Var.c.add(new xae(this, i));
            xae xaeVar = new xae(this, 0);
            ArrayList arrayList = pw9Var.d;
            arrayList.add(xaeVar);
            if (this.d) {
                arrayList.add(new qq0(i, "yae"));
            } else {
                this.a.e();
            }
            this.i = new qw9(pw9Var);
        }
        return this.i;
    }

    public final synchronized void f(String str) {
        this.c = !r1g.p(str);
        this.f = str;
    }
}
