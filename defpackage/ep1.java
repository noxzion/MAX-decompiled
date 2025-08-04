package defpackage;

import android.app.Application;
import android.content.Intent;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.calls.impl.model.CallCreateException;
import one.me.calls.impl.service.CallServiceImpl;
import org.apache.http.HttpStatus;
import org.apache.http.util.VersionInfo;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.feature.ConversationFeatureManager;
import ru.ok.android.externcalls.sdk.media.mute.MediaMuteManager;
import ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager;

/* loaded from: classes.dex */
public final class ep1 implements so1 {
    public static final /* synthetic */ k77[] K;
    public final t97 A;
    public final t97 B;
    public final t97 C;
    public qod D;
    public final e3 E;
    public boolean F;
    public final LinkedHashSet G;
    public final grd H;
    public final grd I;
    public final wo1 J;
    public final ro1 a;
    public final l21 b;
    public final kp1 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final t97 k;
    public final t97 l;
    public final t97 m;
    public final t97 n;
    public final t97 o;
    public final t97 p;
    public final t97 q;
    public final t97 r;
    public final t97 s;
    public final t97 t;
    public final t97 u;
    public final t97 v;
    public final t97 w;
    public final t97 x;
    public final t97 y;
    public final t97 z;

    static {
        hc9 hc9Var = new hc9(ep1.class, "cameraTrackerJob", "getCameraTrackerJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        K = new k77[]{hc9Var};
    }

    public ep1(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9, t97 t97Var10, t97 t97Var11, t97 t97Var12, t97 t97Var13, t97 t97Var14, t97 t97Var15, t97 t97Var16, t97 t97Var17, t97 t97Var18, t97 t97Var19, t97 t97Var20, t97 t97Var21, t97 t97Var22, t97 t97Var23, t97 t97Var24, t97 t97Var25, ro1 ro1Var, l21 l21Var, kp1 kp1Var, t97 t97Var26, t97 t97Var27) {
        this.a = ro1Var;
        this.b = l21Var;
        this.c = kp1Var;
        this.d = t97Var;
        this.e = t97Var3;
        this.f = t97Var4;
        this.g = t97Var5;
        this.h = t97Var6;
        this.i = t97Var8;
        this.j = t97Var10;
        this.k = t97Var12;
        this.l = t97Var7;
        this.m = t97Var9;
        this.n = t97Var11;
        this.o = t97Var15;
        this.p = t97Var13;
        this.q = t97Var16;
        this.r = t97Var17;
        this.s = t97Var2;
        this.t = t97Var19;
        this.u = t97Var22;
        this.v = t97Var20;
        this.w = t97Var21;
        this.x = t97Var23;
        this.y = t97Var24;
        this.z = t97Var26;
        this.A = t97Var27;
        this.B = t97Var14;
        this.C = t97Var25;
        e3 e3VarT = hwf.t();
        this.E = e3VarT;
        this.G = new LinkedHashSet();
        grd grdVarA = hrd.a(zw3.k);
        this.H = grdVarA;
        this.I = grdVarA;
        this.J = new wo1(this, t97Var7, t97Var6, t97Var2, t97Var);
        ((q0a) t97Var18.getValue()).getClass();
        e3VarT.o1(this, K[0], xs7.E(ro1Var, ((n3a) ((pae) t97Var17.getValue())).b(), null, new vo1(this, null), 2));
        ez3.N(new ck5(new zi1(new zi1(((oka) t()).A0, 4), 3), new dp1(this, null), 5), ro1Var);
    }

    public static final void a(ep1 ep1Var, Throwable th) {
        grd grdVar;
        Object value;
        zw3 zw3VarJ;
        int i;
        String message;
        Throwable callCreateException = th;
        ep1Var.getClass();
        udd.u("CallEngineTag", callCreateException, "can't start call", new Object[0]);
        do {
            grdVar = ep1Var.H;
            value = grdVar.getValue();
            zw3VarJ = ep1Var.j();
            String str = null;
            if (callCreateException instanceof ApiInvocationException) {
                if (ep1Var.j().a != null && (!(r5 instanceof vk1))) {
                    iq1 iq1VarM = ep1Var.m();
                    String str2 = ep1Var.k().c;
                    int i2 = ((ApiInvocationException) callCreateException).a;
                    iq1VarM.getClass();
                    iq1.c(iq1VarM, "GROUP_CALL_JOIN_FAILED", str2, null, null, null, String.valueOf(i2), true, 28);
                }
                String message2 = ((ApiInvocationException) callCreateException).getMessage();
                i = message2 == null ? 0 : (h0e.R(message2, "privacy.violation", false) || h0e.R(message2, "call.blocked", false)) ? 3 : 4;
                vp1 vp1VarS = ep1Var.s();
                if (i != 0) {
                    switch (i) {
                        case 1:
                            str = VersionInfo.UNAVAILABLE;
                            break;
                        case 2:
                            str = "BUSY";
                            break;
                        case 3:
                            str = "PRIVACY";
                            break;
                        case 4:
                            str = "FAILED";
                            break;
                        case 5:
                            str = "CONNECTION_ERROR";
                            break;
                        case 6:
                            str = "REMOVE_FROM_CALL";
                            break;
                        case 7:
                            str = "REMOVE_FROM_WAITING_ROOM";
                            break;
                        default:
                            throw null;
                    }
                }
                vp1VarS.a(str);
            } else {
                if ((callCreateException instanceof IllegalStateException) && (message = th.getMessage()) != null && h0e.R(message, "endpoint is null", false)) {
                    ep1Var.s().a(null);
                }
                i = 0;
            }
        } while (!grdVar.b(value, zw3.a(zw3VarJ, null, 0L, null, null, false, false, false, null, new u55(i != 0 ? i : 4), 511)));
        ep1Var.z();
        if (callCreateException instanceof IOException) {
            callCreateException = new CallCreateException(rf0.h("Can't create a call due to error: ", th.getMessage()), callCreateException);
        }
        ((pv3) ep1Var.t.getValue()).a("ONEME-6833", callCreateException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r9v16, types: [hw4] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(defpackage.ep1 r30, ru.ok.android.externcalls.sdk.events.end.ConversationEndReason r31) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep1.b(ep1, ru.ok.android.externcalls.sdk.events.end.ConversationEndReason):void");
    }

    public static final void c(ep1 ep1Var) {
        Object value;
        zw3 zw3VarJ;
        grd grdVar = ep1Var.H;
        do {
            value = grdVar.getValue();
            zw3VarJ = ep1Var.j();
            if (!zw3VarJ.f) {
                ep1Var.B(true);
            }
            Conversation conversationA = ep1Var.n().a();
            Collection participants = conversationA != null ? conversationA.getParticipants() : null;
            if (participants == null) {
                participants = hw4.a;
            }
            boolean z = zw3VarJ.h;
            boolean z2 = (z || participants.size() <= 2) ? z : true;
            boolean z3 = zw3VarJ.e;
            boolean z4 = (z3 || !ep1Var.x(participants)) ? z3 : true;
            if (z4 != z3 || z2 != z) {
                zw3VarJ = zw3.a(zw3VarJ, null, 0L, null, null, z4, false, z2, null, null, 879);
            }
        } while (!grdVar.b(value, zw3VarJ));
    }

    public final void A(gpd gpdVar) {
        k21 k21VarD;
        fpd fpdVar = gpdVar.a;
        if (!f(fpdVar)) {
            udd.q("CallEngineTag", "outgoing call can't start because call already started.");
            return;
        }
        i(null);
        l7c l7cVar = new l7c();
        to1 to1Var = new to1(gpdVar, l7cVar, this, 0);
        f fVar = new f(1, this, ep1.class, "handleCallCreateError", "handleCallCreateError(Ljava/lang/Throwable;)V", 0, 5);
        l21 l21Var = this.b;
        l21Var.getClass();
        if (fpdVar instanceof dpd) {
            k21VarD = l21Var.a(((dpd) fpdVar).a, gpdVar, to1Var, fVar);
        } else if (fpdVar instanceof bpd) {
            k21VarD = l21Var.b(((bpd) fpdVar).a, gpdVar, to1Var, fVar);
        } else if (fpdVar instanceof cpd) {
            cpd cpdVar = (cpd) fpdVar;
            k21VarD = l21Var.d(cpdVar.a, cpdVar.b, gpdVar, to1Var, fVar);
        } else {
            if (!(fpdVar instanceof epd)) {
                throw new NoWhenBranchMatchedException();
            }
            ete eteVar = ((epd) fpdVar).a;
            if (eteVar instanceof vk1) {
                k21VarD = l21Var.a((vk1) eteVar, gpdVar, to1Var, fVar);
            } else if (eteVar instanceof tk1) {
                k21VarD = l21Var.b((tk1) eteVar, gpdVar, to1Var, fVar);
            } else {
                if (!(eteVar instanceof uk1)) {
                    throw new NoWhenBranchMatchedException();
                }
                uk1 uk1Var = (uk1) eteVar;
                k21VarD = l21Var.d(uk1Var.c, uk1Var.d, gpdVar, to1Var, fVar);
            }
        }
        h(k21VarD);
        l7cVar.a = k21VarD;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B(boolean r19) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep1.B(boolean):void");
    }

    public final void d(vj1 vj1Var) {
        this.G.add(vj1Var);
    }

    public final void e() {
        udd.q("CallEngineTag", "call answer");
        String str = k().c;
        ete eteVar = k().a;
        int i = 1;
        if (eteVar != null && eteVar.P()) {
            i = 2;
        }
        iq1 iq1VarM = m();
        iq1VarM.getClass();
        iq1.c(iq1VarM, "INCOMING_CALL_RECEIVED", str, "ANSWERED", Integer.valueOf(i), null, null, false, 80);
        Conversation conversationO = o();
        if (conversationO == null || !conversationO.isPrepared()) {
            return;
        }
        conversationO.init();
        conversationO.connect();
    }

    public final boolean f(fpd fpdVar) {
        ete eteVar = j().a;
        if (eteVar == null) {
            return true;
        }
        return (((fpdVar instanceof bpd) && (eteVar instanceof tk1) && ((bpd) fpdVar).a.c == ((tk1) eteVar).c) || ((fpdVar instanceof dpd) && (eteVar instanceof vk1) && ((dpd) fpdVar).a.c == ((vk1) eteVar).c) || ((fpdVar instanceof cpd) && (eteVar instanceof uk1) && hhd.f(at7.V(((cpd) fpdVar).a), at7.V(((uk1) eteVar).c)))) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(defpackage.k21 r33) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep1.g(k21):void");
    }

    public final void h(k21 k21Var) {
        grd grdVar;
        Object value;
        Conversation conversation;
        String conversationId;
        x55 x55Var;
        String joinLink;
        ete eteVar;
        boolean z;
        boolean z2;
        do {
            grdVar = this.H;
            value = grdVar.getValue();
            conversation = k21Var.a;
            conversationId = conversation.getConversationId();
            x55Var = x55.b;
            joinLink = conversation.getJoinLink();
            eteVar = k21Var.b;
            z = eteVar instanceof vk1;
            z2 = !z;
        } while (!grdVar.b(value, new zw3(k21Var.b, conversationId, joinLink, k21Var.d, z2, x55Var, 306)));
        n().a.getAndSet(conversation);
        s().d(this.J);
        s().d((qka) this.m.getValue());
        vp1 vp1VarS = s();
        t97 t97Var = this.C;
        vp1VarS.d((vx0) t97Var.getValue());
        this.D = xs7.E(this.a, null, null, new yo1(this, null), 3);
        if (!k21Var.d && !z2) {
            fdc fdcVarU = u();
            fdcVarU.getClass();
            fdcVarU.c = edc.BEEP;
            cg1 cg1VarA = fdcVarU.a();
            cg1VarA.a(cg1VarA.b.c, true);
        }
        if (eteVar instanceof tk1) {
            n11 n11VarL = l();
            long j = ((tk1) eteVar).c;
            x11 x11Var = (x11) n11VarL;
            x11Var.n.o1(x11Var, x11.p[1], x11Var.a(((aw2) ((bv2) x11Var.b.getValue())).n(j), j));
        } else if (z) {
            x11 x11Var2 = (x11) l();
            xs7.E(x11Var2.a, ((n3a) ((pae) x11Var2.f.getValue())).a(), null, new w11(((vk1) eteVar).c, x11Var2, null), 2);
        } else {
            if (!(eteVar instanceof uk1)) {
                throw new NoWhenBranchMatchedException();
            }
            uk1 uk1Var = (uk1) eteVar;
            x11 x11Var3 = (x11) l();
            x11Var3.o = Long.valueOf(((gy9) ((pk) x11Var3.c.getValue())).B(at7.W(uk1Var.c), uk1Var.d));
        }
        oka okaVar = (oka) t();
        Conversation conversationA = ((bt3) okaVar.o.getValue()).a();
        ParticipantStatesManager participantStatesManager = conversationA != null ? conversationA.getParticipantStatesManager() : null;
        if (participantStatesManager != null) {
            participantStatesManager.addHandListener((ParticipantStatesManager.Listener) okaVar.Z.getValue());
        }
        ika ikaVar = new ika(okaVar, null);
        ro1 ro1Var = okaVar.a;
        xs7.E(ro1Var, null, null, ikaVar, 3);
        okaVar.y0 = ez3.N(new ck5(((nnc) okaVar.Y.getValue()).b, new jka(okaVar, null), 5), ro1Var);
        u09 u09Var = new u09(new u09(((rj3) okaVar.X.getValue()).a(), 10), 9);
        int i = zp4.o;
        eq4 eq4Var = eq4.MILLISECONDS;
        okaVar.z0 = ez3.N(new ck5(new gka(vx3.h(u09Var, mt0.P(HttpStatus.SC_MULTIPLE_CHOICES, eq4Var), new vg0(19)), okaVar, 0), new kka(okaVar, null), 5), ro1Var);
        py0 py0Var = (py0) ((vx0) t97Var.getValue());
        int i2 = 5;
        py0Var.y0 = ez3.N(new ck5(new bc(vx3.h(new uv(new uv(((rj3) py0Var.o.getValue()).a(), 8), 7), mt0.P(HttpStatus.SC_MULTIPLE_CHOICES, eq4Var), new vg0(2)), i2, py0Var), new jy0(py0Var, null), i2), py0Var.a);
        AtomicBoolean atomicBoolean = py0Var.x0;
        ParticipantStatesManager participantStatesManagerF = py0Var.f();
        atomicBoolean.set(participantStatesManagerF != null ? participantStatesManagerF.isOwnHandRaised() : false);
        ParticipantStatesManager participantStatesManagerF2 = py0Var.f();
        if (participantStatesManagerF2 != null) {
            participantStatesManagerF2.addHandListener((ParticipantStatesManager.Listener) py0Var.X.getValue());
        }
        MediaMuteManager mediaMuteManagerE = py0Var.e();
        if (mediaMuteManagerE != null) {
            mediaMuteManagerE.addListener((ky0) py0Var.A0.getValue());
        }
        ConversationFeatureManager conversationFeatureManagerG = py0Var.g();
        if (conversationFeatureManagerG != null) {
            conversationFeatureManagerG.addFeatureListener(e51.b, (ly0) py0Var.B0.getValue());
        }
        Conversation conversationO = o();
        if (conversationO != null) {
            ((rz0) ((qz0) this.h.getValue())).a(conversationO.isCaller() ? CallsAudioManager.State.DIALING : CallsAudioManager.State.RINGING);
            udd.q("CallEngineTag", this + " conversation is ready " + conversationO.getConversationId());
        }
    }

    public final void i(df1 df1Var) {
        Object value;
        long jLongValue;
        Long lValueOf;
        String str;
        int i = 1;
        udd.q("CallEngineTag", this + " doBeforeCreateConversation push=" + df1Var);
        x11 x11Var = (x11) l();
        Continuation continuation = null;
        if (df1Var != null) {
            grd grdVar = x11Var.j;
            do {
                value = grdVar.getValue();
                jLongValue = df1Var.b;
                lValueOf = Long.valueOf(jLongValue);
                String str2 = df1Var.d;
                if (str2 == null) {
                    str2 = "";
                }
                str = str2;
                long j = df1Var.a;
                Long lValueOf2 = Long.valueOf(j);
                if (j == 0) {
                    lValueOf2 = null;
                }
                if (lValueOf2 != null) {
                    jLongValue = lValueOf2.longValue();
                }
            } while (!grdVar.b(value, new k11(lValueOf, str, df1Var.e, Long.valueOf(jLongValue), (CharSequence) null, 48)));
        }
        x11Var.m.o1(x11Var, x11.p[0], xs7.E(x11Var.a, null, ru3.b, new mk5(new bc(ez3.J(new ck5(new uv(new s0c(((jp1) x11Var.d.getValue()).a), 14), new t11(x11Var, null), 5), (ju3) x11Var.l.getValue()), 17, new r11(x11Var, continuation, i)), null), 1));
        dj1 dj1Var = (dj1) this.s.getValue();
        Application application = (Application) this.d.getValue();
        dj1Var.getClass();
        Intent intent = new Intent(application, (Class<?>) CallServiceImpl.class);
        cj1 cj1Var = cj1.a;
        dj1.b(application, intent.putExtra("ACTION", 0));
        rz0 rz0Var = (rz0) ((qz0) this.h.getValue());
        CallsAudioManager callsAudioManager = (CallsAudioManager) rz0Var.c.updateAndGet(new zx0(3, rz0Var));
        udd.q("CallAudioController", "CallAudioController prepared: " + (callsAudioManager != null ? callsAudioManager.hashCode() : 0));
    }

    public final zw3 j() {
        return (zw3) this.H.getValue();
    }

    public final zw3 k() {
        return (zw3) this.I.getValue();
    }

    public final n11 l() {
        return (n11) this.j.getValue();
    }

    public final iq1 m() {
        return (iq1) this.x.getValue();
    }

    public final bt3 n() {
        return (bt3) this.f.getValue();
    }

    public final Conversation o() {
        return n().a();
    }

    public final boolean p() {
        b65 b65Var = k().j;
        return !((b65Var instanceof v55) || (b65Var instanceof u55) || (b65Var instanceof w55));
    }

    public final boolean q() {
        Conversation conversationA = n().a();
        boolean z = conversationA != null && conversationA.isAnswered();
        Conversation conversationA2 = n().a();
        boolean z2 = conversationA2 != null && conversationA2.isCaller();
        b65 b65Var = k().j;
        if ((b65Var instanceof v55) || (b65Var instanceof u55) || (b65Var instanceof w55)) {
            return false;
        }
        return z || z2 || k().h;
    }

    public final boolean r() {
        Conversation conversationA = n().a();
        boolean z = (conversationA == null || conversationA.isAnswered()) ? false : true;
        Conversation conversationA2 = n().a();
        boolean z2 = (conversationA2 == null || conversationA2.isCaller()) ? false : true;
        b65 b65Var = k().j;
        return ((b65Var instanceof v55) || (b65Var instanceof u55) || (b65Var instanceof w55) || !z || !z2 || k().h) ? false : true;
    }

    public final vp1 s() {
        return (vp1) this.e.getValue();
    }

    public final aka t() {
        return (aka) this.k.getValue();
    }

    public final fdc u() {
        return (fdc) this.l.getValue();
    }

    public final void v() {
        w(j().j instanceof a65 ? fe6.o : null);
    }

    public final void w(fe6 fe6Var) {
        udd.q("CallEngineTag", "hangup " + fe6Var);
        Conversation conversationO = o();
        if (conversationO != null) {
            if (fe6Var == null) {
                fe6Var = null;
            }
            conversationO.hangup(new ee6(fe6Var));
            z();
        }
    }

    public final boolean x(Collection collection) {
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!hhd.f(((ConversationParticipant) it.next()).getExternalId(), xja.d(((oka) t()).c().a.getId()))) {
                return true;
            }
        }
        return false;
    }

    public final boolean y() {
        boolean z = k().h;
        boolean z2 = ((bka) ((oka) t()).A0.a.getValue()).h;
        boolean zIsScreenCaptureEnabled = ((bka) ((oka) t()).A0.a.getValue()).a.a.isScreenCaptureEnabled();
        if (z) {
            if (zIsScreenCaptureEnabled) {
                return false;
            }
        } else if (!z2 || zIsScreenCaptureEnabled) {
            return false;
        }
        return true;
    }

    public final void z() {
        grd grdVar;
        Object value;
        grd grdVar2;
        Object value2;
        Object value3;
        grd grdVar3;
        Object value4;
        grd grdVar4;
        Object value5;
        zw3 zw3Var;
        u55 u55Var;
        udd.q("CallEngineTag", "release call data");
        k11 k11Var = (k11) ((x11) l()).k.getValue();
        dj1 dj1Var = (dj1) this.s.getValue();
        Application application = (Application) this.d.getValue();
        dj1Var.getClass();
        Intent intent = new Intent(application, (Class<?>) CallServiceImpl.class);
        cj1 cj1Var = cj1.a;
        intent.putExtra("ACTION", 1);
        dj1.b(application, intent);
        s().c(this.J);
        vp1 vp1VarS = s();
        t97 t97Var = this.m;
        vp1VarS.c((qka) t97Var.getValue());
        vp1 vp1VarS2 = s();
        t97 t97Var2 = this.C;
        vp1VarS2.c((vx0) t97Var2.getValue());
        qod qodVar = this.D;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        this.D = null;
        k77[] k77VarArr = K;
        k77 k77Var = k77VarArr[0];
        e3 e3Var = this.E;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[0], null);
        u().c();
        wi4 wi4Var = (wi4) this.i.getValue();
        qod qodVar2 = wi4Var.d;
        if (qodVar2 != null) {
            qodVar2.cancel((CancellationException) null);
        }
        wi4Var.d = null;
        ((rka) ((qka) t97Var.getValue())).clear();
        ((cq1) this.n.getValue()).a();
        rz0 rz0Var = (rz0) ((qz0) this.h.getValue());
        rz0Var.getClass();
        rz0Var.a(CallsAudioManager.State.IDLE);
        CallsAudioManager callsAudioManager = (CallsAudioManager) rz0Var.c.getAndSet(null);
        udd.q("CallAudioController", "CallAudioController released: " + (callsAudioManager != null ? Integer.valueOf(callsAudioManager.hashCode()) : null));
        dq4 dq4Var = (dq4) this.g.getValue();
        do {
            grdVar = dq4Var.d;
            value = grdVar.getValue();
        } while (!grdVar.b(value, null));
        qod qodVar3 = dq4Var.b;
        if (qodVar3 != null) {
            qodVar3.cancel((CancellationException) null);
        }
        dq4Var.b = null;
        x11 x11Var = (x11) l();
        x11Var.o = null;
        k77[] k77VarArr2 = x11.p;
        k77 k77Var2 = k77VarArr2[0];
        e3 e3Var2 = x11Var.m;
        g37 g37Var2 = (g37) e3Var2.T0(x11Var, k77Var2);
        if (g37Var2 != null) {
            g37Var2.cancel(null);
        }
        e3Var2.o1(x11Var, k77VarArr2[0], null);
        k77 k77Var3 = k77VarArr2[1];
        e3 e3Var3 = x11Var.n;
        g37 g37Var3 = (g37) e3Var3.T0(x11Var, k77Var3);
        if (g37Var3 != null) {
            g37Var3.cancel(null);
        }
        e3Var3.o1(x11Var, k77VarArr2[1], null);
        do {
            grdVar2 = x11Var.j;
            value2 = grdVar2.getValue();
        } while (!grdVar2.b(value2, k11.g));
        grd grdVar5 = ((nnc) this.B.getValue()).b;
        do {
            value3 = grdVar5.getValue();
            ((Boolean) value3).getClass();
        } while (!grdVar5.b(value3, Boolean.FALSE));
        py0 py0Var = (py0) ((vx0) t97Var2.getValue());
        g37 g37Var4 = (g37) py0Var.z0.T0(py0Var, py0.G0[0]);
        if (g37Var4 != null) {
            g37Var4.cancel(null);
        }
        qod qodVar4 = py0Var.y0;
        if (qodVar4 != null) {
            qodVar4.cancel((CancellationException) null);
        }
        py0Var.y0 = null;
        py0Var.x0.set(false);
        ParticipantStatesManager participantStatesManagerF = py0Var.f();
        if (participantStatesManagerF != null) {
            participantStatesManagerF.removeHandListener((ParticipantStatesManager.Listener) py0Var.X.getValue());
        }
        MediaMuteManager mediaMuteManagerE = py0Var.e();
        if (mediaMuteManagerE != null) {
            mediaMuteManagerE.removeListener((ky0) py0Var.A0.getValue());
        }
        ConversationFeatureManager conversationFeatureManagerG = py0Var.g();
        if (conversationFeatureManagerG != null) {
            conversationFeatureManagerG.removeFeatureListener(e51.b, (ly0) py0Var.B0.getValue());
        }
        py0Var.Y.set(new bs(0));
        do {
            grdVar3 = py0Var.Z;
            value4 = grdVar3.getValue();
        } while (!grdVar3.b(value4, iw4.a));
        Conversation conversationA = n().a();
        t97 t97Var3 = this.p;
        if (conversationA != null) {
            conversationA.getMediaConnectionManager().removeListener(s());
            conversationA.getRecordManager().removeRecordListener((boc) t97Var3.getValue());
            try {
                conversationA.release();
            } catch (Throwable th) {
                udd.s("CallEngineTag", th.getMessage(), th);
            }
        }
        ((doc) ((boc) t97Var3.getValue())).c(foc.o);
        n().a.set(null);
        do {
            grdVar4 = this.H;
            value5 = grdVar4.getValue();
            zw3Var = (zw3) value5;
            b65 b65Var = zw3Var.j;
            u55Var = b65Var instanceof u55 ? (u55) b65Var : null;
        } while (!grdVar4.b(value5, zw3.a(zw3.k, null, 0L, null, null, false, false, false, new o3b(zw3Var.c, (zw3Var.h || ((u55Var != null ? u55Var.b : 0) == 3)) ? null : zw3Var.a, zw3Var.j, k11Var), null, 767)));
    }
}
