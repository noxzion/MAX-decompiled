package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.IceCandidate;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;

/* loaded from: classes2.dex */
public final class iue implements dma, yla {
    public static final Pattern N0 = Pattern.compile("a=ssrc:(\\d+)");
    public final bd4 A0;
    public final izc B0;
    public ema C0;
    public final boolean D0;
    public final xla E0;
    public volatile zla F0;
    public SessionDescription G0;
    public boolean H0;
    public final boolean I0;
    public boolean J0;
    public String K0;
    public final CopyOnWriteArraySet L0;
    public cc9 M0;
    public final axb X;
    public final xwb Y;
    public final mfd Z;
    public final fe1 a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList o;
    public final c2b w0;
    public final ocd x0;
    public final HashSet y0 = new HashSet();
    public final mv4 z0;

    public iue(hzc hzcVar, izc izcVar) {
        fe1 fe1Var = hzcVar.m;
        this.a = fe1Var;
        this.b = hzcVar.j;
        this.c = hzcVar.k;
        this.o = hzcVar.l;
        this.B0 = izcVar;
        axb axbVar = hzcVar.p;
        this.X = axbVar;
        xwb xwbVar = hzcVar.o;
        this.Y = xwbVar;
        this.Z = hzcVar.i;
        this.w0 = hzcVar.r;
        ocd ocdVar = hzcVar.a;
        this.x0 = ocdVar;
        this.A0 = hzcVar.u;
        this.z0 = hzcVar.n;
        this.L0 = new CopyOnWriteArraySet();
        this.D0 = hzcVar.s;
        fe1 fe1Var2 = hzcVar.m;
        this.I0 = fe1Var2.m;
        xla xlaVar = new xla();
        xlaVar.a = ocdVar;
        xlaVar.b = hzcVar.b;
        xlaVar.q = 0;
        xlaVar.c = hzcVar.d;
        xlaVar.e = hzcVar.e;
        xlaVar.f = axbVar;
        xlaVar.g = xwbVar;
        xlaVar.h = true;
        xlaVar.i = true;
        xlaVar.d = fe1Var;
        xlaVar.j = fe1Var.h;
        xlaVar.m = fe1Var.i;
        xlaVar.s = fe1Var.g > 0;
        xlaVar.w = hzcVar.t;
        xlaVar.n = fe1Var2.p;
        xlaVar.o = fe1Var2.q;
        xlaVar.p = fe1Var2.r;
        bd4 bd4Var = hzcVar.u;
        xlaVar.x = new kj(bd4Var, (h2d) bd4Var.o, 2);
        bd4 bd4Var2 = hzcVar.u;
        xlaVar.y = new ni(bd4Var2, (h2d) bd4Var2.o);
        xlaVar.z = 1;
        xlaVar.v = fe1Var.B.g;
        xlaVar.u = false;
        xlaVar.t = zla.A().b;
        xlaVar.A = hzcVar.x;
        xlaVar.k = hzcVar.m.x;
        xlaVar.B = hzcVar.y;
        xlaVar.C = hzcVar.z;
        xlaVar.D = hzcVar.A;
        this.E0 = xlaVar;
        a();
        if (this.F0 != null) {
            this.F0.I(this.C0);
        }
    }

    public final void a() {
        xla xlaVar = this.E0;
        xlaVar.l = this.J0;
        this.F0 = xlaVar.a();
        this.F0.d1 = this;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ehc ehcVar = (ehc) it.next();
            jj7 jj7Var = this.F0.B().n;
            if (ehcVar == null) {
                jj7Var.getClass();
                throw new IllegalArgumentException("Illegal 'listener' value: null");
            }
            ((CopyOnWriteArrayList) jj7Var.b).add(ehcVar);
        }
        Iterator it2 = this.c.iterator();
        while (it2.hasNext()) {
            ihc ihcVar = (ihc) it2.next();
            km4 km4Var = this.F0.T0;
            if (km4Var == null) {
                throw new IllegalStateException("Notifications receiver is not enabled");
            }
            if (ihcVar == null) {
                throw new IllegalArgumentException("Illegal 'listener' value: null");
            }
            ((CopyOnWriteArrayList) km4Var.a).add(ihcVar);
        }
        Iterator it3 = this.o.iterator();
        while (it3.hasNext()) {
            ow0 ow0Var = (ow0) it3.next();
            if (this.F0.c != null) {
                ((CopyOnWriteArrayList) this.F0.c.X).add(ow0Var);
            }
        }
        zla zlaVar = this.F0;
        zlaVar.Z0 = null;
        zlaVar.a1 = false;
        zlaVar.e1 = null;
        zlaVar.f1 = null;
        zlaVar.g1 = null;
        zlaVar.i1 = null;
        zlaVar.i("createPeerConnectionFactoryInternal", new ola(zlaVar, 2));
    }

    @Override // defpackage.yla
    public final void b(zla zlaVar, SessionDescription sessionDescription) {
        if (sessionDescription.type == SessionDescription.Type.OFFER) {
            if (zlaVar.q1) {
                throw new IllegalStateException();
            }
            this.F0.w();
        }
    }

    @Override // defpackage.yla
    public final void c(zla zlaVar) {
        this.Y.log("UnifiedPeerConnection", "onPeerConnectionRenegotiationNeeded, " + zlaVar);
    }

    @Override // defpackage.yla
    public final void d(zla zlaVar) {
        if (this.F0.E()) {
            izc izcVar = this.B0;
            izcVar.getClass();
            izcVar.S("resendDisplayLayouts, " + izcVar);
            sg4 sg4Var = izcVar.O0;
            List list = sg4Var.c;
            izcVar.N0.getClass();
            izcVar.M0.k(oa2.C(list));
            sg4Var.e = true;
            sg4Var.a(sg4Var.c);
            rl1 rl1Var = izcVar.C0;
            if (rl1Var != null) {
                ((gx0) rl1Var).z(izcVar);
            }
        }
        if (this.F0.q1 && this.G0 != null) {
            this.Y.log("UnifiedPeerConnection", "apply postponed remote sdp=" + this.G0.type.canonicalForm() + " to just created " + zlaVar);
            this.F0.J(this.G0);
            this.G0 = null;
        }
        this.F0.s(this.M0);
    }

    @Override // defpackage.yla
    public final void e() {
        this.Y.reportException("PeerConnectionWrapperBase", "server.topology.create.sdp", new Exception("server.topology.create.sdp"));
    }

    @Override // defpackage.yla
    public final void f(String str) {
        this.Y.log("UnifiedPeerConnection", "audio-mix enabled");
        izc izcVar = this.B0;
        izcVar.getClass();
        if (str == null || !str.endsWith("audio-mix") || izcVar.C0 == null) {
            return;
        }
        izcVar.v("audio-mix enabled");
    }

    @Override // defpackage.yla
    public final void g() {
        this.Y.reportException("PeerConnectionWrapperBase", "server.topolog.set.sdp", new Exception("server.topolog.set.sdp"));
    }

    @Override // defpackage.yla
    public final void h(zla zlaVar, String str) {
        ge1 ge1Var;
        izc izcVar = this.B0;
        izcVar.getClass();
        izcVar.S("onPeerConnectionRemoteVideoTrackAdded, " + izcVar + ", client=" + zlaVar + ", track=" + str);
        ge1 ge1VarX0 = x87.x0(str);
        ke1 ke1VarZ = ge1VarX0 != null ? izcVar.z(ge1VarX0) : null;
        if (ke1VarZ == null || (ge1Var = ke1VarZ.a) == null) {
            izcVar.Y.log("ServerCallTopology", "Cant find participant  for " + str + " video track, " + zlaVar);
            return;
        }
        pd4 pd4Var = izcVar.I0;
        if (pd4Var.isEnabled()) {
            Map remoteVideoRenderers = pd4Var.getRemoteVideoRenderers(ge1Var);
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
    }

    public final void j() {
        this.F0.d1 = null;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ehc ehcVar = (ehc) it.next();
            jj7 jj7Var = this.F0.B().n;
            if (ehcVar == null) {
                jj7Var.getClass();
                throw new IllegalArgumentException("Illegal 'listener' value: null");
            }
            ((CopyOnWriteArrayList) jj7Var.b).remove(ehcVar);
        }
        Iterator it2 = this.c.iterator();
        while (it2.hasNext()) {
            ihc ihcVar = (ihc) it2.next();
            km4 km4Var = this.F0.T0;
            if (km4Var == null) {
                throw new IllegalStateException("Notifications receiver is not enabled");
            }
            if (ihcVar == null) {
                throw new IllegalArgumentException("Illegal 'listener' value: null");
            }
            ((CopyOnWriteArrayList) km4Var.a).remove(ihcVar);
        }
        Iterator it3 = this.o.iterator();
        while (it3.hasNext()) {
            ow0 ow0Var = (ow0) it3.next();
            if (this.F0.c != null) {
                ((CopyOnWriteArrayList) this.F0.c.X).remove(ow0Var);
            }
        }
        this.F0.p(false);
    }

    public final void k(qqe qqeVar) {
        koc kocVar = this.F0.b;
        if (kocVar == null || kocVar.f) {
            return;
        }
        kocVar.h = Collections.unmodifiableSet((Set) qqeVar.a);
        Iterator it = kocVar.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!kocVar.h.contains(entry.getKey())) {
                nxf nxfVar = (nxf) entry.getValue();
                if (nxfVar != null) {
                    nxfVar.a();
                }
                it.remove();
            }
        }
    }

    @Override // defpackage.yla
    public final void l(zla zlaVar, PeerConnection.SignalingState signalingState) {
        if (signalingState != PeerConnection.SignalingState.STABLE || this.G0 == null) {
            return;
        }
        this.Y.log("UnifiedPeerConnection", "apply postponed remote sdp=" + this.G0.type.canonicalForm() + " to " + zlaVar);
        this.F0.J(this.G0);
        this.G0 = null;
    }

    @Override // defpackage.yla
    public final void m(zla zlaVar, IceCandidate iceCandidate) {
    }

    @Override // defpackage.yla
    public final void n(zla zlaVar, SessionDescription sessionDescription) {
        SessionDescription.Type type = sessionDescription.type;
        SessionDescription.Type type2 = SessionDescription.Type.ANSWER;
        xwb xwbVar = this.Y;
        if (type != type2) {
            xwbVar.reportException("UnifiedPeerConnection", "server.topology.producer.create.local.sdp", new Exception("answer.expected"));
            return;
        }
        xwbVar.log("UnifiedPeerConnection", "sendRequestAcceptProducer," + this + ", sdp=" + sessionDescription.type.canonicalForm());
        try {
            mfd mfdVar = this.Z;
            HashSet hashSet = this.y0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("description", sessionDescription.description);
            if (!hashSet.isEmpty()) {
                jSONObject.put("ssrcs", new JSONArray((Collection<?>) hashSet));
            }
            mfdVar.i(x87.d(jSONObject, "accept-producer"));
        } catch (JSONException unused) {
            xwbVar.reportException("PeerConnectionWrapperBase", "server.topology.send.accept.producer", new Exception("server.topology.send.accept.producer"));
        }
    }

    @Override // defpackage.yla
    public final void o(zla zlaVar, PeerConnection.IceConnectionState iceConnectionState) {
        this.Y.log("UnifiedPeerConnection", "onPeerConnectionIceConnectionChange, " + zlaVar + " state=" + iceConnectionState);
        izc izcVar = this.B0;
        if (izcVar.I()) {
            if (iceConnectionState == PeerConnection.IceConnectionState.FAILED) {
                if (this.I0) {
                    this.L0.add(this.K0);
                    this.Z.i(x87.d(null, "request-realloc"));
                } else {
                    this.H0 = true;
                }
            }
            rl1 rl1Var = izcVar.C0;
            if (rl1Var != null) {
                ((gx0) rl1Var).A(izcVar, iceConnectionState);
            }
        }
    }

    @Override // defpackage.yla
    public final void r(zla zlaVar) {
        izc izcVar = this.B0;
        sh5 sh5Var = izcVar.Z;
        if (sh5Var == null || sh5Var.f.b || sh5Var.d.b || sh5Var.e.b) {
            return;
        }
        izcVar.P(new ql1(sh5Var));
    }
}
