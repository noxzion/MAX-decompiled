package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;

/* loaded from: classes.dex */
public final class u01 extends taf {
    public final s01 A0;
    public final t97 X;
    public final t97 Y;
    public final bc Z;
    public final jrf b;
    public final aj1 c;
    public final t97 o;
    public final bc w0;
    public final grd x0;
    public final t0c y0;
    public final uv z0;

    public u01(jrf jrfVar, aj1 aj1Var) {
        r7e r7eVarD = z11.a.getAccessor().d(qna.class);
        bh1 bh1Var = bh1.a;
        r7e r7eVarD2 = bh1Var.getAccessor().d(po1.class);
        r7e r7eVarD3 = bh1Var.getAccessor().d(iq1.class);
        r7e r7eVarD4 = bh1Var.getAccessor().d(jb5.class);
        this.b = jrfVar;
        this.c = aj1Var;
        this.o = r7eVarD2;
        this.X = r7eVarD;
        this.Y = r7eVarD3;
        pj5 pj5VarZ = ez3.z(new v11(aj1Var.L0, aj1Var.M0, new j01(3, null, 0), 4));
        this.Z = ez3.s((dcd) ((po1) r7eVarD2.getValue()).t.getValue(), pj5VarZ, ((py0) ((po1) r7eVarD2.getValue()).l).F0, new k01(4, null));
        this.w0 = ez3.r(new uv(((po1) r7eVarD2.getValue()).e(), 9), pj5VarZ, new uv(((po1) r7eVarD2.getValue()).o, 10), new uv(((po1) r7eVarD2.getValue()).b(), 11), new l01(r7eVarD4, null));
        hy7 hy7Var = hy7.X;
        grd grdVarA = hrd.a(new wp0(hy7Var, hy7Var, hy7Var, new j31(CallsAudioDeviceInfo.INSTANCE.getNONE())));
        this.x0 = grdVarA;
        this.y0 = new t0c(grdVarA);
        t0c t0cVar = aj1Var.G0;
        this.z0 = new uv(t0cVar, 12);
        this.A0 = new s01(new djc(new lk5(TimeUnit.MILLISECONDS, null)), r7eVarD2, 0);
        ez3.N(ez3.s((zqd) ((po1) r7eVarD2.getValue()).q.getValue(), t0cVar, new uv(((po1) r7eVarD2.getValue()).e(), 13), new i01(this, r7eVarD4, null)), this.a);
    }

    public final ArrayList q() {
        List<CallsAudioDeviceInfo> availableAudioDevices;
        CallsAudioManager callsAudioManager = (CallsAudioManager) ((rz0) r().b).c.get();
        Iterable iterableW0 = (callsAudioManager == null || (availableAudioDevices = callsAudioManager.getAvailableAudioDevices()) == null) ? qw4.a : o23.w0(availableAudioDevices);
        ArrayList arrayList = new ArrayList(q23.H(iterableW0, 10));
        Iterator it = iterableW0.iterator();
        while (it.hasNext()) {
            arrayList.add(au7.b((CallsAudioDeviceInfo) it.next(), this.c.u()));
        }
        return arrayList;
    }

    public final po1 r() {
        return (po1) this.o.getValue();
    }

    public final void s(hy7 hy7Var) {
        if (hy7Var == hy7.c) {
            if (((ea) ((py0) r().l).F0.getValue()).c) {
                return;
            }
            taf.o(this.c.Q0, wh1.b);
            return;
        }
        t97 t97Var = this.X;
        qna qnaVar = (qna) t97Var.getValue();
        String[] strArr = qna.h;
        if (!qnaVar.b(strArr)) {
            qna qnaVar2 = (qna) t97Var.getValue();
            int i = r1a.E;
            qnaVar2.getClass();
            int i2 = iub.permissions_audio_title;
            int i3 = baa.g;
            jrf jrfVar = this.b;
            if (qna.i(jrfVar, strArr)) {
                jrfVar.c(strArr, 160, i2, i, i3);
                return;
            } else {
                qnaVar2.f(jrfVar, strArr, 160);
                return;
            }
        }
        iq1 iq1Var = (iq1) this.Y.getValue();
        String str = r().c().c;
        hy7 hy7Var2 = hy7.b;
        int i4 = hy7Var == hy7Var2 ? 1 : 0;
        boolean z = r().c().h;
        iq1Var.getClass();
        iq1.c(iq1Var, "AUDIO_ENABLED", str, null, Integer.valueOf(i4), null, null, z, 52);
        po1 po1VarR = r();
        boolean z2 = hy7Var == hy7Var2;
        MicrophoneManager microphoneManagerC = ((rz0) po1VarR.b).c();
        if (microphoneManagerC != null) {
            microphoneManagerC.setMicEnabled(z2);
        }
        if (z2) {
            ((lc9) po1VarR.r.getValue()).g(Boolean.FALSE);
        }
    }

    public final boolean t() {
        Object next;
        List<CallsAudioDeviceInfo> availableAudioDevices;
        po1 po1VarR = r();
        rz0 rz0Var = (rz0) po1VarR.b;
        CallsAudioManager callsAudioManager = (CallsAudioManager) rz0Var.c.get();
        Set setW0 = (callsAudioManager == null || (availableAudioDevices = callsAudioManager.getAvailableAudioDevices()) == null) ? qw4.a : o23.w0(availableAudioDevices);
        if (setW0.isEmpty()) {
            return false;
        }
        if (setW0.size() >= 3) {
            return true;
        }
        CallsAudioDeviceInfo callsAudioDeviceInfoB = rz0Var.b();
        Iterator it = setW0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((CallsAudioDeviceInfo) next).getDeviceType() != callsAudioDeviceInfoB.getDeviceType()) {
                break;
            }
        }
        CallsAudioDeviceInfo callsAudioDeviceInfo = (CallsAudioDeviceInfo) next;
        if (callsAudioDeviceInfo != null) {
            callsAudioDeviceInfoB = callsAudioDeviceInfo;
        }
        po1VarR.j(callsAudioDeviceInfoB);
        return false;
    }

    public final void u(hy7 hy7Var) {
        if (hy7Var == hy7.c) {
            if (((ea) ((py0) r().l).F0.getValue()).b) {
                return;
            }
            taf.o(this.c.Q0, wh1.c);
            return;
        }
        t97 t97Var = this.X;
        boolean zB = ((qna) t97Var.getValue()).b(qna.l);
        t97 t97Var2 = this.Y;
        if (!zB) {
            iq1 iq1Var = (iq1) t97Var2.getValue();
            String str = r().c().c;
            boolean z = r().c().h;
            iq1Var.getClass();
            iq1.c(iq1Var, "REQUEST_PERMISSION_CAM", str, "DURING_CALL", null, null, null, z, 56);
            ((qna) t97Var.getValue()).h(this.b);
            return;
        }
        if (r().h.c()) {
            return;
        }
        iq1 iq1Var2 = (iq1) t97Var2.getValue();
        String str2 = r().c().c;
        hy7 hy7Var2 = hy7.b;
        int i = hy7Var == hy7Var2 ? 1 : 0;
        boolean z2 = r().c().h;
        iq1Var2.getClass();
        iq1.c(iq1Var2, "VIDEO_ENABLED", str2, null, Integer.valueOf(i), null, null, z2, 52);
        r().g(hy7Var == hy7Var2);
    }
}
