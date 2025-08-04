package defpackage;

import ru.ok.tamtam.nano.Tasks;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class lt extends pg0 {
    public final long[] X;
    public final long Y;

    public lt(long j, int i, long[] jArr, long j2) {
        super(j, i);
        this.X = jArr;
        this.Y = j2;
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.AssetsListModify assetsListModify = new Tasks.AssetsListModify();
        assetsListModify.assetType = b.o(this.o);
        assetsListModify.requestId = this.a;
        assetsListModify.ids = this.X;
        assetsListModify.modifyTime = this.Y;
        return gr8.toByteArray(assetsListModify);
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.X0;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 3);
        int i = this.o;
        if (i == 0) {
            throw new IllegalArgumentException("type must not be null");
        }
        long[] jArr = this.X;
        if (jArr == null) {
            throw new IllegalArgumentException("ids must not be null");
        }
        dtVar.s("type", hr1.d(i));
        dtVar.i("ids", jArr);
        long j = this.Y;
        if (j >= 0) {
            dtVar.n(j, "updateTime");
        }
        return dtVar;
    }

    @Override // defpackage.pg0
    public final void u(lbe lbeVar) {
        mt mtVar = (mt) lbeVar;
        if (!mtVar.c) {
            d(new uae("asset.task.failed", "failed to modify asset list", null));
            return;
        }
        v(mtVar.o);
        pl plVar = this.c;
        (plVar != null ? plVar : null).b().c(new nt(this.a));
    }
}
