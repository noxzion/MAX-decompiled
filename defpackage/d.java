package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.webrtc.EglBase;
import org.webrtc.MediaStreamTrack;
import org.webrtc.VideoSink;

/* loaded from: classes2.dex */
public final class d implements ll7, bc9 {
    public final boolean A0;
    public final fe1 B0;
    public volatile jl7 D0;
    public volatile VideoSink E0;
    public final zk7 F0;
    public final ufc G0;
    public final eje H0;
    public final rgc I0;
    public final ygd J0;
    public qqe L0;
    public final cc9 X;
    public final Context Y;
    public final String Z;
    public final EglBase.Context a;
    public final ow0 b;
    public final ocd c;
    public final k40 o;
    public final String w0;
    public final String x0;
    public final Integer y0;
    public final xwb z0;
    public final CopyOnWriteArraySet C0 = new CopyOnWriteArraySet();
    public qu1 K0 = null;

    public d(kcd kcdVar) {
        xwb xwbVar = kcdVar.e;
        this.z0 = xwbVar;
        this.c = kcdVar.a;
        this.o = kcdVar.b;
        this.y0 = kcdVar.j;
        this.Y = kcdVar.d;
        this.X = kcdVar.c;
        this.a = kcdVar.l;
        this.A0 = kcdVar.k;
        this.B0 = kcdVar.f;
        this.b = kcdVar.g;
        this.F0 = kcdVar.m;
        this.G0 = kcdVar.o;
        if (TextUtils.isEmpty(kcdVar.i)) {
            this.w0 = "ARDAMSv0";
            this.x0 = "ARDAMSa0";
            this.Z = "ARDAMS";
        } else {
            this.w0 = wn6.l(new StringBuilder(), kcdVar.i, "v0");
            this.x0 = wn6.l(new StringBuilder(), kcdVar.i, "a0");
            this.Z = kcdVar.i;
        }
        xwbVar.log("SlmsSource", "local media stream id = " + this.Z + " local video track id = " + this.w0 + " local audio track id = " + this.x0);
        this.H0 = kcdVar.n;
        this.I0 = kcdVar.p;
        this.J0 = kcdVar.h;
    }

    public final xp0 a() {
        boolean z = this.D0 == null;
        if (z) {
            il7 il7Var = new il7();
            il7Var.o = false;
            il7Var.s = null;
            il7Var.t = false;
            il7Var.a = this.c.d;
            il7Var.c = this.c.a;
            il7Var.b = this.o;
            il7Var.e = this.Z;
            il7Var.f = this.w0;
            il7Var.g = this.x0;
            il7Var.d = this.Y.getApplicationContext();
            il7Var.h = this.z0;
            il7Var.i = this.a;
            il7Var.k = true;
            il7Var.j = this.b;
            il7Var.p = this.A0;
            fe1 fe1Var = this.B0;
            il7Var.l = fe1Var.s;
            zk7 zk7Var = this.F0;
            il7Var.q = zk7Var;
            il7Var.m = this.G0;
            il7Var.s = this.y0;
            de1 de1Var = fe1Var.B;
            il7Var.t = de1Var.a;
            il7Var.o = de1Var.k;
            il7Var.n = this.H0;
            il7Var.r = this.J0;
            if (il7Var.a == null || zk7Var == null || il7Var.b == null || TextUtils.isEmpty(il7Var.e) || TextUtils.isEmpty(il7Var.f) || TextUtils.isEmpty(il7Var.g) || il7Var.h == null || il7Var.j == null || il7Var.i == null || il7Var.m == null || il7Var.n == null || il7Var.r == null) {
                throw new IllegalStateException();
            }
            this.D0 = new jl7(il7Var);
            this.D0.x = this.L0;
            this.D0.c.add(this);
            if (this.K0 != null) {
                this.D0.l(this.K0);
            }
            VideoSink videoSink = this.E0;
            if (videoSink != null) {
                this.D0.k(videoSink);
            }
            this.D0.d(this.X);
            rgc rgcVar = this.I0;
            if (rgcVar != null) {
                jl7 jl7Var = this.D0;
                jl7Var.getClass();
                ((d4b) rgcVar.b).c = new hl7(jl7Var);
            }
        }
        return new xp0(this.D0, z);
    }

    @Override // defpackage.ll7
    public final void b(jl7 jl7Var) {
        this.z0.log("SlmsSource", "onLocalMediaStreamChanged");
        Iterator it = this.C0.iterator();
        while (it.hasNext()) {
            ((ll7) it.next()).b(jl7Var);
        }
    }

    public final int c() {
        jl7 jl7Var = this.D0;
        if (jl7Var == null) {
            return 0;
        }
        at1 at1Var = jl7Var.r;
        if (at1Var != null && at1Var.k) {
            MediaStreamTrack mediaStreamTrack = (MediaStreamTrack) jl7Var.y.X;
            if (mediaStreamTrack != null ? mediaStreamTrack.enabled() : false) {
                return at1Var.i ? 1 : 2;
            }
        }
        pnc pncVar = jl7Var.t;
        if (pncVar == null || !pncVar.d) {
            return 0;
        }
        MediaStreamTrack mediaStreamTrack2 = (MediaStreamTrack) jl7Var.z.X;
        return mediaStreamTrack2 != null ? mediaStreamTrack2.enabled() : false ? 3 : 0;
    }

    @Override // defpackage.bc9
    public final void j(cc9 cc9Var) {
        this.z0.log("SlmsSource", "onMediaSettingsChanged, " + cc9Var);
        this.c.a.execute(new c(this, 1, cc9Var));
    }
}
