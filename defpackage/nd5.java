package defpackage;

import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class nd5 extends ol implements qce, tna {
    public final String X;
    public final long Y;
    public final String Z;
    public final long o;
    public final String w0;

    public nd5(String str, String str2, long j, long j2, long j3) {
        super(j);
        this.o = j2;
        this.X = str;
        this.Y = j3;
        this.Z = str2;
        this.w0 = nd5.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        pd5 pd5Var = (pd5) lbeVar;
        String str = this.w0;
        udd.p(str, "onSuccess %s", pd5Var);
        l().c(new rd5(this.a, pd5Var.c));
        to8 to8VarP = p();
        long j = this.Y;
        vo8 vo8VarQ = to8VarP.q(j);
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 == ls8.DELETED) {
                return;
            }
            tde tdeVar = new tde();
            tdeVar.a = j;
            tdeVar.b = this.Z;
            tdeVar.j = this.o;
            tdeVar.k = this.X;
            tdeVar.g = pd5Var.c;
            tdeVar.h = true;
            ude udeVar = new ude(tdeVar);
            udd.p(str, "fileAttachDownloader.downloadAttach(%s)", udeVar);
            pl plVar = this.c;
            if (plVar == null) {
                plVar = null;
            }
            ((jc5) plVar.G.getValue()).a(udeVar);
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        String str;
        udd.u(this.w0, uaeVar.X, "fail %s", uaeVar);
        vo8 vo8VarQ = p().q(this.Y);
        long j = this.a;
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 != ls8.DELETED && (str = this.Z) != null) {
                boolean zEquals = "file.not.found".equals(uaeVar.b);
                p().v(vo8VarQ.b, str, new cz0(zEquals, 5));
                l().c(new ove(vo8VarQ.x0, this.Y, 0));
                if (zEquals) {
                    f();
                    l().c(new jh0(j, uaeVar));
                    return;
                }
                return;
            }
        }
        f();
        l().c(new jh0(j, uaeVar));
    }

    @Override // defpackage.tna
    public final int e() {
        long j = this.Y;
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
        Tasks.FileDownloadCmd fileDownloadCmd = new Tasks.FileDownloadCmd();
        fileDownloadCmd.requestId = this.a;
        fileDownloadCmd.fileId = this.o;
        fileDownloadCmd.fileName = this.X;
        fileDownloadCmd.messageId = this.Y;
        String str = this.Z;
        if (str != null && str.length() != 0) {
            fileDownloadCmd.attachLocalId = str;
        }
        return gr8.toByteArray(fileDownloadCmd);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.L0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        return new pn2(this.o, 14, (byte) 0);
    }
}
