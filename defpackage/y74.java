package defpackage;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.apache.http.cookie.ClientCookie;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class y74 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ z74 b;

    public /* synthetic */ y74(z74 z74Var, int i) {
        this.a = i;
        this.b = z74Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.a) {
            case 0:
                z74 z74Var = this.b;
                synchronized (z74Var) {
                    try {
                        jf6 jf6Var = (jf6) z74Var.a.get();
                        ArrayList arrayListC = jf6Var.c();
                        jf6Var.b();
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < arrayListC.size(); i++) {
                            n90 n90Var = (n90) arrayListC.get(i);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", n90Var.a);
                            jSONObject.put("dates", new JSONArray((Collection<?>) n90Var.b));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put(ClientCookie.VERSION_ATTR, "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString("UTF-8");
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return string;
            default:
                z74 z74Var2 = this.b;
                synchronized (z74Var2) {
                    ((jf6) z74Var2.a.get()).h(System.currentTimeMillis(), ((dc4) z74Var2.c.get()).a());
                }
                return null;
        }
    }
}
