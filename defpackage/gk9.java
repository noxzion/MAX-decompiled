package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Provider;
import kotlin.NoWhenBranchMatchedException;
import org.apache.http.auth.AUTH;
import org.apache.http.protocol.HTTP;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gk9 implements j26, swe, xk, Provider, tab, sqe {
    public static gk9 b;
    public final /* synthetic */ int a;
    public static final gk9 c = new gk9(1);
    public static final gk9 o = new gk9(2);
    public static final gk9 X = new gk9(4);
    public static final gk9 Y = new gk9(5);

    public /* synthetic */ gk9(int i) {
        this.a = i;
    }

    public static final ky2 a(gk9 gk9Var, String str) {
        ky2 ky2Var = new ky2(str);
        ky2.c.put(str, ky2Var);
        return ky2Var;
    }

    public static final xbc c(xbc xbcVar) {
        if ((xbcVar != null ? xbcVar.Z : null) == null) {
            return xbcVar;
        }
        wbc wbcVarN = xbcVar.n();
        wbcVarN.g = null;
        return wbcVarN.a();
    }

    public static int e(View view) {
        return a24.X((nsf.f(view, view.getRootWindowInsets()).a.f(2).d > 0 ? 52 : 60) * dh4.c().getDisplayMetrics().density);
    }

    public static boolean g(String str) {
        return (HTTP.CONN_DIRECTIVE.equalsIgnoreCase(str) || HTTP.CONN_KEEP_ALIVE.equalsIgnoreCase(str) || AUTH.PROXY_AUTH.equalsIgnoreCase(str) || AUTH.PROXY_AUTH_RESP.equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || HTTP.TRANSFER_ENCODING.equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static dp8 h(ws8 ws8Var) {
        int iK;
        String strM;
        int i;
        long jLongValue;
        String strM2;
        Object kccVar;
        LinkedHashMap linkedHashMap;
        int i2 = 1;
        try {
            iK = jjd.K(ws8Var);
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT != 0) {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
            iK = 0;
        }
        String str = null;
        if (iK == 0) {
            return null;
        }
        hp8 hp8Var = hp8.a;
        String strM3 = null;
        LinkedHashMap linkedHashMap2 = null;
        hp8 hp8Var2 = hp8Var;
        int i3 = 0;
        long j = 0;
        short sShortValue = 0;
        short sShortValue2 = 0;
        while (i3 < iK) {
            try {
                strM = jjd.M(ws8Var);
            } catch (Throwable th2) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th2);
                Iterator it2 = uzc.a.iterator();
                while (it2.hasNext()) {
                    ((ny9) it2.next()).getClass();
                    ny9.a(th2);
                }
                int iT2 = hr1.t(m4b.a);
                if (iT2 != 0) {
                    if (iT2 != i2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw th2;
                }
                strM = str;
            }
            if (strM != null) {
                switch (strM.hashCode()) {
                    case -2102099874:
                        if (strM.equals("entityId")) {
                            Long lValueOf = 0L;
                            try {
                                lValueOf = Long.valueOf(jjd.J(ws8Var, 0L));
                            } catch (Throwable th3) {
                                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th3);
                                Iterator it3 = uzc.a.iterator();
                                while (it3.hasNext()) {
                                    ((ny9) it3.next()).getClass();
                                    ny9.a(th3);
                                }
                                int iT3 = hr1.t(m4b.a);
                                if (iT3 != 0) {
                                    if (iT3 != 1) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    throw th3;
                                }
                            }
                            i = 1;
                            jLongValue = lValueOf.longValue();
                            break;
                        }
                        try {
                            ws8Var.z();
                        } catch (Throwable th4) {
                            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th4);
                            Iterator it4 = uzc.a.iterator();
                            while (it4.hasNext()) {
                                ((ny9) it4.next()).getClass();
                                ny9.a(th4);
                            }
                            int iT4 = hr1.t(m4b.a);
                            if (iT4 != 0) {
                                if (iT4 != 1) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                throw th4;
                            }
                        }
                        jLongValue = j;
                        i = 1;
                        break;
                    case -1483200242:
                        if (strM.equals("entityName")) {
                            try {
                                strM3 = jjd.M(ws8Var);
                            } catch (Throwable th5) {
                                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th5);
                                Iterator it5 = uzc.a.iterator();
                                while (it5.hasNext()) {
                                    ((ny9) it5.next()).getClass();
                                    ny9.a(th5);
                                }
                                int iT5 = hr1.t(m4b.a);
                                if (iT5 != 0) {
                                    if (iT5 != 1) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    throw th5;
                                }
                                strM3 = null;
                            }
                        } else {
                            ws8Var.z();
                        }
                        jLongValue = j;
                        i = 1;
                        break;
                    case -1106363674:
                        if (strM.equals("length")) {
                            Short shValueOf = (short) 0;
                            try {
                                shValueOf = Short.valueOf(jjd.L(ws8Var));
                            } catch (Throwable th6) {
                                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th6);
                                Iterator it6 = uzc.a.iterator();
                                while (it6.hasNext()) {
                                    ((ny9) it6.next()).getClass();
                                    ny9.a(th6);
                                }
                                int iT6 = hr1.t(m4b.a);
                                if (iT6 != 0) {
                                    if (iT6 != 1) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    throw th6;
                                }
                            }
                            sShortValue2 = shValueOf.shortValue();
                            jLongValue = j;
                            i = 1;
                            break;
                        }
                        ws8Var.z();
                        jLongValue = j;
                        i = 1;
                    case 3151786:
                        if (strM.equals("from")) {
                            Short shValueOf2 = (short) 0;
                            try {
                                shValueOf2 = Short.valueOf(jjd.L(ws8Var));
                            } catch (Throwable th7) {
                                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th7);
                                Iterator it7 = uzc.a.iterator();
                                while (it7.hasNext()) {
                                    ((ny9) it7.next()).getClass();
                                    ny9.a(th7);
                                }
                                int iT7 = hr1.t(m4b.a);
                                if (iT7 != 0) {
                                    if (iT7 != 1) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    throw th7;
                                }
                            }
                            sShortValue = shValueOf2.shortValue();
                            jLongValue = j;
                            i = 1;
                            break;
                        }
                        ws8Var.z();
                        jLongValue = j;
                        i = 1;
                    case 3575610:
                        if (strM.equals("type")) {
                            try {
                                strM2 = jjd.M(ws8Var);
                            } catch (Throwable th8) {
                                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th8);
                                Iterator it8 = uzc.a.iterator();
                                while (it8.hasNext()) {
                                    ((ny9) it8.next()).getClass();
                                    ny9.a(th8);
                                }
                                int iT8 = hr1.t(m4b.a);
                                if (iT8 != 0) {
                                    if (iT8 != 1) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    throw th8;
                                }
                                strM2 = null;
                            }
                            if (strM2 == null) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            try {
                                kccVar = hp8.valueOf(strM2);
                            } catch (Throwable th9) {
                                kccVar = new kcc(th9);
                            }
                            if (kccVar instanceof kcc) {
                                kccVar = hp8Var;
                            }
                            try {
                                hp8Var2 = (hp8) kccVar;
                            } catch (Throwable th10) {
                                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th10);
                                Iterator it9 = uzc.a.iterator();
                                while (it9.hasNext()) {
                                    ((ny9) it9.next()).getClass();
                                    ny9.a(th10);
                                }
                                int iT9 = hr1.t(m4b.a);
                                if (iT9 != 0) {
                                    if (iT9 != 1) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    throw th10;
                                }
                                hp8Var2 = hp8Var;
                            }
                            jLongValue = j;
                            i = 1;
                            break;
                        }
                        ws8Var.z();
                        jLongValue = j;
                        i = 1;
                    case 405645655:
                        if (strM.equals("attributes")) {
                            try {
                                if (ws8Var.n().a() == 8) {
                                    linkedHashMap = new LinkedHashMap();
                                    int iX0 = ws8Var.x0();
                                    for (int i4 = 0; i4 < iX0; i4++) {
                                        String strZ0 = ws8Var.z0();
                                        n1 n1VarA0 = ws8Var.A0();
                                        if (!(n1VarA0.e() == 5)) {
                                            throw new IllegalArgumentException("type = " + sxe.r(n1VarA0.e()) + " not supported");
                                            break;
                                        } else {
                                            linkedHashMap.put(strZ0, ((m1) n1VarA0.m()).y());
                                        }
                                    }
                                } else {
                                    ws8Var.z();
                                    linkedHashMap = null;
                                }
                                linkedHashMap2 = linkedHashMap;
                            } catch (Throwable th11) {
                                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th11);
                                Iterator it10 = uzc.a.iterator();
                                while (it10.hasNext()) {
                                    ((ny9) it10.next()).getClass();
                                    ny9.a(th11);
                                }
                                int iT10 = hr1.t(m4b.a);
                                if (iT10 != 0) {
                                    if (iT10 != 1) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    throw th11;
                                }
                                linkedHashMap2 = null;
                            }
                            jLongValue = j;
                            i = 1;
                            break;
                        }
                        ws8Var.z();
                        jLongValue = j;
                        i = 1;
                    default:
                        ws8Var.z();
                        jLongValue = j;
                        i = 1;
                        break;
                }
            } else {
                jLongValue = j;
                i = i2;
            }
            i3++;
            i2 = i;
            j = jLongValue;
            str = null;
        }
        return new dp8(j, strM3, hp8Var2, sShortValue, sShortValue2, linkedHashMap2);
    }

    public static og0 i() throws IOException {
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority("dns.google.com").appendPath("resolve");
        builderAppendPath.appendQueryParameter("name", "api._endpoint.ok.ru.");
        builderAppendPath.appendQueryParameter("type", String.valueOf(16));
        URLConnection uRLConnectionOpenConnection = new URL(builderAppendPath.toString()).openConnection();
        uRLConnectionOpenConnection.setConnectTimeout(3000);
        uRLConnectionOpenConnection.setReadTimeout(3000);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnectionOpenConnection.getInputStream(), e22.a), 8192);
        try {
            String strS = n1g.S(bufferedReader);
            urd.l(bufferedReader, null);
            try {
                JSONObject jSONObject = new JSONObject(strS).getJSONArray("Answer").getJSONObject(0);
                jSONObject.getString("name");
                jSONObject.getInt("type");
                return new og0(jSONObject.getInt("TTL"), jSONObject.getString("data"), 8);
            } catch (JSONException e) {
                throw new IOException(e);
            }
        } finally {
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 1:
                return new ox7(new uh((kb1) obj, 4, pec.a(0, "SELECT * FROM call_links")));
            default:
                return new y63(2, new g74(1, (nm4) obj));
        }
    }

    @Override // defpackage.sqe
    public tqe b(Context context, z23 z23Var, pv0 pv0Var, z4f z4fVar, lk9 lk9Var, List list, long j) {
        return new pqe(context, z23Var, pv0Var, z4fVar, lk9Var, list, j);
    }

    @Override // defpackage.tab
    public void d(int i, Serializable serializable) {
        if (i == 6 || i == 7 || i == 8) {
        }
    }

    public synchronized ky2 f(String str) {
        ky2 ky2Var;
        try {
            LinkedHashMap linkedHashMap = ky2.c;
            ky2Var = (ky2) linkedHashMap.get(str);
            if (ky2Var == null) {
                ky2Var = (ky2) linkedHashMap.get(p0e.Q(str, "TLS_", false) ? "SSL_".concat(str.substring(4)) : p0e.Q(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str);
                if (ky2Var == null) {
                    ky2Var = new ky2(str);
                }
                linkedHashMap.put(str, ky2Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return ky2Var;
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return "com.google.android.datatransport.events";
    }

    public gk9() {
        this.a = 17;
        new r7e(new opd(8));
    }

    public gk9(Context context) {
        this.a = 19;
    }
}
