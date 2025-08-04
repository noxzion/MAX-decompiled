package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.NetworkChangeDetector;
import org.webrtc.NetworkMonitor;
import org.webrtc.SessionDescription;

/* loaded from: classes2.dex */
public final class izc extends sl1 implements lfd, NetworkMonitor.NetworkObserver {
    public final c2b H0;
    public final pd4 I0;
    public final mfd J0;
    public long K0;
    public long L0;
    public final iue M0;
    public final oa2 N0;
    public final sg4 O0;

    public izc(hzc hzcVar) {
        super(hzcVar.h, hzcVar.g, hzcVar.m, hzcVar.o, hzcVar.p, hzcVar.q, hzcVar.b, hzcVar.v, hzcVar.w, hzcVar.A);
        S(this + " ctor");
        mfd mfdVar = hzcVar.i;
        this.J0 = mfdVar;
        this.I0 = hzcVar.c;
        this.H0 = hzcVar.r;
        mfdVar.k.add(this);
        this.N0 = new oa2();
        iue iueVar = new iue(hzcVar, this);
        this.M0 = iueVar;
        this.O0 = new sg4(hzcVar.o, iueVar);
        NetworkMonitor.getInstance().addObserver(this);
    }

    @Override // defpackage.sl1
    public final Map A() {
        int i;
        koc kocVar = this.M0.F0.b;
        if (kocVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = kocVar.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            nxf nxfVar = (nxf) entry.getValue();
            if (nxfVar != null) {
                r24 r24Var = nxfVar.g;
                long j = nxfVar.l.get();
                long j2 = nxfVar.m.get();
                long j3 = nxfVar.n.get();
                long j4 = nxfVar.o.get();
                Iterator it2 = it;
                HashMap map2 = map;
                long j5 = nxfVar.p.get();
                long j6 = nxfVar.q.get();
                long j7 = nxfVar.r.get();
                long j8 = nxfVar.s.get();
                long j9 = nxfVar.t.get();
                long j10 = nxfVar.y.get();
                long j11 = nxfVar.z.get();
                lje ljeVar = nxfVar.u;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long j12 = (long) ljeVar.b.b;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                double dConvert = timeUnit.convert(j12, timeUnit2);
                double dConvert2 = timeUnit.convert((long) nxfVar.v.b.b, timeUnit2);
                double dConvert3 = timeUnit.convert((long) nxfVar.w.b.b, timeUnit2);
                double dConvert4 = timeUnit.convert((long) nxfVar.x.b.b, timeUnit2);
                if (r24Var != null && (i = r24Var.Y) != 1 && i != 2) {
                    throw null;
                }
                if (r24Var != null) {
                    r24Var.B0.get();
                }
                if (r24Var != null) {
                    r24Var.C0.get();
                }
                map = map2;
                map.put((ge1) entry.getKey(), new loc(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, dConvert, dConvert2, dConvert3, dConvert4, (zz5) nxfVar.A.o));
                it = it2;
            }
        }
        return map;
    }

    @Override // defpackage.sl1
    public final void C(jsd jsdVar) {
        joc jocVar = new joc(this, 1, jsdVar);
        iue iueVar = this.M0;
        if (iueVar.F0 != null) {
            zla zlaVar = iueVar.F0;
            zlaVar.getClass();
            zlaVar.i("getStats.legacy", new tyf(zlaVar, new sla(zlaVar, 2, jocVar), 1));
        }
    }

    @Override // defpackage.sl1
    public final String D() {
        return "ServerCallTopology";
    }

    @Override // defpackage.sl1
    public final void E(ge1 ge1Var, List list, boolean z, rw0 rw0Var) {
        try {
            this.J0.h(x87.x(ge1Var, list, z), rw0Var);
        } catch (JSONException unused) {
            this.Y.reportException("ServerCallTopology", "server.topology.send.grantRoles", new Exception("server.topology.send.grantRoles"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fb  */
    @Override // defpackage.sl1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G() {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.izc.G():void");
    }

    @Override // defpackage.sl1
    public final void K(ge1 ge1Var, w2d w2dVar, boolean z, sw0 sw0Var) {
        try {
            this.J0.h(x87.y(ge1Var, w2dVar, z), sw0Var);
        } catch (JSONException unused) {
            this.Y.reportException("ServerCallTopology", "server.topology.send.pinParticipant", new Exception("server.topology.send.pinParticipant"));
        }
    }

    @Override // defpackage.sl1
    public final void L() {
        V(this + " release");
        NetworkMonitor.getInstance().removeObserver(this);
        this.a.removeCallbacksAndMessages(null);
        this.J0.k.remove(this);
        iue iueVar = this.M0;
        iueVar.j();
        iueVar.F0.p(true);
        super.L();
    }

    @Override // defpackage.sl1
    public final void M(long j, long j2) {
        bac bacVar = new bac(j, j2);
        this.o.A.d.b(this.Y, "ServerCallTopology", "send report-network-stat: " + bacVar);
        this.M0.F0.B().d(new bhc(new bhc(bacVar)));
    }

    @Override // defpackage.sl1
    public final void N(zwb zwbVar) {
        ArrayList arrayListY = gwf.y(zwbVar.c);
        if (arrayListY.isEmpty()) {
            return;
        }
        cod codVar = (cod) arrayListY.get(0);
        iw1 iw1VarC = zwbVar.c();
        if (iw1VarC != null) {
            ArrayList arrayListP = gwf.P(arrayListY, iw1VarC);
            if (!arrayListP.isEmpty()) {
                codVar = (cod) arrayListP.get(0);
            }
        }
        this.o.getClass();
        long j = codVar.o;
        if (j == this.K0 && codVar.p == this.L0) {
            return;
        }
        long j2 = codVar.p;
        if (j2 <= 0 || j <= 0) {
            return;
        }
        this.K0 = j;
        this.L0 = j2;
        dac dacVar = new dac(j2, j);
        dhc dhcVarB = this.M0.F0.B();
        sic sicVar = new sic(6, this);
        bhc bhcVar = new bhc(dacVar);
        bhcVar.c = sicVar;
        dhcVarB.d(new bhc(bhcVar));
    }

    @Override // defpackage.sl1
    public final void O(boolean z) {
        this.M0.F0.B().d(new bhc(new bhc(new mac(z))));
        iue iueVar = this.M0;
        iueVar.J0 = z;
        iueVar.F0.y0 = iueVar.J0;
    }

    @Override // defpackage.sl1
    public final void P(zrd zrdVar) {
        iue iueVar = this.M0;
        if (iueVar.F0 != null) {
            zla zlaVar = iueVar.F0;
            zlaVar.getClass();
            zlaVar.i("getStats.new", new tyf(zlaVar, new mf3(3, zrdVar), 1));
        }
    }

    @Override // defpackage.sl1
    public final void R(xm1 xm1Var, List list) {
        iue iueVar = this.M0;
        if (iueVar.F0.E()) {
            iueVar.F0.t1.p("video-" + xm1Var.b.c(), xm1Var, list);
        }
    }

    @Override // defpackage.sl1
    public final void T(List list) {
        S("updateDisplayLayouts, " + this);
        this.O0.a(list);
        this.N0.getClass();
        this.M0.k(oa2.C(list));
    }

    @Override // defpackage.sl1
    public final void U(ema emaVar) {
        iue iueVar = this.M0;
        iueVar.C0 = emaVar;
        if (iueVar.F0 != null) {
            iueVar.F0.I(iueVar.C0);
        }
    }

    public final void W() {
        this.M0.a();
    }

    @Override // defpackage.sl1, defpackage.wm1
    public final void a(mod modVar) {
        iue iueVar = this.M0;
        x7f x7fVar = (x7f) modVar.b;
        if (iueVar.F0 != null) {
            zla zlaVar = iueVar.F0;
            zlaVar.getClass();
            Integer numValueOf = Integer.valueOf(x7fVar.c);
            nw3 nw3Var = zlaVar.s1;
            if (x7fVar.equals((x7f) ((zzc) nw3Var.i).b.get(numValueOf))) {
                return;
            }
            zzc zzcVar = (zzc) nw3Var.i;
            zzcVar.getClass();
            zzcVar.b.put(Integer.valueOf(x7fVar.c), x7fVar);
            zlaVar.O0.log("PCRTCClient", "updateVideoQuality, " + zlaVar + " update=" + x7fVar);
            zlaVar.i("updateVideoQuality", new tyf(zlaVar, new sla(zlaVar, 1, x7fVar), 1));
        }
    }

    @Override // defpackage.sl1, defpackage.bc9
    public final void j(cc9 cc9Var) {
        iue iueVar = this.M0;
        iueVar.F0.s(cc9Var);
        iueVar.M0 = cc9Var;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) throws JSONException {
        String str;
        List listEmptyList;
        String string = jSONObject.getString("notification");
        if (!"producer-updated".equals(string)) {
            if ("consumer-answered".equals(string)) {
                this.M0.getClass();
                return;
            }
            return;
        }
        iue iueVar = this.M0;
        iueVar.getClass();
        iueVar.Y.log("UnifiedPeerConnection", "handleProducerUpdatedNotify, " + iueVar + " " + jSONObject);
        String string2 = jSONObject.getString("sessionId");
        if (iueVar.I0 && iueVar.L0.contains(string2)) {
            iueVar.Y.log("UnifiedPeerConnection", rf0.h("producer-updated contains expired sessionId: ", string2));
        } else {
            String string3 = jSONObject.getString("description");
            SessionDescription sessionDescription = new SessionDescription(SessionDescription.Type.OFFER, string3);
            Matcher matcher = iue.N0.matcher(string3);
            HashSet hashSet = iueVar.y0;
            hashSet.clear();
            while (matcher.find()) {
                hashSet.add(matcher.group(1));
            }
            if (!iueVar.I0 || (str = iueVar.K0) == null || str.equals(string2)) {
                if (iueVar.F0.q1 && iueVar.G0 != null) {
                    iueVar.Y.log("UnifiedPeerConnection", "producer is stable but offerForProducer exists");
                    iueVar.G0 = null;
                }
                if (iueVar.F0.q1) {
                    iueVar.Y.log("UnifiedPeerConnection", "set remote sdp=" + sessionDescription.type.canonicalForm() + " to " + iueVar.F0);
                    iueVar.F0.J(sessionDescription);
                } else {
                    iueVar.Y.log("UnifiedPeerConnection", iueVar.F0 + " is NOT STABLE, postpone set remote " + sessionDescription.type.canonicalForm() + " to it");
                    iueVar.G0 = sessionDescription;
                }
            } else {
                iueVar.L0.add(iueVar.K0);
                iueVar.Y.log("UnifiedPeerConnection", iueVar.F0 + " is JUST RECREATED, postpone set remote " + sessionDescription.type.canonicalForm() + " to it");
                iueVar.G0 = sessionDescription;
                iueVar.j();
                iueVar.a();
                if (iueVar.F0 != null) {
                    iueVar.F0.I(iueVar.C0);
                }
                iueVar.x0.e.c = false;
                if (!iueVar.F0.E()) {
                    zla zlaVar = iueVar.F0;
                    if (iueVar.a.d) {
                        izc izcVar = iueVar.B0;
                        izcVar.getClass();
                        listEmptyList = Collections.unmodifiableList(new ArrayList(izcVar.x0));
                    } else {
                        listEmptyList = Collections.emptyList();
                    }
                    zlaVar.y(listEmptyList);
                }
            }
            iueVar.K0 = string2;
        }
        S("resendDisplayLayouts, " + this);
        List list = this.O0.c;
        this.N0.getClass();
        this.M0.k(oa2.C(list));
        sg4 sg4Var = this.O0;
        sg4Var.e = true;
        sg4Var.a(sg4Var.c);
    }

    @Override // defpackage.sl1, defpackage.qx0
    public final void onActiveParticipantUpdated(px0 px0Var) {
        onActiveParticipantsRemoved(new ox0(px0Var.a, Collections.emptyList()));
    }

    @Override // defpackage.sl1, defpackage.qx0
    public final void onActiveParticipantsAdded(lx0 lx0Var) {
    }

    @Override // defpackage.sl1, defpackage.qx0
    public final void onActiveParticipantsChanged(mx0 mx0Var) {
    }

    @Override // defpackage.sl1, defpackage.qx0
    public final void onActiveParticipantsDeAnonimized(nx0 nx0Var) {
    }

    @Override // defpackage.sl1, defpackage.qx0
    public final void onActiveParticipantsRemoved(ox0 ox0Var) {
        S("onCallParticipantsRemoved, " + ox0Var.a.size());
        for (ke1 ke1Var : ox0Var.a) {
            ge1 ge1Var = ke1Var.a;
            if (ge1Var != null) {
                iue iueVar = this.M0;
                if (iueVar.F0.E()) {
                    iueVar.F0.t1.e(ge1Var, "video-" + ge1Var.c());
                }
            }
            ge1 ge1Var2 = ke1Var.a;
            if (ge1Var2 != null) {
                sg4 sg4Var = this.O0;
                Set hashSet = (Set) sg4Var.d.get(ge1Var2);
                if (hashSet == null) {
                    hashSet = new HashSet();
                }
                it4 it4Var = new it4();
                it4Var.a = ge1Var2;
                it4Var.b = w8f.a;
                hashSet.add(it4Var.a());
                it4 it4Var2 = new it4();
                it4Var2.a = ge1Var2;
                it4Var2.b = w8f.b;
                hashSet.add(it4Var2.a());
                lzc lzcVar = new lzc();
                lzcVar.a = true;
                ArrayList arrayList = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    arrayList.add(new mzc((xm1) it.next(), lzcVar));
                }
                gve gveVar = new gve(arrayList, false);
                dhc dhcVarB = ((iue) sg4Var.b).F0.B();
                rg4 rg4Var = new rg4(sg4Var, 2);
                rg4 rg4Var2 = new rg4(sg4Var, 3);
                bhc bhcVar = new bhc(gveVar);
                bhcVar.c = rg4Var;
                bhcVar.d = rg4Var2;
                dhcVarB.d(new bhc(bhcVar));
            }
        }
    }

    @Override // org.webrtc.NetworkMonitor.NetworkObserver
    public final void onConnectionTypeChanged(NetworkChangeDetector.ConnectionType connectionType) {
        S("onConnectionTypeChanged, " + this + ", type=" + connectionType);
        if (NetworkMonitor.isOnline()) {
            this.a.post(new gzc(this, 0));
        }
    }

    @Override // defpackage.sl1
    public final Runnable w() {
        this.o.b.getClass();
        return new gzc(this, 1);
    }

    @Override // defpackage.sl1
    public final ane y() {
        return ane.c;
    }
}
