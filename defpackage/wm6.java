package defpackage;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class wm6 extends bm3 {
    public final int x0;
    public final ExecutorService y0;
    public final b69 z0;

    public wm6() {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.get();
        this.y0 = Executors.newFixedThreadPool(3);
        this.z0 = realtimeSinceBootClock;
        this.x0 = 30000;
    }

    public final HttpURLConnection L(Uri uri, int i) throws IOException {
        URL url;
        String str;
        Uri uri2 = fye.a;
        if (uri == null) {
            url = null;
        } else {
            try {
                url = new URL(uri.toString());
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.x0);
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode >= 200 && responseCode < 300) {
            return httpURLConnection;
        }
        if (responseCode != 307 && responseCode != 308) {
            switch (responseCode) {
                case HttpStatus.SC_MULTIPLE_CHOICES /* 300 */:
                case HttpStatus.SC_MOVED_PERMANENTLY /* 301 */:
                case HttpStatus.SC_MOVED_TEMPORARILY /* 302 */:
                case HttpStatus.SC_SEE_OTHER /* 303 */:
                    break;
                default:
                    httpURLConnection.disconnect();
                    throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
            }
        }
        String headerField = httpURLConnection.getHeaderField("Location");
        httpURLConnection.disconnect();
        Uri uri3 = headerField != null ? Uri.parse(headerField) : null;
        String scheme = uri.getScheme();
        if (i > 0 && uri3 != null && !at7.o(uri3.getScheme(), scheme)) {
            return L(uri3, i - 1);
        }
        if (i == 0) {
            String string = uri.toString();
            Locale.getDefault();
            str = "URL " + string + " follows too many redirects";
        } else {
            str = String.format(Locale.getDefault(), "URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode));
        }
        throw new IOException(str);
    }

    @Override // defpackage.bm3
    public final zb5 g(ah0 ah0Var, z4b z4bVar) {
        return new vm6(ah0Var, z4bVar);
    }

    @Override // defpackage.bm3
    public final void i(zb5 zb5Var, afc afcVar) {
        vm6 vm6Var = (vm6) zb5Var;
        vm6Var.d = this.z0.now();
        ((ji0) vm6Var.b).a(new um6(this.y0.submit(new ue3(3, this, vm6Var, afcVar, false)), 0, afcVar));
    }

    @Override // defpackage.bm3
    public final HashMap k(zb5 zb5Var, int i) {
        vm6 vm6Var = (vm6) zb5Var;
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(vm6Var.e - vm6Var.d));
        map.put("fetch_time", Long.toString(vm6Var.f - vm6Var.e));
        map.put("total_time", Long.toString(vm6Var.f - vm6Var.d));
        map.put("image_size", Integer.toString(i));
        return map;
    }

    @Override // defpackage.bm3
    public final void y(zb5 zb5Var) {
        ((vm6) zb5Var).f = this.z0.now();
    }
}
