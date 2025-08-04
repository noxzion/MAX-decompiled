package defpackage;

import java.util.Collections;
import java.util.Map;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class f7f extends ol implements qce, tna {
    public final boolean A0;
    public final String B0;
    public final r7e C0;
    public final long X;
    public final long Y;
    public final long Z;
    public final long o;
    public final String w0;
    public final boolean x0;
    public final boolean y0;
    public final String z0;

    public f7f(long j, long j2, long j3, long j4, long j5, String str, boolean z, boolean z2, String str2, boolean z3) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = j5;
        this.w0 = str;
        this.x0 = z;
        this.y0 = z2;
        this.z0 = str2;
        this.A0 = z3;
        this.B0 = f7f.class.getName();
        this.C0 = new r7e(new q6e(9, this));
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        g7f g7fVar = (g7f) lbeVar;
        if (!this.x0) {
            l().c(new h7f(this.a, this.o, this.Z, this.w0, g7fVar.c));
            return;
        }
        Map map = g7fVar.c;
        nu7 nu7Var = am7.c;
        if (map.size() == 1 && map.containsKey("EXTERNAL")) {
            return;
        }
        tde tdeVar = new tde();
        tdeVar.a = this.Z;
        tdeVar.b = this.w0;
        tdeVar.c = this.o;
        tdeVar.g = am7.m(g7fVar.c);
        tdeVar.h = true;
        tdeVar.n = !this.y0;
        ude udeVar = new ude(tdeVar);
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        ((jc5) plVar.G.getValue()).a(udeVar);
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        vo8 vo8VarQ = p().q(this.Z);
        if (vo8VarQ == null || vo8VarQ.z0 == ls8.DELETED) {
            l().c(new jh0(this.a, uaeVar));
            f();
            return;
        }
        if ("attachment.token.expired".equals(uaeVar.b)) {
            udd.s(this.B0, "videoPlayCmd failed with token expired, retry videoPlayCmd", null);
            if (this.A0) {
                l().c(new jh0(this.a, uaeVar));
            } else {
                i7f i7fVar = (i7f) this.C0.getValue();
                synchronized (i7fVar) {
                    if (i7fVar.b == -1) {
                        i7fVar.a.l().d(i7fVar);
                        pk pkVarJ = i7fVar.a.j();
                        f7f f7fVar = i7fVar.a;
                        i7fVar.b = ((gy9) pkVarJ).E(f7fVar.X, Collections.singletonList(Long.valueOf(f7fVar.Y)));
                    }
                }
            }
        } else if ("video.not.found".equals(uaeVar.b)) {
            udd.s(this.B0, "videoPlayCmd failed, set attach status to ERROR", null);
            p().v(this.Z, this.w0, new are(25));
            l().c(new ove(vo8VarQ.x0, vo8VarQ.b, 0));
        }
        if (iu7.F(uaeVar.b)) {
            return;
        }
        f();
    }

    @Override // defpackage.tna
    public final int e() {
        long j = this.Z;
        if (j <= 0) {
            return 1;
        }
        vo8 vo8VarQ = p().q(j);
        if (vo8VarQ != null) {
            return vo8VarQ.z0 == ls8.DELETED ? 3 : 1;
        }
        return 3;
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.VideoPlay videoPlay = new Tasks.VideoPlay();
        videoPlay.requestId = this.a;
        videoPlay.videoId = this.o;
        videoPlay.chatServerId = this.X;
        videoPlay.messageServerId = this.Y;
        videoPlay.messageId = this.Z;
        String str = this.w0;
        if (str != null) {
            videoPlay.attachLocalId = str;
        }
        videoPlay.startDownload = this.x0;
        videoPlay.saveToGallery = this.y0;
        videoPlay.token = this.z0;
        return gr8.toByteArray(videoPlay);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.A0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        return new bm9(this.z0, this.o, this.X, this.Y);
    }
}
