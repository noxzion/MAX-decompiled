package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import org.apache.http.util.LangUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class qr4 implements o20, i83, dfe, kja, a28, x89, c6c, vcd {
    public final /* synthetic */ int a;
    public static final qr4 b = new qr4(1);
    public static final qr4 c = new qr4(2);
    public static final qr4 o = new qr4(3);
    public static final qr4 X = new qr4(5);

    public /* synthetic */ qr4(int i) {
        this.a = i;
    }

    public static final String c(Uri uri) {
        String string = uri.toString();
        return string.length() > 30 ? string.substring(0, 30).concat("...") : string;
    }

    public static final void e(tr6 tr6Var) {
        if (!(tr6Var.l.a <= 3)) {
            throw new IllegalArgumentException();
        }
    }

    public static void g(HttpURLConnection httpURLConnection) throws UnknownHostException {
        try {
            httpURLConnection.connect();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (NullPointerException e2) {
            throw e2;
        } catch (SecurityException e3) {
            Throwable cause = e3.getCause();
            if (cause == null) {
                throw e3;
            }
            String name = cause.getClass().getName();
            if (!name.equals("libcore.io.GaiException") && !name.equals("android.system.GaiException")) {
                throw e3;
            }
            throw new UnknownHostException();
        }
    }

    public static e13 l(e13 e13Var) {
        try {
            if (e13.n0(e13Var) && (e13Var.e0() instanceof CloseableStaticBitmap)) {
                return ((CloseableStaticBitmap) e13Var.e0()).cloneUnderlyingBitmapReference();
            }
            e13.S(e13Var);
            return null;
        } finally {
            e13.S(e13Var);
        }
    }

    public static om0 m() {
        try {
            r4g r4gVar = n06.e;
            a24.p(r4gVar, "IBitmapDescriptorFactory is not initialized");
            e4g e4gVar = (e4g) r4gVar;
            Parcel parcelR = e4gVar.R(e4gVar.G0(), 4);
            un6 un6VarK0 = ks9.K0(parcelR.readStrongBinder());
            parcelR.recycle();
            return new om0(new lhd(un6VarK0));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public static om6 n(stf stfVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL((String) stfVar.b).openConnection();
        Iterator it = ((ds) stfVar.c).iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                try {
                    break;
                } catch (IOException e) {
                    httpURLConnection.disconnect();
                    throw e;
                }
            }
            hm6 hm6Var = (hm6) u1Var.next();
            httpURLConnection.setRequestProperty(hm6Var.a, hm6Var.b);
        }
        httpURLConnection.setRequestMethod((String) stfVar.a);
        i6g i6gVar = (i6g) stfVar.o;
        if (i6gVar != null) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setChunkedStreamingMode(0);
        }
        g(httpURLConnection);
        if (i6gVar != null) {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            try {
                fl flVar = (fl) i6gVar.a;
                boolean zShouldGzip = flVar.shouldGzip();
                int i = i6gVar.b;
                wk wkVar = (wk) i6gVar.c;
                ql6 ql6Var = (ql6) i6gVar.o;
                if (zShouldGzip) {
                    pl6 pl6Var = new pl6(bufferedOutputStream);
                    ql6Var.b.c(pl6Var, flVar, wkVar, i);
                    pl6Var.finish();
                    pl6Var.m();
                } else {
                    ql6Var.b.c(bufferedOutputStream, flVar, wkVar, i);
                }
                bufferedOutputStream.close();
            } catch (Throwable th) {
                bufferedOutputStream.close();
                throw th;
            }
        }
        ArrayList arrayList = new ArrayList();
        try {
            int responseCode = httpURLConnection.getResponseCode();
            for (String str : httpURLConnection.getHeaderFields().keySet()) {
                if (str != null) {
                    arrayList.add(new hm6(str, httpURLConnection.getHeaderField(str)));
                }
            }
            return new om6(responseCode, new ds(1, (hm6[]) arrayList.toArray(new hm6[0])), new sz5(2, httpURLConnection), 1);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new IOException(e2);
        }
    }

    public static om0 p(Bitmap bitmap) {
        try {
            r4g r4gVar = n06.e;
            a24.p(r4gVar, "IBitmapDescriptorFactory is not initialized");
            e4g e4gVar = (e4g) r4gVar;
            Parcel parcelG0 = e4gVar.G0();
            u1g.b(parcelG0, bitmap);
            Parcel parcelR = e4gVar.R(parcelG0, 6);
            un6 un6VarK0 = ks9.K0(parcelR.readStrongBinder());
            parcelR.recycle();
            return new om0(new lhd(un6VarK0));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public static s62 r(String str) {
        pz4 pz4Var = s62.X;
        pz4Var.getClass();
        u1 u1Var = new u1(0, pz4Var);
        while (u1Var.hasNext()) {
            s62 s62Var = (s62) u1Var.next();
            if (hhd.f(s62Var.a, str)) {
                return s62Var;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static void s(String str, String str2, String str3) {
        if (str != null && p0e.Q(str, "{", false)) {
            try {
                t(new JSONObject(str), str2, str3);
            } catch (JSONException unused) {
            }
        }
    }

    public static void t(JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("commands");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        long jOptLong = jSONObjectOptJSONObject.optLong("tagShutdownMs");
        long jOptLong2 = jSONObjectOptJSONObject.optLong("featureShutdownMs");
        Long lValueOf = Long.valueOf(jSONObjectOptJSONObject.optLong("globalShutdownMs"));
        Long lValueOf2 = Long.valueOf(jOptLong2);
        Long lValueOf3 = Long.valueOf(jOptLong);
        ht7 ht7Var = new ht7();
        vx3.d(ht7Var, "system.shutdown.until.ts", lValueOf);
        vx3.d(ht7Var, "system." + str + ".shutdown.until.ts", lValueOf2);
        if (str2 != null) {
            vx3.d(ht7Var, "system." + str + '.' + str2 + ".shutdown.until.ts", lValueOf3);
        }
        ht7 ht7VarB = ht7Var.b();
        v2b v2bVar = xhd.a;
        if (v2bVar == null) {
            throw new IllegalStateException("Tracer settings are not initialized.");
        }
        AtomicReference atomicReference = (AtomicReference) ((r7e) v2bVar.c).getValue();
        loop0: while (true) {
            Map map = (Map) atomicReference.get();
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            Object it = ((it7) ht7VarB.entrySet()).iterator();
            while (((gt7) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((et7) it).next();
                String str3 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    linkedHashMap.remove(str3);
                } else {
                    linkedHashMap.put(str3, value);
                }
            }
            while (!atomicReference.compareAndSet(map, linkedHashMap)) {
                if (atomicReference.get() != map) {
                    break;
                }
            }
        }
        v2b v2bVar2 = xhd.a;
        if (v2bVar2 == null) {
            throw new IllegalStateException("Tracer settings are not initialized.");
        }
        v2bVar2.s();
    }

    @Override // defpackage.a28
    public long a() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.a28
    public long b() {
        throw new NoSuchElementException();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    @Override // defpackage.dfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int d(int r6, java.lang.CharSequence r7) {
        /*
            r5 = this;
            r5 = 1
            r0 = 0
            r1 = 2
            r2 = r0
            r3 = r1
        L5:
            if (r2 >= r6) goto L23
            if (r3 != r1) goto L23
            char r3 = r7.charAt(r2)
            byte r3 = java.lang.Character.getDirectionality(r3)
            efe r4 = defpackage.gfe.a
            if (r3 == 0) goto L20
            if (r3 == r5) goto L1e
            if (r3 == r1) goto L1e
            switch(r3) {
                case 14: goto L20;
                case 15: goto L20;
                case 16: goto L1e;
                case 17: goto L1e;
                default: goto L1c;
            }
        L1c:
            r3 = r1
            goto L21
        L1e:
            r3 = r0
            goto L21
        L20:
            r3 = r5
        L21:
            int r2 = r2 + r5
            goto L5
        L23:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr4.d(int, java.lang.CharSequence):int");
    }

    @Override // defpackage.x89
    public Object f(ws8 ws8Var) {
        long J = 0;
        try {
            J = jjd.J(ws8Var, 0L);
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
        }
        return Long.valueOf(J);
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return kjd.r((Executor) uwbVar.f(new pjb(tc7.class, Executor.class)));
    }

    @Override // defpackage.c6c
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, ild[] ildVarArr) {
        if (!(unsatisfiedLinkError instanceof hld) || (unsatisfiedLinkError instanceof gld)) {
            return false;
        }
        String str = ((hld) unsatisfiedLinkError).a;
        Objects.toString(unsatisfiedLinkError);
        if (str != null) {
            ", retrying for specific library ".concat(str);
        }
        for (ild ildVar : ildVarArr) {
            if (ildVar instanceof uue) {
                uue uueVar = (uue) ildVar;
                if (uueVar instanceof je0) {
                    continue;
                } else {
                    try {
                        uueVar.getClass();
                        uueVar.d(2);
                    } catch (Exception unused) {
                        uueVar.getClass();
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.vcd
    public pj5 j(zqd zqdVar) {
        return new tj5(3, tcd.a);
    }

    @Override // defpackage.kja
    public Object k(Uri uri, tz3 tz3Var) {
        return Long.valueOf(mze.G(new BufferedReader(new InputStreamReader(tz3Var)).readLine()));
    }

    @Override // defpackage.a28
    public boolean next() {
        return false;
    }

    public boolean o() {
        return this instanceof bv7;
    }

    public void q(float f, float f2, float f3, nad nadVar) {
        nadVar.c(f, 0.0f);
    }

    public String toString() {
        switch (this.a) {
            case LangUtils.HASH_SEED /* 17 */:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }
}
