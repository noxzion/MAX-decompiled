package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import androidx.media3.transformer.ExportException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import one.me.sdk.media.transformer.MediaTransformException;
import one.me.sdk.transfer.exceptions.HttpUrlExpiredException;
import org.apache.http.util.LangUtils;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.StatsObserver;
import org.webrtc.StatsReport;
import ru.ok.android.externcalls.sdk.waiting_room.ConversationWaitingParticipantId;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants;
import ru.ok.tamtam.errors.TamErrorException;
import ru.ok.tamtam.media.converter.VideoConverterException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class joc implements StatsObserver, iba, j26, tn1, au, bid, of3, lh7, l7e, yx7, h73 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ joc(bye byeVar) {
        this.a = 15;
        rxe rxeVar = rxe.UPLOADING;
        this.b = byeVar;
        this.c = rxeVar;
    }

    @Override // defpackage.iba
    public void J(jba jbaVar) {
        ((s16) this.b).invoke();
        int i = bld.$EnumSwitchMapping$0[jbaVar.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            ((s16) this.c).invoke();
        }
    }

    @Override // defpackage.l7e
    public Object a() {
        switch (this.a) {
            case 13:
                xic xicVar = (xic) ((vxe) this.b).c;
                xicVar.getClass();
                Iterable iterable = (Iterable) this.c;
                if (iterable.iterator().hasNext()) {
                    xicVar.m().compileStatement("DELETE FROM events WHERE _id in " + xic.m0(iterable)).execute();
                    break;
                }
                break;
            default:
                vxe vxeVar = (vxe) this.b;
                vxeVar.getClass();
                Iterator it = ((Map) this.c).entrySet().iterator();
                while (it.hasNext()) {
                    ((xic) vxeVar.i).U(((Integer) r1.getValue()).intValue(), qn7.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (this.a) {
            case 7:
                ((yfe) obj3).a.put((CharSequence) obj2, (xfe) obj);
                break;
            case 10:
                ewe eweVar = (ewe) obj3;
                eweVar.getClass();
                if (((Throwable) obj) instanceof HttpUrlExpiredException) {
                    vve vveVarB = ((wve) obj2).b();
                    vveVarB.d = null;
                    vveVarB.e = 0.0f;
                    eweVar.b(vveVarB.a());
                    break;
                }
                break;
            case 11:
                ewe eweVar2 = (ewe) obj3;
                eweVar2.getClass();
                StringBuilder sb = new StringBuilder("onErrorUpload: data=");
                fwe fweVar = (fwe) obj2;
                sb.append(fweVar);
                udd.s("ewe", sb.toString(), (Throwable) obj);
                eweVar2.d(fweVar);
                eweVar2.c(fweVar);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                Throwable th = (Throwable) obj;
                hxe hxeVar = (hxe) obj3;
                hxeVar.getClass();
                if ((th instanceof TamErrorException) && "invalid.token".equals(((TamErrorException) th).a.b)) {
                    fwe fweVarB = hxe.b((ys8) obj2);
                    ewe eweVar3 = hxeVar.a;
                    eweVar3.d(fweVarB);
                    eweVar3.c(fweVarB);
                    break;
                }
                break;
            case 22:
                j3f j3fVar = (j3f) obj3;
                j3fVar.getClass();
                Locale locale = Locale.ENGLISH;
                StringBuilder sb2 = new StringBuilder("onError: conversionData=");
                a3f a3fVar = (a3f) obj2;
                sb2.append(a3fVar);
                udd.s("j3f", sb2.toString(), (Throwable) obj);
                j3fVar.a(a3fVar);
                break;
            default:
                Throwable th2 = (Throwable) obj;
                l8f l8fVar = (l8f) obj3;
                if (!l8fVar.a(th2)) {
                    bd bdVar = (bd) l8fVar.c.get();
                    n10 n10Var = (n10) obj2;
                    if (bdVar != null) {
                        if (r1g.p(n10Var.i)) {
                            bdVar.f("ACTION_VIDEO_FETCH_FAILURE");
                        } else {
                            bdVar.g("ACTION_VIDEO_FETCH_FAILURE", n10Var.i);
                        }
                    }
                    udd.s("VideoRipper", "ripVideo: failed to fetch " + n10Var.h, th2);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public ch7 mo45apply(Object obj) {
        switch (this.a) {
            case 5:
                List list = (List) obj;
                ((p7e) this.b).toString();
                Objects.toString(list);
                if (list.isEmpty()) {
                    return new as6(1, new IllegalArgumentException("Unable to open capture session without surfaces"));
                }
                if (list.contains(null)) {
                    return new as6(1, new DeferrableSurface$SurfaceClosedException((xc4) ((List) this.c).get(list.indexOf(null)), "Surface closed"));
                }
                return ct0.w(list);
            default:
                ecc eccVar = (ecc) this.b;
                eccVar.getClass();
                List list2 = (List) this.c;
                Integer num = (Integer) ((pw1) list2.get(0)).b.d(pw1.j, 100);
                Objects.requireNonNull(num);
                int iIntValue = num.intValue();
                Integer num2 = (Integer) ((pw1) list2.get(0)).b.d(pw1.i, 0);
                Objects.requireNonNull(num2);
                int iIntValue2 = num2.intValue();
                ydc ydcVar = ((nzd) ((sic) eccVar.d).b).u;
                return ydcVar != null ? ((r4e) ydcVar.b).b(iIntValue, iIntValue2) : new as6(1, new Exception("Failed to take picture: pipeline is not ready."));
        }
    }

    @Override // defpackage.h73
    public void b(x63 x63Var) {
        switch (this.a) {
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                bye byeVar = (bye) this.b;
                String str = (String) this.c;
                byeVar.getClass();
                udd.q("bye", "removeUploadWithPhotoToken: token=" + str);
                synchronized (byeVar) {
                    byeVar.a.e(str).e(((zxe) byeVar.b.getValue()).e(str)).a();
                }
                if (x63Var.h()) {
                    return;
                }
                x63Var.b();
                return;
            case LangUtils.HASH_SEED /* 17 */:
                bye byeVar2 = (bye) this.b;
                wve wveVar = (wve) this.c;
                byeVar2.getClass();
                udd.q("bye", "putUpload: upload=" + wveVar);
                synchronized (byeVar2) {
                    byeVar2.a.a(wveVar).e(((zxe) byeVar2.b.getValue()).a(wveVar)).a();
                }
                if (x63Var.h()) {
                    return;
                }
                x63Var.b();
                return;
            case 18:
                dye dyeVar = (dye) this.b;
                dyeVar.getClass();
                wve wveVar2 = (wve) this.c;
                ((Map) dyeVar.b).put(wveVar2.a, wveVar2);
                x63Var.b();
                return;
            default:
                dye dyeVar2 = (dye) this.b;
                v1b v1bVar = (v1b) this.c;
                synchronized (((Map) dyeVar2.b)) {
                    try {
                        Iterator it = ((Map) dyeVar2.b).entrySet().iterator();
                        while (it.hasNext()) {
                            qxe qxeVar = ((wve) ((Map.Entry) it.next()).getValue()).h;
                            if ((qxeVar != null) && v1bVar.test(qxeVar)) {
                                it.remove();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (x63Var.h()) {
                    return;
                }
                x63Var.b();
                return;
        }
    }

    @Override // defpackage.yx7
    public void c(ex7 ex7Var) {
        List list;
        bye byeVar = (bye) this.b;
        rxe rxeVar = (rxe) this.c;
        byeVar.getClass();
        udd.q("bye", "getUploadsWithStatus: uploadStatus=" + rxeVar);
        synchronized (byeVar) {
            list = (List) ((zxe) byeVar.b.getValue()).f().b();
        }
        if (ex7Var.h()) {
            return;
        }
        if (list == null || list.isEmpty()) {
            ex7Var.b();
        } else {
            ex7Var.a(list);
        }
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        ig8 ig8Var = (ig8) obj;
        kqe kqeVar = (kqe) this.b;
        kqeVar.t.getClass();
        o55 o55VarA = kqeVar.q.a();
        String str = ig8Var.b;
        ExportException exportException = (ExportException) this.c;
        udd.s(str, "onError", exportException);
        MediaTransformException mediaTransformException = new MediaTransformException("Media transform failed", exportException);
        gg8 gg8Var = ig8Var.a;
        gg8Var.f.set(o55VarA);
        gg8Var.g.set(mediaTransformException);
        ig8Var.a();
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        ArrayList<rjb> arrayListY;
        boolean zE;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 6:
                ybe ybeVar = (ybe) obj2;
                ybeVar.getClass();
                wbe wbeVar = new wbe(i, ihdVar);
                t97 t97Var = ybeVar.B0;
                ((dce) t97Var.getValue()).f(false);
                vbe vbeVar = new vbe(wbeVar);
                dce dceVar = (dce) t97Var.getValue();
                ibe ibeVar = (ibe) obj;
                long jD = ybeVar.d(ibeVar);
                u1d u1dVar = (u1d) dceVar.Z.get();
                if (u1dVar != null && !dceVar.e(ibeVar, vbeVar)) {
                    u1dVar.g(ibeVar, false, jD, vbeVar);
                    break;
                }
                break;
            case 21:
                j3f j3fVar = (j3f) obj2;
                j3fVar.getClass();
                z2f z2fVar = (z2f) obj;
                a3f a3fVar = z2fVar.a;
                u98 u98Var = j3fVar.a;
                xh0 xh0Var = (xh0) u98Var;
                String str = z2fVar.c;
                xh0Var.getClass();
                rjbVar = null;
                try {
                    arrayListY = ete.y(Uri.parse(str), xh0Var.a, xh0Var);
                } catch (Throwable th) {
                    udd.s("xh0", "getAvailableQualitiesForVideo: failed", th);
                    arrayListY = null;
                }
                if (arrayListY != null && !arrayListY.isEmpty()) {
                    qjb qjbVar = a3fVar.b.a;
                    while (true) {
                        rjb rjbVar = rjbVar;
                        for (rjb rjbVar2 : arrayListY) {
                            if (rjbVar2.a == qjbVar) {
                                break;
                            }
                        }
                        if (rjbVar == null) {
                            if (!ihdVar.h()) {
                                ihdVar.onError(new VideoConverterException("no available quality found for video"));
                                break;
                            }
                        } else {
                            boolean z = rjbVar.f;
                            f3f f3fVar = a3fVar.b;
                            if (z && f3fVar.b == 0.0f && f3fVar.c == 1.0f && !f3fVar.d) {
                                e06 e06VarA = z2fVar.a();
                                e06VarA.o = str;
                                z2fVar = new z2f(e06VarA);
                                zE = true;
                            } else {
                                zl3.j(z2fVar.d);
                                try {
                                    zE = ((o6a) u98Var).e(z2fVar.c, z2fVar.d, f3fVar.b, f3fVar.c, rjbVar, f3fVar.d, new are(20));
                                    bd bdVar = j3fVar.d;
                                    if (zE) {
                                        bdVar.f("VIDEO_CONVERT_SUCCESS");
                                    } else {
                                        bdVar.f("VIDEO_CONVERT_ERROR");
                                    }
                                } catch (InterruptedException e) {
                                    if (ihdVar.h()) {
                                        return;
                                    }
                                    ihdVar.onError(e);
                                    return;
                                }
                            }
                            if (!ihdVar.h()) {
                                if (zE) {
                                    e06 e06VarA2 = z2fVar.a();
                                    e06VarA2.a = true;
                                    ihdVar.a(new z2f(e06VarA2));
                                    break;
                                } else {
                                    ihdVar.onError(new VideoConverterException("failed to convert video"));
                                    break;
                                }
                            }
                        }
                    }
                } else if (!ihdVar.h()) {
                    ihdVar.onError(new VideoConverterException("no available qualities for video"));
                    break;
                }
                break;
            default:
                WaitingRoomParticipants.resolveInternalIdSingle$lambda$1((WaitingRoomParticipants) obj2, (ConversationWaitingParticipantId) obj, ihdVar);
                break;
        }
    }

    @Override // org.webrtc.StatsObserver
    public void onComplete(StatsReport[] statsReportArr) {
        String str;
        StatsReport[] statsReportArr2 = statsReportArr;
        izc izcVar = (izc) this.b;
        izcVar.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = statsReportArr2.length;
        int i = 0;
        while (i < length) {
            StatsReport statsReport = statsReportArr2[i];
            if ("ssrc".equals(statsReport.type) && "ssrc".equals(statsReport.type)) {
                StatsReport.Value[] valueArr = statsReport.values;
                int length2 = valueArr.length;
                int i2 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    if (i2 < length2) {
                        StatsReport.Value value = valueArr[i2];
                        if ("googTrackId".equals(value.name)) {
                            String str2 = value.value;
                            if (str2 != null && str2.endsWith("audio-mix")) {
                                arrayList2.add(new wwf(null, true, false));
                                arrayList.add(statsReport);
                                break;
                            }
                            String str3 = value.value;
                            ge1 ge1VarB = (TextUtils.isEmpty(str3) || !str3.startsWith("audio-") || str3.length() == 6) ? null : ge1.b(str3.substring(6));
                            if (ge1VarB == null) {
                                ge1VarB = x87.x0(str3);
                            }
                            if (ge1VarB == null) {
                                d dVar = izcVar.w0;
                                if (dVar != null && (str = value.value) != null && str.startsWith(((jl7) dVar.a().b).m)) {
                                    arrayList2.add(new wwf(null, false, true));
                                    arrayList.add(statsReport);
                                    break;
                                }
                            } else {
                                arrayList2.add(new wwf(ge1VarB, false, false));
                                arrayList.add(statsReport);
                                break;
                            }
                        } else if ("mediaType".equals(value.name) && MediaStreamTrack.AUDIO_TRACK_KIND.equals(value.value)) {
                            z = true;
                        } else if ("packetsReceived".equals(value.name)) {
                            z2 = true;
                        }
                        if (z && z2) {
                            arrayList2.add(new wwf(null, true, false));
                            arrayList.add(statsReport);
                            break;
                        }
                        i2++;
                    }
                }
            }
            i++;
            statsReportArr2 = statsReportArr;
        }
        izcVar.a.post(new co1(izcVar, statsReportArr, (StatsReport[]) arrayList.toArray(new StatsReport[0]), arrayList2, (jsd) this.c, 7));
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        switch (this.a) {
            case 4:
                y4e y4eVar = (y4e) this.b;
                y4eVar.getClass();
                ((AtomicReference) this.c).set(sn1Var);
                return "SurfaceRequest-surface-recreation(" + y4eVar.hashCode() + ")";
            case 8:
                jhe jheVar = (jhe) this.b;
                y4e y4eVar2 = jheVar.h;
                mh4 mh4VarJ = pa2.j();
                jv1 jv1Var = new jv1(9, sn1Var);
                Surface surface = (Surface) this.c;
                y4eVar2.b(surface, mh4VarJ, jv1Var);
                return "provideSurface[request=" + jheVar.h + " surface=" + surface + "]";
            default:
                ((h2f) this.b).getClass();
                Integer numValueOf = Integer.valueOf(sn1Var.hashCode());
                y1d y1dVar = (y1d) this.c;
                ((nc9) y1dVar.b.g).a.put("androidx.camera.video.VideoCapture.streamUpdate", numValueOf);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                d2f d2fVar = new d2f(atomicBoolean, sn1Var, y1dVar);
                sn1Var.a(new ncd(atomicBoolean, y1dVar, d2fVar, 11), pa2.j());
                y1dVar.b.b(d2fVar);
                return String.format("%s[0x%x]", "androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(sn1Var.hashCode()));
        }
    }

    public /* synthetic */ joc(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        ((lud) this.b).getClass();
        bud budVar = (bud) this.c;
        long j = budVar.a;
        vtd vtdVar = new vtd();
        vtdVar.a = j;
        vtdVar.b = budVar.b;
        vtdVar.c = budVar.c;
        vtdVar.d = budVar.d;
        vtdVar.e = budVar.e;
        vtdVar.f = budVar.f;
        vtdVar.g = budVar.g;
        vtdVar.h = (List) obj;
        vtdVar.i = budVar.i;
        return new xtd(vtdVar);
    }
}
