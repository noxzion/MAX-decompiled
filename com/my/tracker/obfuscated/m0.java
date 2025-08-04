package com.my.tracker.obfuscated;

import android.net.TrafficStats;
import android.text.TextUtils;
import com.my.tracker.MyTrackerConfig;
import com.my.tracker.obfuscated.c0;
import defpackage.f1c;
import defpackage.lac;
import defpackage.lg8;
import defpackage.oa2;
import defpackage.oyb;
import defpackage.s86;
import defpackage.xbc;
import defpackage.xe6;
import java.io.ByteArrayOutputStream;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class m0 extends c0 {
    static final lg8 d;
    final c0.a a;
    final MyTrackerConfig.OkHttpClientProvider b;
    final boolean c;

    static {
        lg8 lg8VarA;
        Pattern pattern = lg8.d;
        try {
            lg8VarA = oyb.A("application/octet-stream");
        } catch (IllegalArgumentException unused) {
            lg8VarA = null;
        }
        d = lg8VarA;
    }

    public m0(c0.a aVar, MyTrackerConfig.OkHttpClientProvider okHttpClientProvider, boolean z) {
        this.a = aVar;
        this.b = okHttpClientProvider;
        this.c = z;
    }

    @Override // com.my.tracker.obfuscated.c0
    public c0.b a(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        c0.b bVarC = c0.b.c();
        xbc xbcVar = null;
        try {
            y0.a("OkHttpPostRequest: send request to " + str);
            TrafficStats.setThreadStatsTag(27498374);
        } catch (Throwable th) {
            th = th;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                if (this.c) {
                    y0.a("OkHttpPostRequest: populating post request body using gzip");
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        this.a.a(gZIPOutputStream);
                        gZIPOutputStream.finish();
                    } catch (Throwable th2) {
                        th = th2;
                        if (gZIPOutputStream != null) {
                            gZIPOutputStream.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } else {
                    y0.a("OkHttpPostRequest: populating post request body without using gzip");
                    this.a.a(byteArrayOutputStream);
                    byteArrayOutputStream.flush();
                    gZIPOutputStream = null;
                }
                s86 s86Var = new s86();
                s86Var.q(str);
                ((xe6) s86Var.c).n(HTTP.CONTENT_ENCODING, "gzip");
                s86Var.m(HttpPost.METHOD_NAME, oa2.A(byteArrayOutputStream.toByteArray(), d, 6));
                lac lacVarJ = s86Var.j();
                if (gZIPOutputStream != null) {
                    gZIPOutputStream.close();
                }
                byteArrayOutputStream.close();
                xbc xbcVarF = this.b.getOkHttpClient().b(lacVarJ).f();
                try {
                    int i = xbcVarF.o;
                    if (i == 200 || i == 204) {
                        y0.a("OkHttpPostRequest: response successfully received");
                        bVarC.a = true;
                    } else {
                        y0.a("OkHttpPostRequest error: response code " + i);
                        bVarC.a = false;
                    }
                    if (i == 200) {
                        y0.a("OkHttpPostRequest: processing server response");
                        f1c f1cVar = xbcVarF.Z;
                        String strU = f1cVar != null ? f1cVar.U() : null;
                        if (TextUtils.isEmpty(strU)) {
                            y0.a("OkHttpPostRequest: response data is empty");
                        } else {
                            bVarC.b = strU;
                        }
                    }
                    xbcVarF.close();
                    return bVarC;
                } catch (Throwable th3) {
                    xbcVar = xbcVarF;
                    th = th3;
                    try {
                        y0.a("OkHttpPostRequest error: error while sending data", th);
                        bVarC.a = false;
                        bVarC.c = "OkHttpPostRequest error: error while sending data";
                        return bVarC;
                    } finally {
                        if (xbcVar != null) {
                            xbcVar.close();
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                gZIPOutputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
    }
}
