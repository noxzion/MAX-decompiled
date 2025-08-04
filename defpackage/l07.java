package defpackage;

import java.io.File;
import java.util.Collections;
import java.util.List;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class l07 extends sm3 implements tna {
    public static final /* synthetic */ int x0 = 0;
    public final String Z;
    public final ude w0;

    public l07(long j, String str, long j2, long j3, ude udeVar) {
        super(1, j, j2, Collections.singletonList(Long.valueOf(j3)));
        this.Z = str;
        this.w0 = udeVar;
    }

    @Override // defpackage.sm3, defpackage.qce
    public final void d(uae uaeVar) {
        super.d(uaeVar);
        if (iu7.F(uaeVar.b)) {
            return;
        }
        udd.s("l07", "Can't update msg", null);
        f();
    }

    @Override // defpackage.tna
    public final int e() {
        to8 to8VarP = p();
        ude udeVar = this.w0;
        vo8 vo8VarQ = to8VarP.q(udeVar.a);
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 != ls8.DELETED && vo8VarQ.s()) {
                return 1;
            }
        }
        StringBuilder sb = new StringBuilder("onPreExecute: messageId ");
        long j = udeVar.a;
        sb.append(j);
        sb.append(" is wrong");
        udd.q("l07", sb.toString());
        w(vo8VarQ);
        l().c(new nl4(j));
        return 3;
    }

    @Override // defpackage.tna
    public final void f() {
        udd.q("l07", "onMaxFailCount");
        t().d(this.a);
        to8 to8VarP = p();
        ude udeVar = this.w0;
        w(to8VarP.q(udeVar.a));
        l().c(new nl4(udeVar.a));
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.FileDownload fileDownload = new Tasks.FileDownload();
        ude udeVar = this.w0;
        fileDownload.messageId = udeVar.a;
        fileDownload.attachId = udeVar.b;
        fileDownload.videoId = udeVar.c;
        fileDownload.audioId = udeVar.d;
        fileDownload.mp4GifId = udeVar.e;
        fileDownload.stickerId = udeVar.f;
        fileDownload.fileId = udeVar.j;
        fileDownload.fileName = udeVar.k;
        fileDownload.url = udeVar.g;
        fileDownload.notifyProgress = udeVar.h;
        fileDownload.checkAutoloadConnection = udeVar.i;
        fileDownload.invalidateCount = udeVar.l;
        fileDownload.useOriginalExtension = udeVar.m;
        fileDownload.notCopyVideoToGallery = udeVar.n;
        Tasks.InvalidateAndDownloadAudio invalidateAndDownloadAudio = new Tasks.InvalidateAndDownloadAudio();
        invalidateAndDownloadAudio.requestId = this.a;
        invalidateAndDownloadAudio.outputPath = this.Z;
        invalidateAndDownloadAudio.chatServerId = this.X;
        invalidateAndDownloadAudio.serverMessageId = ((Number) ((List) this.Y).get(0)).longValue();
        invalidateAndDownloadAudio.fileDownload = fileDownload;
        return gr8.toByteArray(invalidateAndDownloadAudio);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.S0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.sm3, defpackage.qce
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void c(r89 r89Var) {
        String str;
        super.c(r89Var);
        udd.q("l07", "Receive msg get response");
        to8 to8VarP = p();
        ude udeVar = this.w0;
        vo8 vo8VarQ = to8VarP.q(udeVar.a);
        if (vo8VarQ == null || !vo8VarQ.s()) {
            udd.s("l07", "No message after msg get", null);
            f();
            return;
        }
        udd.q("l07", "messageDb = " + vo8VarQ + ", forwardLink = " + (vo8VarQ.o() ? vo8VarQ.G0 : null));
        l00 l00VarC = vo8VarQ.c();
        if (l00VarC == null || (str = l00VarC.b) == null) {
            return;
        }
        tde tdeVar = new tde();
        tdeVar.a = udeVar.a;
        tdeVar.b = udeVar.b;
        tdeVar.c = udeVar.c;
        tdeVar.d = udeVar.d;
        tdeVar.e = udeVar.e;
        tdeVar.f = udeVar.f;
        tdeVar.j = udeVar.j;
        tdeVar.k = udeVar.k;
        tdeVar.h = udeVar.h;
        tdeVar.i = udeVar.i;
        tdeVar.m = udeVar.m;
        tdeVar.n = udeVar.n;
        tdeVar.l = udeVar.l + 1;
        tdeVar.g = str;
        ude udeVar2 = new ude(tdeVar);
        pl plVar = this.c;
        ((jc5) (plVar != null ? plVar : null).G.getValue()).a(udeVar2);
    }

    public final void w(vo8 vo8Var) {
        if (vo8Var != null) {
            if (vo8Var.z0 != ls8.DELETED) {
                ude udeVar = this.w0;
                o10 o10VarX = ete.x(vo8Var, udeVar.b);
                if (o10VarX != null) {
                    if (o10VarX.n.a()) {
                        pl plVar = this.c;
                        if (plVar == null) {
                            plVar = null;
                        }
                        ((cm6) plVar.F.getValue()).a.a(new File(this.Z), udeVar.b);
                        return;
                    }
                    p().v(vo8Var.b, o10VarX.q, new yc5(27));
                    l().c(new ove(vo8Var.x0, vo8Var.b, 0));
                }
            }
        }
    }
}
