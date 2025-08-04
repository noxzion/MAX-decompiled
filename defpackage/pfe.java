package defpackage;

import android.net.Uri;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import com.google.android.material.textfield.TextInputLayout;
import com.my.tracker.obfuscated.f0;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.http.util.LangUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.Size;
import org.webrtc.VideoFileRenderer;
import ru.ok.android.externcalls.analytics.internal.upload.UploadStarter;
import ru.ok.android.externcalls.sdk.urlsharing.external.internal.listener.UrlSharingListenerManagerImpl;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class pfe implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pfe(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, IOException {
        byte[] bArr;
        ke1 ke1Var;
        ge1 ge1Var;
        switch (this.a) {
            case 0:
                ((TextInputLayout) this.b).o.requestLayout();
                return;
            case 1:
                jme jmeVar = (jme) this.b;
                jmeVar.A0 = null;
                jmeVar.a();
                return;
            case 2:
                tne tneVar = (tne) this.b;
                int andSet = tneVar.h.getAndSet(8) - 8;
                dp4 dp4Var = (dp4) ((r7e) tneVar.a.h.b).getValue();
                dp4Var.getClass();
                dp4Var.a(Collections.singletonList(new fp4("non_fatal", "max_non_fatals_per_session_reached", andSet)));
                return;
            case 3:
                File file = (File) this.b;
                i3d i3dVar = nne.e;
                if (i3dVar == null) {
                    i3dVar = null;
                }
                i3dVar.b();
                c9e c9eVar = i3dVar.h;
                if (c9eVar == null) {
                    return;
                }
                nne nneVar = nne.a;
                Map mapC = nne.c();
                x3a x3aVar = r1g.c;
                Object obj = mapC.get(x3aVar);
                if (obj instanceof tma) {
                }
                List<mma> list = hw4.a;
                try {
                    DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file)));
                    try {
                        List listD = xhd.d(dataInputStream);
                        urd.l(dataInputStream, null);
                        list = listD;
                    } finally {
                    }
                } catch (IOException unused) {
                    Objects.toString(file);
                }
                file.delete();
                if (xhd.h(x3aVar) || list.isEmpty()) {
                    return;
                }
                list.size();
                nne nneVar2 = nne.a;
                String strA = nne.a();
                if (strA == null) {
                    return;
                }
                JSONObject jSONObjectS = xs7.S(c9eVar);
                jSONObjectS.put("clientTimeUnixNano", (SystemClock.elapsedRealtimeNanos() + r1b.a) - r1b.b);
                JSONArray jSONArray = new JSONArray();
                for (mma mmaVar : list) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("timeUnixNano", mmaVar.a);
                    jSONObject.put("name", mmaVar.b);
                    jSONObject.put("value", mmaVar.c);
                    jSONObject.put("unit", mmaVar.d);
                    Map map = mmaVar.e;
                    if (!map.isEmpty()) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry : map.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (value instanceof String) {
                                jSONObject2.put(str, value);
                            } else if (value instanceof Boolean) {
                                jSONObject2.put(str, ((Boolean) value).booleanValue());
                            } else if (value instanceof Long) {
                                jSONObject2.put(str, ((Number) value).longValue());
                            } else if (value instanceof Double) {
                                jSONObject2.put(str, ((Number) value).doubleValue());
                            } else if (value instanceof Byte) {
                                jSONObject2.put(str, value);
                            } else if (value instanceof Short) {
                                jSONObject2.put(str, value);
                            } else if (value instanceof Integer) {
                                jSONObject2.put(str, ((Number) value).intValue());
                            } else if (value instanceof Float) {
                                jSONObject2.put(str, value);
                            } else {
                                jSONObject2.put(str, value.toString());
                            }
                        }
                        jSONObject.put("attributes", jSONObject2);
                    }
                    jSONArray.put(jSONObject);
                }
                jSONObjectS.put("samples", jSONArray);
                nne nneVar3 = nne.a;
                Object obj2 = nne.c().get(xie.a);
                if ((obj2 instanceof cu3 ? (cu3) obj2 : null) == null) {
                    ju7.W(new LinkedHashMap());
                }
                try {
                    om6 om6VarB = ((tm6) nne.h.getValue()).b(new jg8(Uri.parse("https://sdk-api.apptracer.ru").buildUpon().appendEncodedPath("api/perf/upload").appendQueryParameter("crashToken", strA).toString(), mk9.h("application/json; charset=utf-8", jSONObjectS.toString())));
                    try {
                        be5 be5Var = (be5) om6VarB.o;
                        qr4.s((be5Var == null || (bArr = (byte[]) be5Var.c) == null) ? null : p0e.L(bArr), "PERFORMANCE_METRICS", null);
                        urd.l(om6VarB, null);
                        return;
                    } finally {
                    }
                } catch (Exception unused2) {
                    return;
                }
            case 4:
                mma mmaVar2 = (mma) this.b;
                goe goeVar = hoe.b;
                if (goeVar instanceof eoe) {
                    ((eoe) goeVar).a.add(mmaVar2);
                    return;
                } else if (goeVar instanceof foe) {
                    ((foe) goeVar).a.d(mmaVar2);
                    return;
                } else {
                    Objects.toString(goeVar);
                    return;
                }
            case 5:
                ((HandlerThread) this.b).quitSafely();
                return;
            case 6:
                UploadStarter.startUpload$lambda$0((String) this.b);
                return;
            case 7:
                UrlSharingListenerManagerImpl.saveUrlSharing$lambda$1((UrlSharingListenerManagerImpl) this.b);
                return;
            case 8:
                ((h2f) this.b).q();
                return;
            case 9:
                ((sn1) ((vj4) this.b).l).b(null);
                return;
            case 10:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 11:
                ((j6f) this.b).c();
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                v4b v4bVar = (v4b) this.b;
                v4bVar.getClass();
                int i = oze.a;
                g44 g44Var = ((h45) v4bVar.c).a.H0;
                g44Var.J(g44Var.e((se8) g44Var.o.e), 1021, new t34(5));
                return;
            case 13:
                d4b d4bVar = (d4b) this.b;
                d4bVar.getClass();
                int i2 = mze.a;
                f44 f44Var = ((g45) d4bVar.c).a.G0;
                f44Var.Q(f44Var.M((re8) f44Var.o.e), 1021, new t34(25));
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                pd pdVar = (pd) ((rgc) this.b).b;
                if (((Boolean) ((s16) pdVar.c).invoke()).booleanValue()) {
                    if (!pdVar.a) {
                        ((xwb) pdVar.b).log("OwnTalkingReporter", "on voice start detected and reported");
                        rgc rgcVar = (rgc) pdVar.Y;
                        if (rgcVar != null) {
                            pe1 pe1Var = (pe1) rgcVar.b;
                            ke1 ke1Var2 = pe1Var.a;
                            boolean zD = ke1Var2.d();
                            ke1Var2.n = true;
                            if (zD != ke1Var2.d() && (ge1Var = (ke1Var = pe1Var.a).a) != null) {
                                pe1Var.e(pe1Var.c(ge1Var), Collections.singletonList(ke1Var));
                            }
                        }
                        pdVar.a = true;
                    }
                    ((ajb) pdVar.o).c(jue.a);
                    return;
                }
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                eef eefVar = (eef) this.b;
                String strE = eefVar.h;
                if (eefVar.k) {
                    long j = eefVar.l;
                    if (j > 0) {
                        strE = eef.e(strE, "recoverTs", String.valueOf(j));
                    }
                }
                eefVar.q.n("transport.reconnect");
                synchronized (eefVar.b) {
                    eefVar.h = strE;
                }
                synchronized (eefVar.e) {
                    eefVar.f = false;
                    eefVar.a("reconnect");
                }
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ssf ssfVar = (ssf) this.b;
                ssfVar.a.getAction();
                ssfVar.b.d(null);
                return;
            case LangUtils.HASH_SEED /* 17 */:
                etf etfVar = (etf) this.b;
                etfVar.getClass();
                ((xic) etfVar.d).e0(new xle(20, etfVar));
                return;
            case 18:
                nwf nwfVar = (nwf) this.b;
                nwfVar.getClass();
                try {
                    nwfVar.d.getClass();
                    return;
                } catch (Throwable th) {
                    nwfVar.a.reportException("ProtocolInfo", "rtc.command.handle.command.onsent", th);
                    return;
                }
            case 19:
                nxf nxfVar = (nxf) this.b;
                r24 r24Var = nxfVar.g;
                if (r24Var != null) {
                    r24Var.a();
                    nxfVar.g = null;
                    nxfVar.D = 0;
                }
                nxfVar.b();
                return;
            case 20:
                ((f0) this.b).a();
                return;
            default:
                j8e j8eVar = (j8e) ((lde) this.b).b;
                ml7 ml7Var = (ml7) j8eVar.a;
                jl7 jl7Var = (jl7) j8eVar.o;
                if (ml7Var == null) {
                    return;
                }
                try {
                    jl7Var.e();
                    Size size = jl7Var.B;
                    DisplayMetrics displayMetrics = jl7Var.A;
                    if (displayMetrics.widthPixels != size.width || displayMetrics.heightPixels != size.height) {
                        jl7Var.n.log("OKRTCLmsAdapter", "Screen size did change" + size.width + "x" + size.height + "->" + displayMetrics.widthPixels + "x" + displayMetrics.heightPixels);
                        int i3 = displayMetrics.widthPixels;
                        size.width = i3;
                        int i4 = displayMetrics.heightPixels;
                        size.height = i4;
                        ((ml7) j8eVar.a).a(i3, i4);
                    }
                } catch (Throwable th2) {
                    jl7Var.n.reportException("OKRTCLmsAdapter", "Error on screen share size update", th2);
                }
                jl7Var.b((ml7) j8eVar.a);
                return;
        }
    }

    public /* synthetic */ pfe(Object obj, long j, int i, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
