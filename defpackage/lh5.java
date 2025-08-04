package defpackage;

import android.net.TrafficStats;
import com.google.firebase.installations.FirebaseInstallationsException;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.apache.http.auth.AUTH;
import org.apache.http.client.methods.HttpPost;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes.dex */
public final class lh5 implements mh5 {
    public static final Object m = new Object();
    public final ih5 a;
    public final jh5 b;
    public final nu7 c;
    public final qze d;
    public final v97 e;
    public final lxb f;
    public final Object g;
    public final ExecutorService h;
    public final Executor i;
    public String j;
    public final HashSet k;
    public final ArrayList l;

    static {
        new AtomicInteger(1);
    }

    public lh5(ih5 ih5Var, jib jibVar, ExecutorService executorService, qyc qycVar) {
        ih5Var.a();
        jh5 jh5Var = new jh5(ih5Var.a, jibVar);
        nu7 nu7Var = new nu7();
        nu7Var.b = ih5Var;
        if (dr9.Y == null) {
            dr9.Y = new dr9(17);
        }
        dr9 dr9Var = dr9.Y;
        if (qze.d == null) {
            qze.d = new qze(dr9Var);
        }
        qze qzeVar = qze.d;
        v97 v97Var = new v97(new h83(2, ih5Var));
        lxb lxbVar = new lxb();
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = ih5Var;
        this.b = jh5Var;
        this.c = nu7Var;
        this.d = qzeVar;
        this.e = v97Var;
        this.f = lxbVar;
        this.h = executorService;
        this.i = qycVar;
    }

    /* JADX WARN: Finally extract failed */
    public final void a() {
        ha0 ha0VarA;
        synchronized (m) {
            try {
                ih5 ih5Var = this.a;
                ih5Var.a();
                afc afcVarI = afc.i(ih5Var.a);
                try {
                    ha0VarA = this.c.A();
                    int i = ha0VarA.b;
                    boolean z = true;
                    if (i != 2 && i != 1) {
                        z = false;
                    }
                    if (z) {
                        String strF = f(ha0VarA);
                        nu7 nu7Var = this.c;
                        ga0 ga0VarA = ha0VarA.a();
                        ga0VarA.a = strF;
                        ga0VarA.b = 3;
                        ha0VarA = ga0VarA.a();
                        nu7Var.u(ha0VarA);
                    }
                    if (afcVarI != null) {
                        afcVarI.F();
                    }
                } catch (Throwable th) {
                    if (afcVarI != null) {
                        afcVarI.F();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        i(ha0VarA);
        this.i.execute(new t50(9, this));
    }

    public final ha0 b(ha0 ha0Var) {
        int responseCode;
        gb0 gb0VarF;
        ih5 ih5Var = this.a;
        ih5Var.a();
        String str = ih5Var.c.a;
        String str2 = ha0Var.a;
        ih5 ih5Var2 = this.a;
        ih5Var2.a();
        String str3 = ih5Var2.c.g;
        String str4 = ha0Var.d;
        jh5 jh5Var = this.b;
        rac racVar = jh5Var.c;
        if (!racVar.a()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = jh5.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionC = jh5Var.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod(HttpPost.METHOD_NAME);
                    httpURLConnectionC.addRequestProperty(AUTH.WWW_AUTH_RESP, "FIS_v2 " + str4);
                    httpURLConnectionC.setDoOutput(true);
                    jh5.h(httpURLConnectionC);
                    responseCode = httpURLConnectionC.getResponseCode();
                    racVar.b(responseCode);
                } catch (IOException | AssertionError unused) {
                }
                if (responseCode >= 200 && responseCode < 300) {
                    gb0VarF = jh5.f(httpURLConnectionC);
                } else {
                    jh5.b(httpURLConnectionC, null, str, str3);
                    if (responseCode == 401 || responseCode == 404) {
                        jn jnVarA = gb0.a();
                        jnVarA.b = 3;
                        gb0VarF = jnVarA.j();
                    } else {
                        if (responseCode == 429) {
                            throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            jn jnVarA2 = gb0.a();
                            jnVarA2.b = 2;
                            gb0VarF = jnVarA2.j();
                        }
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                }
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                int iT = hr1.t(gb0VarF.c);
                if (iT == 0) {
                    qze qzeVar = this.d;
                    qzeVar.getClass();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    qzeVar.a.getClass();
                    long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                    ga0 ga0VarA = ha0Var.a();
                    ga0VarA.c = gb0VarF.a;
                    ga0VarA.f = Long.valueOf(gb0VarF.b);
                    ga0VarA.g = Long.valueOf(seconds);
                    return ga0VarA.a();
                }
                if (iT == 1) {
                    ga0 ga0VarA2 = ha0Var.a();
                    ga0VarA2.e = "BAD CONFIG";
                    ga0VarA2.b = 5;
                    return ga0VarA2.a();
                }
                if (iT != 2) {
                    throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
                }
                synchronized (this) {
                    this.j = null;
                }
                ga0 ga0VarA3 = ha0Var.a();
                ga0VarA3.b = 2;
                return ga0VarA3.a();
            } catch (Throwable th) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final n6g c() {
        String str;
        e();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return gwf.o(str);
        }
        vde vdeVar = new vde();
        h86 h86Var = new h86(vdeVar);
        synchronized (this.g) {
            this.l.add(h86Var);
        }
        n6g n6gVar = vdeVar.a;
        this.h.execute(new kh5(this, 0));
        return n6gVar;
    }

    public final n6g d() {
        e();
        vde vdeVar = new vde();
        o76 o76Var = new o76(this.d, vdeVar);
        synchronized (this.g) {
            this.l.add(o76Var);
        }
        this.h.execute(new kh5(this, 1));
        return vdeVar.a;
    }

    public final void e() {
        ih5 ih5Var = this.a;
        ih5Var.a();
        a24.l(ih5Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ih5Var.a();
        a24.l(ih5Var.c.g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ih5Var.a();
        a24.l(ih5Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ih5Var.a();
        String str = ih5Var.c.b;
        Pattern pattern = qze.c;
        a24.h("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        ih5Var.a();
        a24.h("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", qze.c.matcher(ih5Var.c.a).matches());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String f(defpackage.ha0 r6) {
        /*
            r5 = this;
            ih5 r0 = r5.a
            r0.a()
            java.lang.String r0 = r0.b
            java.lang.String r1 = "CHIME_ANDROID_SDK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e
            ih5 r0 = r5.a
            r0.a()
            java.lang.String r1 = "[DEFAULT]"
            java.lang.String r0 = r0.b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5b
        L1e:
            r0 = 1
            int r6 = r6.b
            if (r6 != r0) goto L5b
            v97 r6 = r5.e
            java.lang.Object r6 = r6.get()
            ep6 r6 = (defpackage.ep6) r6
            android.content.SharedPreferences r0 = r6.a
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r6.a     // Catch: java.lang.Throwable -> L3f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L3f
            android.content.SharedPreferences r2 = r6.a     // Catch: java.lang.Throwable -> L56
            java.lang.String r3 = "|S|id"
            r4 = 0
            java.lang.String r2 = r2.getString(r3, r4)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L41
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            goto L46
        L3f:
            r5 = move-exception
            goto L59
        L41:
            java.lang.String r2 = r6.a()     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
        L46:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto L55
            lxb r5 = r5.f
            r5.getClass()
            java.lang.String r2 = defpackage.lxb.a()
        L55:
            return r2
        L56:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            throw r5     // Catch: java.lang.Throwable -> L3f
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            throw r5
        L5b:
            lxb r5 = r5.f
            r5.getClass()
            java.lang.String r5 = defpackage.lxb.a()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh5.f(ha0):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [jh5] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [s90] */
    public final ha0 g(ha0 ha0Var) {
        int responseCode;
        String str = ha0Var.a;
        String string = null;
        if (str != null && str.length() == 11) {
            ep6 ep6Var = (ep6) this.e.get();
            synchronized (ep6Var.a) {
                try {
                    String[] strArr = ep6.c;
                    int i = 0;
                    while (true) {
                        if (i < 4) {
                            String str2 = strArr[i];
                            String string2 = ep6Var.a.getString("|T|" + ep6Var.b + "|" + str2, null);
                            if (string2 == null || string2.isEmpty()) {
                                i++;
                            } else if (string2.startsWith("{")) {
                                try {
                                    string = new JSONObject(string2).getString(ApiProtocol.KEY_TOKEN);
                                } catch (JSONException unused) {
                                }
                            } else {
                                string = string2;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        jh5 jh5Var = this.b;
        ih5 ih5Var = this.a;
        ih5Var.a();
        String str3 = ih5Var.c.a;
        String str4 = ha0Var.a;
        ih5 ih5Var2 = this.a;
        ih5Var2.a();
        String str5 = ih5Var2.c.g;
        ih5 ih5Var3 = this.a;
        ih5Var3.a();
        String str6 = ih5Var3.c.b;
        rac racVar = jh5Var.c;
        if (!racVar.a()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = jh5.a("projects/" + str5 + "/installations");
        int i2 = 0;
        s90 s90Var = jh5Var;
        while (i2 <= 1) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = s90Var.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod(HttpPost.METHOD_NAME);
                    httpURLConnectionC.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    jh5.g(httpURLConnectionC, str4, str6);
                    responseCode = httpURLConnectionC.getResponseCode();
                    racVar.b(responseCode);
                } catch (IOException | AssertionError unused2) {
                }
                if (responseCode >= 200 && responseCode < 300) {
                    s90 s90VarE = jh5.e(httpURLConnectionC);
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    s90Var = s90VarE;
                } else {
                    try {
                        jh5.b(httpURLConnectionC, str6, str3, str5);
                    } catch (IOException | AssertionError unused3) {
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        i2++;
                        s90Var = s90Var;
                    }
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        s90 s90Var2 = new s90(null, null, null, null, 2);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        s90Var = s90Var2;
                    } else {
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        i2++;
                        s90Var = s90Var;
                    }
                }
                int iT = hr1.t(s90Var.e);
                if (iT != 0) {
                    if (iT != 1) {
                        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    ga0 ga0VarA = ha0Var.a();
                    ga0VarA.e = "BAD CONFIG";
                    ga0VarA.b = 5;
                    return ga0VarA.a();
                }
                String str7 = s90Var.b;
                String str8 = s90Var.c;
                qze qzeVar = this.d;
                qzeVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                qzeVar.a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                gb0 gb0Var = s90Var.d;
                String str9 = gb0Var.a;
                long j = gb0Var.b;
                ga0 ga0VarA2 = ha0Var.a();
                ga0VarA2.a = str7;
                ga0VarA2.b = 4;
                ga0VarA2.c = str9;
                ga0VarA2.d = str8;
                ga0VarA2.f = Long.valueOf(j);
                ga0VarA2.g = Long.valueOf(seconds);
                return ga0VarA2.a();
            } finally {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void h(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((jrd) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(ha0 ha0Var) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((jrd) it.next()).b(ha0Var)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
