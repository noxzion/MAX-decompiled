package defpackage;

import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.cookie.SM;
import org.apache.http.protocol.HTTP;
import ru.ok.android.api.core.ApiException;
import ru.ok.android.api.core.ApiRequestException;
import ru.ok.android.api.core.ApiResponseException;
import ru.ok.android.api.http.HttpStatusApiException;
import ru.ok.android.api.json.JsonParseException;
import ru.ok.android.api.json.JsonSyntaxException;

/* loaded from: classes2.dex */
public final class ql6 implements vk {
    public final qr4 a;
    public final fq3 b = new fq3(2);
    public final lk9 c = lk9.X;
    public final xhd d = it3.a;
    public hl e = hl.a;

    public ql6(qr4 qr4Var) {
        this.a = qr4Var;
    }

    public final Object a(yk ykVar, wk wkVar) throws IOException, ApiException {
        hm6 hm6Var;
        hm6 hm6Var2;
        lk9 lk9Var = this.c;
        try {
            this.e.debugApiRequest(this, ykVar, wkVar);
            stf stfVarB = b(ykVar, wkVar);
            ds dsVar = (ds) stfVarB.c;
            this.a.getClass();
            om6 om6VarN = qr4.n(stfVarB);
            ds dsVar2 = (ds) om6VarN.c;
            int i = om6VarN.b;
            try {
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    urd.l(om6VarN, th);
                    throw th2;
                }
            }
            if (i != 200) {
                throw new HttpStatusApiException(i);
            }
            try {
                sz5 sz5Var = (sz5) om6VarN.o;
                sz5Var.getClass();
                n67 n67VarA = n67.a(new BufferedInputStream(((HttpURLConnection) sz5Var.b).getInputStream()));
                if (dsVar2.a(SM.SET_COOKIE)) {
                    xhd xhdVar = this.d;
                    it3.a(dsVar2);
                    xhdVar.getClass();
                }
                if (dsVar2.a("Invocation-Error") || dsVar2.a("WMF-Invocation-Error")) {
                    try {
                        throw ((Throwable) ykVar.getFailParser().parse(this.e.debugApiResponseFail(this, ykVar, n67VarA)));
                    } catch (JsonParseException e) {
                        throw new ApiResponseException(e);
                    }
                }
                int i2 = 0;
                try {
                    try {
                        Object obj = ykVar.getOkParser().parse(this.e.debugApiResponseOk(this, ykVar, n67VarA));
                        hm6[] hm6VarArr = (hm6[]) dsVar.b;
                        int length = hm6VarArr.length;
                        while (true) {
                            if (i2 >= length) {
                                hm6Var2 = null;
                                break;
                            }
                            hm6Var2 = hm6VarArr[i2];
                            if (p0e.M(hm6Var2.a, "Geo-Position", true)) {
                                break;
                            }
                            i2++;
                        }
                        if ((hm6Var2 != null ? hm6Var2.b : null) != null) {
                            lk9Var.getClass();
                        }
                        urd.l(om6VarN, null);
                        return obj;
                    } catch (JsonParseException e2) {
                        throw new ApiResponseException(e2);
                    } catch (JsonSyntaxException e3) {
                        throw new ApiResponseException(e3);
                    }
                } catch (Throwable th3) {
                    hm6[] hm6VarArr2 = (hm6[]) dsVar.b;
                    int length2 = hm6VarArr2.length;
                    while (true) {
                        if (i2 >= length2) {
                            hm6Var = null;
                            break;
                        }
                        hm6Var = hm6VarArr2[i2];
                        if (p0e.M(hm6Var.a, "Geo-Position", true)) {
                            break;
                        }
                        i2++;
                    }
                    if ((hm6Var != null ? hm6Var.b : null) != null) {
                        lk9Var.getClass();
                    }
                    throw th3;
                }
            } catch (JsonSyntaxException e4) {
                throw new ApiResponseException(e4);
            }
            throw th;
        } catch (IOException e5) {
            this.e.debugIoException(this, ykVar, e5);
            throw e5;
        } catch (ApiException e6) {
            this.e.debugApiException(this, ykVar, e6);
            throw e6;
        }
    }

    public final stf b(fl flVar, wk wkVar) throws IOException, ApiRequestException {
        String string;
        i6g i6gVar;
        String str;
        ArrayList arrayList = new ArrayList();
        flVar.getPriority();
        boolean zShouldPost = flVar.shouldPost();
        fq3 fq3Var = this.b;
        if (zShouldPost) {
            string = fq3Var.a(flVar).toString();
            arrayList.add(new hm6(HTTP.CONTENT_TYPE, URLEncodedUtils.CONTENT_TYPE));
            if (flVar.shouldGzip()) {
                arrayList.add(new hm6(HTTP.CONTENT_ENCODING, "gzip"));
            }
            int i = (string.equals("https") || p0e.Q(string, "https:", false)) ? 2 : 1;
            i6gVar = new i6g();
            i6gVar.o = this;
            i6gVar.a = flVar;
            i6gVar.c = wkVar;
            i6gVar.b = i;
            str = HttpPost.METHOD_NAME;
        } else {
            string = fq3Var.a(flVar).toString();
            int i2 = 3;
            if (sl6.$EnumSwitchMapping$0[hr1.t(3)] == 1) {
                i2 = (string.equals("https") || p0e.Q(string, "https:", false)) ? 2 : 1;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            fq3Var.c(byteArrayOutputStream, flVar, wkVar, i2);
            if (byteArrayOutputStream.size() != 0) {
                StringBuilder sbN = me4.n(string, h0e.Z(string, '?', 0, false, 6) < 0 ? "?" : "&");
                sbN.append(byteArrayOutputStream.toString("UTF-8"));
                string = sbN.toString();
            }
            i6gVar = null;
            str = HttpGet.METHOD_NAME;
        }
        if (flVar instanceof wj0) {
            String str2 = ((wj0) flVar).a;
            if (str2 != null) {
                "batch.executeV2-".concat(str2);
            }
        } else {
            Uri uri = flVar.getUri();
            if (hhd.f(uri.getScheme(), "ok") && hhd.f(uri.getAuthority(), "api")) {
                sl.b(uri);
            } else {
                uri.getPath();
            }
        }
        if (hhd.f(flVar.getUri().getAuthority(), "api")) {
            this.c.getClass();
            this.d.getClass();
        }
        arrayList.add(new hm6("Accept", "application/json"));
        if (string != null) {
            return new stf(str, string, new ds(1, (hm6[]) arrayList.toArray(new hm6[0])), i6gVar);
        }
        throw new IllegalStateException("Required value was null.".toString());
    }
}
