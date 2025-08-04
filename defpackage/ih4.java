package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.IceCandidate;
import org.webrtc.NetworkChangeDetector;
import org.webrtc.NetworkMonitor;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;

/* loaded from: classes2.dex */
public final class ih4 extends sl1 implements lfd, yla, NetworkMonitor.NetworkObserver {
    public final bd4 H0;
    public final Context I0;
    public final mfd J0;
    public final pd4 K0;
    public final ocd L0;
    public final ExecutorService M0;
    public final HashMap N0;
    public final HashMap O0;
    public final HashMap P0;
    public final ud Q0;
    public final HashMap R0;
    public final HashMap S0;
    public final gvf T0;
    public final eje U0;
    public final ihc V0;
    public final cia W0;
    public final gh4 X0;
    public final boolean Y0;

    public ih4(hh4 hh4Var) {
        super(hh4Var.h, hh4Var.g, hh4Var.j, hh4Var.k, hh4Var.l, hh4Var.m, hh4Var.b, hh4Var.q, hh4Var.r, null);
        this.N0 = new HashMap();
        this.O0 = new HashMap();
        this.P0 = new HashMap();
        this.R0 = new HashMap();
        this.S0 = new HashMap();
        this.X0 = new gh4(this, 1);
        S(this + " ctor");
        this.T0 = hh4Var.o;
        this.U0 = hh4Var.t;
        this.Q0 = new ud(hh4Var.k);
        this.I0 = hh4Var.e;
        mfd mfdVar = hh4Var.i;
        this.J0 = mfdVar;
        this.L0 = hh4Var.a;
        this.M0 = hh4Var.d;
        this.K0 = hh4Var.c;
        this.Y0 = hh4Var.n;
        this.H0 = hh4Var.p;
        mfdVar.k.add(this);
        this.V0 = hh4Var.s;
        Iterator it = this.z0.i().iterator();
        while (it.hasNext()) {
            this.N0.put(((ke1) it.next()).a, X());
        }
        pe0 pe0Var = this.o.A;
        ne0 ne0Var = pe0Var.d;
        cia ciaVar = this.W0;
        cia ciaVar2 = null;
        if (ciaVar != null) {
            ciaVar.f.invoke("stop reporter");
            c97 c97Var = ciaVar.g;
            if (c97Var != null) {
                bj4.a(c97Var);
            }
            ciaVar.g = null;
            ciaVar.h = null;
        }
        xwb xwbVar = this.Y;
        gw2 gw2Var = new gw2(8, this);
        ka kaVar = new ka(this, 13, ne0Var);
        cac cacVar = pe0Var.b;
        if (cacVar != null) {
            av3 av3Var = new av3(pe0Var, 2, xwbVar);
            iw0 iw0Var = pe0Var.a;
            ciaVar2 = new cia(cacVar, iw0Var != null ? new yha(iw0Var, av3Var) : new mk9(14), xwbVar, gw2Var, kaVar, av3Var);
        }
        this.W0 = ciaVar2;
        if (ciaVar2 != null) {
            qmc qmcVarA = de.a();
            ciaVar2.f.invoke("start reporter");
            c97 c97Var2 = ciaVar2.g;
            if (c97Var2 != null) {
                bj4.a(c97Var2);
            }
            ciaVar2.h = qmcVarA;
            nu9 nu9VarN = ms9.l(ciaVar2.a.b, TimeUnit.MILLISECONDS).n(qmcVarA);
            uxf uxfVar = new uxf(ciaVar2, 0);
            uxf uxfVar2 = new uxf(ciaVar2, 1);
            c97 c97Var3 = new c97(new k2e(ciaVar2), new fte(ciaVar2), z3d.i);
            Objects.requireNonNull(c97Var3, "observer is null");
            try {
                st9 st9Var = new st9(c97Var3, uxfVar2, 1);
                Objects.requireNonNull(st9Var, "observer is null");
                try {
                    nu9VarN.a(new zt9(st9Var, uxfVar, 1));
                    ciaVar2.g = c97Var3;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th) {
                    ek8.a0(th);
                    xs7.F(th);
                    NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                    nullPointerException.initCause(th);
                    throw nullPointerException;
                }
            } catch (NullPointerException e2) {
                throw e2;
            } catch (Throwable th2) {
                ek8.a0(th2);
                xs7.F(th2);
                NullPointerException nullPointerException2 = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                nullPointerException2.initCause(th2);
                throw nullPointerException2;
            }
        }
        NetworkMonitor.getInstance().addObserver(this);
    }

    public static ge1 W(zla zlaVar, HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() == zlaVar) {
                return (ge1) entry.getKey();
            }
        }
        return null;
    }

    @Override // defpackage.sl1
    public final void C(jsd jsdVar) {
        d59.e();
        for (Map.Entry entry : this.O0.entrySet()) {
            ge1 ge1Var = (ge1) entry.getKey();
            zla zlaVar = (zla) entry.getValue();
            xz xzVar = new xz(this, ge1Var, jsdVar, 7);
            zlaVar.getClass();
            zlaVar.i("getStats.legacy", new tyf(zlaVar, new sla(zlaVar, 2, xzVar), 1));
        }
    }

    @Override // defpackage.sl1
    public final String D() {
        return "DirectCallTopology";
    }

    @Override // defpackage.sl1
    public final void E(ge1 ge1Var, List list, boolean z, rw0 rw0Var) {
        try {
            this.J0.h(x87.x(ge1Var, list, z), rw0Var);
        } catch (JSONException unused) {
            this.Y.logException("DirectCallTopology", "direct.topology.send.grantRoles", new Exception("direct.topology.send.grantRoles"));
        }
    }

    @Override // defpackage.sl1
    public final void F() {
        v("handleIceApplyPermissionChanged, " + this + ", isPermitted=true");
        ud udVar = this.Q0;
        udVar.b = true;
        if (I()) {
            for (Map.Entry entry : this.O0.entrySet()) {
                ke1 ke1VarZ = z((ge1) entry.getKey());
                if (ke1VarZ != null) {
                    udVar.g(ke1VarZ, (zla) entry.getValue());
                }
            }
        }
    }

    @Override // defpackage.sl1
    public final void G() {
        StringBuilder sb = new StringBuilder("handleStateChanged, ");
        sb.append(this);
        sb.append(", state=");
        String strB = sl1.B(1);
        sb.append(strB);
        S(sb.toString());
        boolean zI = I();
        mfd mfdVar = this.J0;
        if (zI) {
            this.Y.log("DirectCallTopology", "enable processing signaling replies in " + strB + " state");
            mfdVar.k.add(this);
            U(this.F0);
        } else {
            V("disable processing signaling replies in " + strB + " state");
            mfdVar.k.remove(this);
        }
        a0();
    }

    @Override // defpackage.sl1
    public final void K(ge1 ge1Var, w2d w2dVar, boolean z, sw0 sw0Var) {
        try {
            this.J0.h(x87.y(ge1Var, w2dVar, z), sw0Var);
        } catch (JSONException unused) {
            this.Y.logException("DirectCallTopology", "direct.topology.send.pinParticipant", new Exception("direct.topology.send.pinParticipant"));
        }
    }

    @Override // defpackage.sl1
    public final void L() {
        V(this + " release");
        NetworkMonitor.getInstance().removeObserver(this);
        this.a.removeCallbacksAndMessages(null);
        this.J0.k.remove(this);
        HashMap map = this.N0;
        for (zla zlaVar : map.values()) {
            zlaVar.d1 = null;
            zlaVar.p(true);
        }
        HashMap map2 = this.O0;
        for (zla zlaVar2 : map2.values()) {
            zlaVar2.d1 = null;
            zlaVar2.p(true);
        }
        map.clear();
        map2.clear();
        this.P0.clear();
        ((HashMap) this.Q0.c).clear();
        this.R0.clear();
        this.S0.clear();
        cia ciaVar = this.W0;
        if (ciaVar != null) {
            ciaVar.f.invoke("stop reporter");
            c97 c97Var = ciaVar.g;
            if (c97Var != null) {
                bj4.a(c97Var);
            }
            ciaVar.g = null;
            ciaVar.h = null;
        }
        super.L();
    }

    @Override // defpackage.sl1
    public final void P(zrd zrdVar) {
        d59.e();
        Iterator it = this.O0.entrySet().iterator();
        while (it.hasNext()) {
            zla zlaVar = (zla) ((Map.Entry) it.next()).getValue();
            zlaVar.getClass();
            zlaVar.i("getStats.new", new tyf(zlaVar, new mf3(3, zrdVar), 1));
        }
    }

    @Override // defpackage.sl1
    public final void Q(List list) {
        S("setIceServers, " + this);
        super.Q(list);
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(this.x0));
        for (zla zlaVar : this.O0.values()) {
            zlaVar.getClass();
            zlaVar.O0.log("PCRTCClient", "setConfig, servers=" + listUnmodifiableList + ", " + zlaVar);
            zlaVar.i("setConfig", new tyf(zlaVar, new sla(zlaVar, 4, listUnmodifiableList), 1));
        }
    }

    @Override // defpackage.sl1
    public final void R(xm1 xm1Var, List list) {
        S("setRemoteVideoRenderers, " + this + ", " + xm1Var);
        d59.e();
        zla zlaVar = (zla) this.O0.get(xm1Var.b);
        if (zlaVar == null) {
            V("peer connection not found for " + xm1Var);
            return;
        }
        String str = (String) this.P0.get(xm1Var.b);
        if (!TextUtils.isEmpty(str)) {
            zlaVar.t1.p(str, xm1Var, list);
            return;
        }
        V(this + ": video track not found for " + xm1Var);
    }

    @Override // defpackage.sl1
    public final void U(ema emaVar) {
        Iterator it = this.O0.entrySet().iterator();
        while (it.hasNext()) {
            zla zlaVar = (zla) ((Map.Entry) it.next()).getValue();
            if (zlaVar != null) {
                zlaVar.I(emaVar);
                return;
            }
        }
    }

    public final zla X() {
        bma bmaVar;
        v("> createPeerConnectionClient, " + this);
        xla xlaVar = new xla();
        xlaVar.a = this.L0;
        xlaVar.b = this.w0;
        xlaVar.c = this.M0;
        xlaVar.e = this.I0;
        xlaVar.q = 0;
        xlaVar.f = this.X;
        xlaVar.g = this.Y;
        fe1 fe1Var = this.o;
        xlaVar.d = fe1Var;
        xlaVar.r = this.Y0;
        xlaVar.w = this.T0;
        xlaVar.n = fe1Var.p;
        xlaVar.o = fe1Var.q;
        xlaVar.p = fe1Var.r;
        xlaVar.t = zla.A().a;
        cma cmaVarA = zla.A();
        boolean z = true;
        if (!cmaVarA.i && ((bmaVar = cmaVarA.j) == null || !bmaVar.a)) {
            z = false;
        }
        xlaVar.u = z;
        xlaVar.v = fe1Var.B.g;
        bd4 bd4Var = this.H0;
        h2d h2dVar = (h2d) bd4Var.o;
        xlaVar.y = new ni(bd4Var, h2dVar);
        xlaVar.x = new kj(bd4Var, h2dVar, null);
        ((bi) bd4Var.c).getClass();
        xlaVar.z = 4;
        xlaVar.B = false;
        xlaVar.C = this.U0;
        xlaVar.D = this.G0;
        zla zlaVarA = xlaVar.a();
        zlaVarA.d1 = this;
        zlaVarA.Z0 = null;
        zlaVarA.a1 = false;
        zlaVarA.e1 = null;
        zlaVarA.f1 = null;
        zlaVarA.g1 = null;
        zlaVarA.i1 = null;
        zlaVarA.i("createPeerConnectionFactoryInternal", new ola(zlaVarA, 2));
        v("< createPeerConnectionClient, " + this);
        return zlaVarA;
    }

    public final void Y(ke1 ke1Var) {
        S("maybeProcessRemoteAnswers, for " + ke1Var);
        if (!ke1Var.b()) {
            V(ke1Var + " still not accepted call");
            return;
        }
        vwf vwfVar = (vwf) this.S0.get(ke1Var.a);
        if (vwfVar == null || !vwfVar.e) {
            return;
        }
        HashMap map = vwfVar.a;
        SessionDescription sessionDescription = (SessionDescription) map.get(ke1Var.j);
        if (sessionDescription != null) {
            StringBuilder sb = new StringBuilder("Found answer for ");
            sb.append(ke1Var);
            sb.append(", peerid=");
            this.Y.log("DirectCallTopology", wn6.l(sb, (String) ke1Var.j.a, ", apply it"));
            vwfVar.c = sessionDescription;
            map.clear();
            ((zla) this.O0.get(ke1Var.a)).J(sessionDescription);
        }
    }

    public final void Z(zla zlaVar, PeerConnection.IceConnectionState iceConnectionState) {
        S("maybeRestart, " + this);
        if (!I()) {
            V(this + ": is not active yet");
            return;
        }
        if (!NetworkMonitor.isOnline()) {
            V("No net connectivity");
            return;
        }
        if (iceConnectionState == PeerConnection.IceConnectionState.FAILED) {
            v(zlaVar + " has " + iceConnectionState + " state");
            if (!zlaVar.E() || !zlaVar.q1) {
                V(zlaVar + " not ready or not stable");
                return;
            }
            vwf vwfVar = (vwf) this.S0.get(W(zlaVar, this.O0));
            if (vwfVar == null || vwfVar.d) {
                return;
            }
            V("Ice failed, restart " + zlaVar);
            vwfVar.d = true;
            vwfVar.e = false;
            vwfVar.c = null;
            vwfVar.a.clear();
            zlaVar.x(true);
        }
    }

    public final void a0() {
        S("maybeCreateConnection, " + this);
        if (!I()) {
            this.Y.log("DirectCallTopology", this + ": is not active yet");
            return;
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(this.x0));
        for (zla zlaVar : this.N0.values()) {
            if (!zlaVar.E() && !zlaVar.n1) {
                zlaVar.y(listUnmodifiableList);
            }
        }
        c0();
        b0();
    }

    @Override // defpackage.yla
    public final void b(zla zlaVar, SessionDescription sessionDescription) {
        S("onPeerConnectionRemoteDescription, " + this + ", type=" + sessionDescription.type + ", " + zlaVar);
        ge1 ge1VarW = W(zlaVar, this.O0);
        if (sessionDescription.type != SessionDescription.Type.OFFER || this.R0.get(ge1VarW) == null) {
            return;
        }
        zlaVar.w();
    }

    public final void b0() {
        zla zlaVar;
        S("maybeProcessSelfAnswers");
        if (!I()) {
            V(this + ": is not active yet");
            return;
        }
        for (Map.Entry entry : this.R0.entrySet()) {
            ge1 ge1Var = (ge1) entry.getKey();
            vwf vwfVar = (vwf) entry.getValue();
            if (vwfVar.b == null) {
                throw new IllegalStateException("Offer not found for participant=" + ge1Var);
            }
            if (!vwfVar.d && !vwfVar.e && (zlaVar = (zla) this.O0.get(ge1Var)) != null) {
                this.Y.log("DirectCallTopology", this + ": start processing scheduled answer for participant=" + ge1Var);
                vwfVar.d = true;
                zlaVar.J(vwfVar.b);
            }
        }
    }

    @Override // defpackage.yla
    public final void c(zla zlaVar) {
        S("onPeerConnectionRenegotiationNeeded, " + this + ", " + zlaVar);
    }

    public final void c0() {
        zla zlaVar;
        S("maybeProcessSelfOffers");
        if (!I()) {
            V(this + ": is not active yet");
            return;
        }
        for (Map.Entry entry : this.S0.entrySet()) {
            ge1 ge1Var = (ge1) entry.getKey();
            vwf vwfVar = (vwf) entry.getValue();
            if (!vwfVar.d && !vwfVar.e && (zlaVar = (zla) this.O0.get(ge1Var)) != null) {
                this.Y.log("DirectCallTopology", this + ": start processing scheduled offer for participant=" + ge1Var);
                vwfVar.d = true;
                vwfVar.a.clear();
                vwfVar.c = null;
                zlaVar.x(false);
            }
        }
    }

    @Override // defpackage.yla
    public final void d(zla zlaVar) {
        rl1 rl1Var;
        S("onPeerConnectionCreated, " + this + ", " + zlaVar);
        HashMap map = this.N0;
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getValue() == zlaVar) {
                map.remove(entry.getKey());
                if (this.F0 != null) {
                    ((zla) entry.getValue()).I(this.F0);
                }
                this.O0.put((ge1) entry.getKey(), (zla) entry.getValue());
            }
        }
        a0();
        if (map.size() != 0 || (rl1Var = this.C0) == null) {
            return;
        }
        ((gx0) rl1Var).z(this);
    }

    @Override // defpackage.yla
    public final void e() {
        this.Y.logException("DirectCallTopology", "direct.topology.create.sdp.failed", new Exception("direct.topology.create.sdp.failed"));
    }

    @Override // defpackage.yla
    public final void f(String str) {
    }

    @Override // defpackage.yla
    public final void g() {
        this.Y.logException("DirectCallTopology", "direct.topology.set.sdp.failed", new Exception("direct.topology.set.sdp.failed"));
    }

    @Override // defpackage.yla
    public final void h(zla zlaVar, String str) {
        ge1 ge1Var;
        S("onPeerConnectionRemoteVideoTrackAdded, " + this + ", track=" + str + ", " + zlaVar);
        ke1 ke1VarZ = z(W(zlaVar, this.O0));
        if (ke1VarZ == null || (ge1Var = ke1VarZ.a) == null) {
            V(this + ": participant not found for " + d59.c(zlaVar));
            return;
        }
        this.P0.put(ge1Var, str);
        ge1 ge1Var2 = ke1VarZ.a;
        pd4 pd4Var = this.K0;
        if (pd4Var.isEnabled()) {
            Map remoteVideoRenderers = pd4Var.getRemoteVideoRenderers(ge1Var2);
            for (xm1 xm1Var : remoteVideoRenderers.keySet()) {
                List list = (List) remoteVideoRenderers.get(xm1Var);
                if (list != null) {
                    zlaVar.t1.p(str, xm1Var, list);
                }
            }
        }
    }

    @Override // defpackage.yla
    public final void i(zla zlaVar, IceCandidate[] iceCandidateArr) {
        S("onPeerConnectionIceCandidatesRemoved, " + this + ", " + zlaVar);
        ge1 ge1VarW = W(zlaVar, this.O0);
        StringBuilder sb = new StringBuilder("sendRemovedIceCandidatesRequest, participant=");
        sb.append(ge1VarW);
        S(sb.toString());
        try {
            this.J0.i(x87.A(ge1VarW, iceCandidateArr));
        } catch (JSONException unused) {
            this.Y.logException("DirectCallTopology", "direct.topology.send.remove.ice", new Exception("direct.topology.create.remove.ice.request"));
        }
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) throws JSONException {
        String string;
        String string2 = jSONObject.getString("notification");
        string2.getClass();
        if (string2.equals("custom-data")) {
            pe0 pe0Var = this.o.A;
            ne0 ne0Var = pe0Var.d;
            boolean z = pe0Var.c.a;
            final cia ciaVar = this.W0;
            if (!z || ciaVar == null) {
                StringBuilder sb = new StringBuilder("enabled && reporter != null = ");
                sb.append(z);
                sb.append(" && ");
                sb.append(ciaVar != null);
                string = sb.toString();
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sdk");
                    if (jSONObjectOptJSONObject2 == null) {
                        string = "no sdk";
                    } else if (jSONObjectOptJSONObject2.optString("type").equals("bad-net")) {
                        final double dOptDouble = jSONObjectOptJSONObject2.optDouble("bitrate");
                        ciaVar.f.invoke("submit bitrate: " + dOptDouble);
                        qmc qmcVar = ciaVar.h;
                        if (qmcVar != null) {
                            qmcVar.b(new Runnable() { // from class: zha
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ciaVar.b.b(dOptDouble);
                                }
                            });
                        }
                        string = "received bad-net: " + jSONObjectOptJSONObject2;
                    } else {
                        string = "type != bad-net";
                    }
                } else {
                    string = "no data";
                }
            }
            ne0Var.b(this.Y, "DirectCallTopology", "handleCustomDataNotification: " + string);
            return;
        }
        if (string2.equals("transmitted-data")) {
            ge1 ge1VarJ = x87.J(jSONObject);
            ke1 ke1VarZ = z(ge1VarJ);
            if (ke1VarZ == null) {
                this.Y.reportException("DirectCallTopology", "transmitted.data.npe", new Exception("td.unknown.participant.in.p2p"));
                return;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.getJSONObject("data").optJSONObject("sdp");
            ArrayList arrayList = null;
            SessionDescription sessionDescription = jSONObjectOptJSONObject3 != null ? new SessionDescription(SessionDescription.Type.fromCanonicalForm(jSONObjectOptJSONObject3.getString("type")), jSONObjectOptJSONObject3.getString("sdp")) : null;
            if (sessionDescription != null) {
                if (sessionDescription.type == SessionDescription.Type.ANSWER) {
                    vwf vwfVar = (vwf) this.S0.get(ge1VarJ);
                    if (vwfVar == null) {
                        StringBuilder sb2 = new StringBuilder("no.scheduled.offer.found");
                        if (this.R0.get(ge1VarJ) != null) {
                            sb2.append(".but.answer.found");
                        }
                        this.Y.logException("DirectCallTopology", "answer.invariant", new Exception(sb2.toString()));
                        return;
                    }
                    if (!vwfVar.e) {
                        this.Y.logException("DirectCallTopology", "direct.topology.no.offer.for.answer", new Exception("offer.is.not.ready.yet"));
                        return;
                    }
                    if (vwfVar.c != null) {
                        this.Y.log("DirectCallTopology", "Answer was already applied from " + ke1VarZ);
                        return;
                    }
                    wia wiaVarT = x87.t(jSONObject);
                    if (wiaVarT != null) {
                        vwfVar.a.put(wiaVarT, sessionDescription);
                        Y(ke1VarZ);
                        return;
                    } else {
                        this.Y.log("DirectCallTopology", "sdp=" + jSONObject.toString());
                        this.Y.logException("DirectCallTopology", "direct.topology.bad.sdp", new Exception("bad.sdp.answer.from.participant"));
                        return;
                    }
                }
                return;
            }
            ud udVar = this.Q0;
            zla zlaVar = (zla) this.O0.get(ge1VarJ);
            ((xwb) udVar.o).log("IceCandidatesHandler", "handleTransmittedData, " + ke1VarZ);
            wia wiaVarT2 = x87.t(jSONObject);
            if (wiaVarT2 == null) {
                ((xwb) udVar.o).log("IceCandidatesHandler", "No peer specified for " + ke1VarZ);
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("candidate");
            IceCandidate iceCandidate = jSONObjectOptJSONObject4 != null ? new IceCandidate(jSONObjectOptJSONObject4.getString("sdpMid"), jSONObjectOptJSONObject4.getInt("sdpMLineIndex"), jSONObjectOptJSONObject4.getString("candidate")) : null;
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("candidates-removed");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList2 = new ArrayList(jSONArrayOptJSONArray.length());
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                    arrayList2.add(jSONObject3 != null ? new IceCandidate(jSONObject3.getString("sdpMid"), jSONObject3.getInt("sdpMLineIndex"), jSONObject3.getString("candidate")) : null);
                }
                arrayList = arrayList2;
            }
            if (iceCandidate == null && arrayList == null) {
                return;
            }
            Map map = (Map) ((HashMap) udVar.c).get(ke1VarZ);
            if (map == null) {
                map = new HashMap();
                ((HashMap) udVar.c).put(ke1VarZ, map);
            }
            wia wiaVar = (wia) map.get(wiaVarT2);
            if (wiaVar == null) {
                wiaVar = new wia(new ArrayList(), new ArrayList());
                map.put(wiaVarT2, wiaVar);
            }
            if (iceCandidate != null) {
                ((List) wiaVar.a).add(iceCandidate);
            }
            if (arrayList != null) {
                ((List) wiaVar.b).addAll(arrayList);
            }
            udVar.g(ke1VarZ, zlaVar);
        }
    }

    @Override // defpackage.yla
    public final void l(zla zlaVar, PeerConnection.SignalingState signalingState) {
        S("onPeerConnectionSignalingState, " + this + " state=" + signalingState + ", " + zlaVar);
        if (signalingState == PeerConnection.SignalingState.STABLE) {
            Z(zlaVar, zlaVar.C());
        }
        ke1 ke1VarZ = z(W(zlaVar, this.O0));
        if (ke1VarZ != null) {
            this.Q0.g(ke1VarZ, zlaVar);
        }
    }

    @Override // defpackage.yla
    public final void m(zla zlaVar, IceCandidate iceCandidate) {
        S("onPeerConnectionIceCandidate, " + this + ", " + zlaVar);
        ge1 ge1VarW = W(zlaVar, this.O0);
        S("sendIceCandidateRequest, participant=" + ge1VarW + ", candidate=" + iceCandidate);
        try {
            this.J0.i(x87.z(ge1VarW, iceCandidate));
        } catch (JSONException unused) {
            this.Y.logException("DirectCallTopology", "direct.topology.send.add.ice", new Exception("direct.topology.create.add.ice.request"));
        }
    }

    @Override // defpackage.yla
    public final void n(zla zlaVar, SessionDescription sessionDescription) {
        rl1 rl1Var;
        S("onPeerConnectionLocalDescription, " + this + ", type=" + sessionDescription.type + ", " + zlaVar);
        ge1 ge1VarW = W(zlaVar, this.O0);
        ke1 ke1VarZ = z(ge1VarW);
        if (ke1VarZ == null) {
            this.Y.logException("DirectCallTopology", "local.sdp.npe", new Exception("set.local.sdp.for.died.participant"));
            return;
        }
        SessionDescription.Type type = sessionDescription.type;
        SessionDescription.Type type2 = SessionDescription.Type.OFFER;
        if (type == type2) {
            vwf vwfVar = (vwf) this.S0.get(ge1VarW);
            if (vwfVar == null) {
                throw new IllegalStateException();
            }
            vwfVar.d = false;
            vwfVar.e = true;
        } else {
            vwf vwfVar2 = (vwf) this.R0.get(ge1VarW);
            if (vwfVar2 == null) {
                throw new IllegalStateException();
            }
            vwfVar2.d = false;
            vwfVar2.e = true;
        }
        S("sendOfferAnswerRequest, participant=" + ge1VarW + ", sdp type=" + sessionDescription.type.canonicalForm());
        try {
            this.J0.i(x87.d(x87.o(ge1VarW, sessionDescription), "transmit-data"));
            if (sessionDescription.type != type2 || (rl1Var = this.C0) == null) {
                return;
            }
            ((gx0) rl1Var).Z0.log("OKRTCCall", "handleTopologyOfferCreated, " + this + ", " + ke1VarZ + ", sdp=" + sessionDescription.type);
        } catch (JSONException e) {
            throw new RuntimeException("sdp " + sessionDescription.type + " " + sessionDescription.description, e);
        }
    }

    @Override // defpackage.yla
    public final void o(zla zlaVar, PeerConnection.IceConnectionState iceConnectionState) {
        Runnable runnable;
        S("onPeerConnectionIceConnectionChange, " + this + ", state=" + iceConnectionState + ", " + zlaVar);
        Z(zlaVar, iceConnectionState);
        rl1 rl1Var = this.C0;
        if (rl1Var != null) {
            ((gx0) rl1Var).A(this, iceConnectionState);
        }
        if (iceConnectionState != PeerConnection.IceConnectionState.CONNECTED || (runnable = this.c) == null) {
            return;
        }
        this.a.removeCallbacks(runnable);
    }

    @Override // defpackage.sl1, defpackage.qx0
    public final void onActiveParticipantUpdated(px0 px0Var) {
        onActiveParticipantsRemoved(new ox0(px0Var.a, Collections.emptyList()));
        Collection collection = px0Var.b;
        onActiveParticipantsAdded(new lx0(collection, collection));
    }

    @Override // defpackage.sl1, defpackage.qx0
    public final void onActiveParticipantsAdded(lx0 lx0Var) {
        StringBuilder sb = new StringBuilder("onCallParticipantsAdded, ");
        sb.append(this);
        sb.append(", ");
        Collection<ke1> collection = lx0Var.a;
        sb.append(collection.size());
        S(sb.toString());
        for (ke1 ke1Var : collection) {
            HashMap map = this.N0;
            if (map.get(ke1Var.a) != null || this.O0.get(ke1Var.a) != null) {
                throw new IllegalStateException("Peer connection is already created for " + ke1Var);
            }
            map.put(ke1Var.a, X());
        }
        a0();
    }

    @Override // defpackage.sl1, defpackage.qx0
    public final void onActiveParticipantsChanged(mx0 mx0Var) {
        StringBuilder sb = new StringBuilder("onCallParticipantsChanged, ");
        Collection<ke1> collection = mx0Var.a;
        sb.append(collection.size());
        S(sb.toString());
        for (ke1 ke1Var : collection) {
            zla zlaVar = (zla) this.O0.get(ke1Var.a);
            if (zlaVar != null) {
                Y(ke1Var);
                this.Q0.g(ke1Var, zlaVar);
            }
        }
    }

    @Override // defpackage.sl1, defpackage.qx0
    public final void onActiveParticipantsDeAnonimized(nx0 nx0Var) {
    }

    @Override // defpackage.sl1, defpackage.qx0
    public final void onActiveParticipantsRemoved(ox0 ox0Var) {
        StringBuilder sb = new StringBuilder("onCallParticipantsRemoved, ");
        sb.append(this);
        sb.append(", ");
        Collection<ke1> collection = ox0Var.a;
        sb.append(collection.size());
        S(sb.toString());
        for (ke1 ke1Var : collection) {
            zla zlaVar = (zla) this.N0.remove(ke1Var.a);
            if (zlaVar == null) {
                zlaVar = (zla) this.O0.remove(ke1Var.a);
            }
            if (zlaVar != null) {
                zlaVar.d1 = null;
                zlaVar.p(true);
            }
            this.P0.remove(ke1Var.a);
            this.R0.remove(ke1Var.a);
            this.S0.remove(ke1Var.a);
            ((HashMap) this.Q0.c).remove(ke1Var);
        }
    }

    @Override // org.webrtc.NetworkMonitor.NetworkObserver
    public final void onConnectionTypeChanged(NetworkChangeDetector.ConnectionType connectionType) {
        S("onConnectionTypeChanged, " + this + ", type=" + connectionType);
        this.a.post(new gh4(this, 0));
    }

    @Override // defpackage.yla
    public final void p(zla zlaVar, long j) {
        ge1 ge1VarW = W(zlaVar, this.N0);
        if (ge1VarW == null) {
            ge1VarW = W(zlaVar, this.O0);
        }
        if (ge1VarW != null) {
            ke1 ke1VarZ = z(ge1VarW);
            rl1 rl1Var = this.C0;
            if (rl1Var == null || ke1VarZ == null) {
                return;
            }
            ((gx0) rl1Var).a2.b.onCallParticipantFingerprint(ke1VarZ, j);
        }
    }

    @Override // defpackage.yla
    public final void r(zla zlaVar) {
        sh5 sh5Var = this.Z;
        if (sh5Var == null || sh5Var.f.b || sh5Var.d.b || sh5Var.e.b) {
            return;
        }
        P(new ql1(sh5Var));
    }

    @Override // defpackage.sl1
    public final void s() {
        S("clearRemoteVideoRenderers");
        d59.e();
        Iterator it = this.O0.values().iterator();
        while (it.hasNext()) {
            ((zla) it.next()).t1.d();
        }
    }

    @Override // defpackage.sl1
    public final void t(ge1 ge1Var, SessionDescription sessionDescription) {
        v("createAnswerFor, " + this + ", participant=" + ge1Var + ", " + sessionDescription.type);
        d59.e();
        SessionDescription.Type type = sessionDescription.type;
        SessionDescription.Type type2 = SessionDescription.Type.OFFER;
        if (type != type2) {
            throw new IllegalArgumentException(type2 + " expected, but " + sessionDescription.type + " specified");
        }
        ke1 ke1VarZ = z(ge1Var);
        if (ke1VarZ == null) {
            throw new IllegalStateException("Participant(" + ge1Var + ") not found");
        }
        HashMap map = this.S0;
        vwf vwfVar = (vwf) map.get(ge1Var);
        xwb xwbVar = this.Y;
        if (vwfVar != null) {
            if (!vwfVar.e) {
                xwbVar.log("DirectCallTopology", this + ": unexpected offer (is concurrent call?) from " + ke1VarZ);
                return;
            }
            xwbVar.log("DirectCallTopology", "Opponent " + ge1Var + " is requesting for renegotiation, let us accept the request, ");
            map.remove(ge1Var);
        }
        HashMap map2 = this.R0;
        vwf vwfVar2 = (vwf) map2.get(ge1Var);
        if (vwfVar2 != null) {
            SessionDescription sessionDescription2 = vwfVar2.b;
            if (TextUtils.equals(sessionDescription2 != null ? sessionDescription2.description : "", sessionDescription.description)) {
                xwbVar.reportException("DirectCallTopology", "answer.scheduled", new Exception("answer.creation.already.scheduled"));
                return;
            }
            if (vwfVar2.d) {
                xwbVar.reportException("DirectCallTopology", "repeated.answer", new Exception("repeated.answer.creation"));
                return;
            }
            V(this + ": re-schedule answer creation for " + ke1VarZ);
            map2.remove(ge1Var);
        }
        map2.put(ge1Var, new vwf(sessionDescription));
        b0();
    }

    @Override // defpackage.sl1
    public final void u(ke1 ke1Var, boolean z) {
        S("createOfferFor, " + this + ", " + ke1Var);
        d59.e();
        if (!this.z0.k(ke1Var)) {
            throw new IllegalStateException("Participant not found");
        }
        HashMap map = this.S0;
        vwf vwfVar = (vwf) map.get(ke1Var.a);
        if (vwfVar == null) {
            map.put(ke1Var.a, new vwf(null));
        } else if (vwfVar.d) {
            this.Y.reportException("DirectCallTopology", "offer.scheduled", new Exception("offer.creation.already.scheduled"));
        } else if (z) {
            V(this + ": re-schedule offer creation for " + ke1Var);
            vwfVar.e = false;
        } else {
            V(this + ": offer already created for " + ke1Var);
        }
        c0();
    }

    @Override // defpackage.sl1
    public final Runnable w() {
        return this.X0;
    }

    @Override // defpackage.sl1
    public final long x() {
        d59.e();
        Iterator it = this.O0.values().iterator();
        if (it.hasNext()) {
            return ((zla) it.next()).Y0;
        }
        return -1L;
    }

    @Override // defpackage.sl1
    public final ane y() {
        return ane.b;
    }
}
